package com.utils.run;

import com.jcraft.jsch.*;
import com.utils.command.DTO.CommandDTO;
import com.utils.command.SSHCommandExecutionManager;
import com.utils.config.Config;
import com.utils.connection.factories.ConnectionFactory;
import com.utils.connection.factories.SFTPConnectionFactory;
import com.utils.connection.factories.SSHConnectionFactory;
import com.utils.connection.impl.SFTPConnection;
import com.utils.connection.impl.SSHConnection;
import com.utils.connection.interfaces.IConnection;
import com.utils.constants.Constants;
import com.utils.manage.files.context.FileTransferContext;
import com.utils.manage.files.impl.SFTPFileTransferStrategy;
import com.utils.manage.files.interfaces.IFileTransferStrategy;
import picocli.CommandLine;
import picocli.CommandLine.Parameters;
import picocli.CommandLine.Command;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.Callable;

@Command(
        name = "InstallBsaApp",
        mixinStandardHelpOptions = true,
        version = "1.0.0",
        description = "Catalog the sources of a development in a test environment specified by Banco Santander."
)
public class CatalogacionBsaApp implements Callable<Integer> {
    private static Config config;

    @Parameters(
            index = "0",
            defaultValue = "C:/Users/jrojas/Documents/DesktopItems/Prueba/268977/bsa-PRE1-1129561-prueba",
            description = "Source path containing the installer files or folders."
    )
    private String srcPath;

    @Parameters(
            index = "1",
            defaultValue = "1234",
            description = "Case number corresponding to the request with which the files are backed up."
    )
    private String caseNumber;

    @Parameters(
            index = "2",
            defaultValue = "CER1",
            description = "Server on which the requirement will be cataloged."
    )
    private String serverName;

    public static void main(String[] args) {
        try {
            config = new Config(Constants.CONFIG_FILE_PATH);
            int exitCode = new CommandLine(new CatalogacionBsaApp()).execute(args);
            System.exit(exitCode);
        } catch (IOException e) {
            throw new RuntimeException("Error loading property settings: " +  e);
        }
    }

    @Override
    public Integer call() throws IOException, JSchException, InterruptedException {
        Path sourcePath = Paths.get(srcPath);

        if(!Files.exists(sourcePath) || !Files.isDirectory(sourcePath)) {
            throw new FileNotFoundException("The source path indicated does not exist or is not a directory");
        }

        Path backendFolder = sourcePath.resolve(Constants.BACKEND_FOLDER_NAME);
        Path middlewareFolder = sourcePath.resolve(Constants.MIDDLEWARE_FOLDER_NAME);

        if(Files.exists(backendFolder) && Files.isDirectory(backendFolder)) {
            processBackend(backendFolder);
        }

        if(Files.exists(middlewareFolder) && Files.isDirectory(middlewareFolder)) {
            processMiddleware(middlewareFolder);
        }

        return 0;
    }

    private void processBackend(Path backendFolder) throws JSchException, InterruptedException, IOException {
        ConnectionFactory connectionFactory = new SSHConnectionFactory();
        IConnection sshConnection = connectionFactory.createConnection();

        try {
            sshConnection.connect(config.getSshUser(), config.getSshHost(), config.getSshPort(), config.getSshPassword());
            SSHConnection sshConn = (SSHConnection) sshConnection;
            SSHCommandExecutionManager sshCommandExecutionManager = new SSHCommandExecutionManager(sshConn.getSession());

            Path manualFolder = backendFolder.resolve(Constants.MANUAL_FOLDER_NAME);
            Path sqlFolder = backendFolder.resolve(Constants.SQL_FOLDER_NAME);
            Path spsqlFolder = backendFolder.resolve(Constants.SPSQL_FOLDER_NAME);

            if(Files.exists(manualFolder) && Files.isDirectory(manualFolder)) {
                String type = Constants.MANUAL_FOLDER_NAME;
                System.out.printf("\n|------------------------------------------------------------------------|\n" +
                                  "|                 folder '%s' found in the source path               |\n" +
                                  "|------------------------------------------------------------------------|",
                                  Constants.MANUAL_FOLDER_NAME
                );
                initTransferFiles(manualFolder, config.getManualCatalogingPath(), caseNumber);

                CommandDTO commandManual = new CommandDTO("sqlcmd",
                        "-U", config.getBddUser(),
                        "-P", config.getBddPassword(),
                        "-S", config.getBddHost(),
                        "-i", "./prueba.sql",
                        "-o", "./prueba.out"

                );

                sshCommandExecutionManager.executeCommands(config.getManualCatalogingPath(), commandManual, type);
            }

            if(Files.exists(sqlFolder) && Files.isDirectory(sqlFolder)) {
                String type = Constants.SQL_FOLDER_NAME;
                System.out.printf("\n|------------------------------------------------------------------------|\n" +
                                  "|                 folder '%s' found in the source path                  |\n" +
                                  "|------------------------------------------------------------------------|",
                        Constants.SQL_FOLDER_NAME
                );
                initTransferFiles(sqlFolder, config.getSqlCatalogingPath(), caseNumber);

                CommandDTO commandSql = new CommandDTO("./full.sh",
                        config.getBddUser(),
                        config.getBddPassword(),
                        config.getBddHost(),
                        ".",
                        "."
                );

                sshCommandExecutionManager.executeCommands(config.getSqlCatalogingPath(), commandSql, type);
            }

            if(Files.exists(spsqlFolder) && Files.isDirectory(spsqlFolder)) {
                String type = Constants.SPSQL_FOLDER_NAME;
                System.out.printf("\n|------------------------------------------------------------------------|\n" +
                                  "|                 folder '%s' found in the source path                |\n" +
                                  "|------------------------------------------------------------------------|",
                        Constants.SPSQL_FOLDER_NAME
                );
                initTransferFiles(spsqlFolder, config.getSpsqlCatalogingPath(), caseNumber);

                CommandDTO commandSql = new CommandDTO("./full.sh",
                        config.getBddUser(),
                        config.getBddPassword(),
                        config.getBddHost(),
                        ".",
                        "."
                );

                sshCommandExecutionManager.executeCommands(config.getSpsqlCatalogingPath(), commandSql, type);
            }
        } catch (JSchException e) {
            throw new JSchException("Unable to establish connection via ssh: " + e);
        } catch (IOException e) {
            throw new IOException("Error obtaining input stream from ssh channel: " + e);
        } catch (InterruptedException e) {
            throw new InterruptedException("Error: execution has been interrupted, possibly by another process." + e);
        } finally {
            sshConnection.disconnect();
        }
    }

