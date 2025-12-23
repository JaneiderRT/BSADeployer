package com.utils.command;

import com.jcraft.jsch.ChannelExec;
import com.jcraft.jsch.JSchException;
import com.jcraft.jsch.Session;
import com.utils.command.DTO.CommandDTO;
import com.utils.command.impl.ChangeDirectoryCommand;
import com.utils.command.impl.ChmodCommand;
import com.utils.command.impl.CompositeCommand;
import com.utils.command.impl.ExecuteScriptCommand;
import com.utils.command.interfaces.ICommand;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class SSHCommandExecutionManager {
    private final Session session;

    public SSHCommandExecutionManager(Session session) {
        this.session = session;
    }

    private CompositeCommand buildCompositeCommand(ICommand... commands) {
        List<ICommand> listCommands = new ArrayList<>(Arrays.asList(commands));
        return new CompositeCommand(listCommands);
    }

    public void executeCommands(String path, CommandDTO command, String type) throws JSchException, IOException, InterruptedException {
        if(type.equals("MANUAL")) {
            ICommand cdCommand = new ChangeDirectoryCommand(path);
            ICommand executeScriptCommand = new ExecuteScriptCommand(command.getCommand(), command.getParams());
            CompositeCommand compositeCommand = buildCompositeCommand(cdCommand, executeScriptCommand);
            executeCommand(compositeCommand.getCommand());
            System.out.println("Manual script execution process completed. It is recommended to review the " +
                    "generated log folder.");
        }
        else {
            ICommand cdCommand = new ChangeDirectoryCommand(path);
            ICommand chmodCommand = new ChmodCommand("ug+rwx", command.getCommand());
            ICommand executeScriptCommand = new ExecuteScriptCommand(command.getCommand(), command.getParams());
            CompositeCommand compositeCommand = buildCompositeCommand(cdCommand, chmodCommand, executeScriptCommand);
            executeCommand(compositeCommand.getCommand());
        }
    }

    public void executeCmd(String command) throws JSchException, IOException, InterruptedException {
        executeCommand(command);
    }

    private void executeCommand(String command) throws IOException, JSchException, InterruptedException {
        ChannelExec channelExec = (ChannelExec) session.openChannel("exec");
        channelExec.setCommand(command);
        InputStream inputStream = channelExec.getInputStream();
        InputStream errorStream = channelExec.getErrStream();
        channelExec.connect();
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStream));
        BufferedReader errorReader = new BufferedReader(new InputStreamReader(errorStream));
        String result, errorResult;

        while ((result = bufferedReader.readLine()) != null) {
            System.out.println(result);
        }

        while ((errorResult = errorReader.readLine()) != null) {
            System.err.println("ERROR: " + errorResult);
        }

        while (!channelExec.isClosed()) {
            Thread.sleep(1000);
        }

        channelExec.disconnect();
    }
}