    private void processMiddleware(Path middlewareFolder) {
        Path schedullerFolder = middlewareFolder.resolve(Constants.SCHEDULLER_FOLDER_NAME);
        Path cobishomeFolder = middlewareFolder.resolve(Constants.COBISHOME_FOLDER_NAME);

        if(Files.exists(schedullerFolder) && Files.isDirectory(schedullerFolder)) {
            System.out.println("Directorio bsa-scheduller encontrado.");

            Path srcBddNotifier = schedullerFolder.resolve(Constants.BDD_NOTIFIER);
            Path srcInternetNotifier = schedullerFolder.resolve(Constants.INTERNET_NOTIFIER);

            if(Files.exists(srcBddNotifier) && Files.isDirectory(srcBddNotifier)) {
                String dstBddNotifier = String.format("/%s%s", serverName, config.getNotifierBddPath());
                initTransferFiles(srcBddNotifier, dstBddNotifier, caseNumber);
            }

            if(Files.exists(srcInternetNotifier) && Files.isDirectory(srcInternetNotifier)) {
                String dstInternetNotifier = String.format("%s/%s", config.getNotifierIntPath().concat(serverName),
                        Constants.NOTIFICATION_FOLDER);
                initTransferFiles(srcInternetNotifier, dstInternetNotifier, caseNumber);
            }
        }

        if(Files.exists(cobishomeFolder) && Files.isDirectory(cobishomeFolder)) {
            System.out.println("\nDirectorio cobishome encontrado");
            String dstCobishome = String.format("/%s%s", serverName, config.getCobishomePath());
            initTransferFiles(cobishomeFolder, dstCobishome, caseNumber);
        }
    }

    private void initTransferFiles(Path srcPath, String dstPath, String caseNumber) {
        ConnectionFactory connectionFactory = new SFTPConnectionFactory();
        IConnection sftpConnection = connectionFactory.createConnection();

        try {
            sftpConnection.connect(config.getSftpUserDev(), config.getSftpHost(), config.getSftpPort(),
                    config.getSftpPasswordDev());

            SFTPConnection sftpConn = (SFTPConnection) sftpConnection;
            ChannelSftp channelSftp = sftpConn.getChannelSftp();

            IFileTransferStrategy sftpTransferStrategy = new SFTPFileTransferStrategy(channelSftp);
            FileTransferContext fileTransferContext = new FileTransferContext(sftpTransferStrategy);

            List<String> listFilesCopied = fileTransferContext.executeTransferFiles(
                    srcPath.toFile(),
                    dstPath,
                    caseNumber
            );

            System.out.print("\nLista de archivos copiados: [\n");

            for(String fileCopied : listFilesCopied) {
                System.out.printf("%s\n", fileCopied);
            }

            System.out.print("]\n\n");

            sftpConnection.disconnect();
        }
        catch (JSchException e) {
            throw new RuntimeException("Unable to establish connection via sftp: " + e);
        } catch (SftpException e) {
            throw new RuntimeException("An error occurred during file transfer in the sftp strategy: " + e);
        } catch (IOException e) {
            throw new RuntimeException("An error occurred during file transfer in the local strategy: " + e);
        }
    }
}
