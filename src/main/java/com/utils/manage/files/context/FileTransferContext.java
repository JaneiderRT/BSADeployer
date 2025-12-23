package com.utils.manage.files.context;

import com.jcraft.jsch.SftpException;
import com.utils.config.BackupNameBuilder;
import com.utils.manage.files.interfaces.IFileTransferStrategy;
import com.utils.manage.files.scanner.DirectoryScanner;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class FileTransferContext {
    private IFileTransferStrategy strategy;
    private final List<String> LIST_FILES_COPIED = new ArrayList<String>();

    public FileTransferContext(IFileTransferStrategy strategy) {
        this.strategy = strategy;
    }

    public void setStrategy(IFileTransferStrategy strategy) {
        this.strategy = strategy;
    }

    public List<String> executeTransferFiles(File srcPath, String dstPath, String caseNumber) throws SftpException, IOException {
        DirectoryScanner directoryScanner = new DirectoryScanner();
        File[] subdirectories = directoryScanner.getSubDirectories(srcPath);
        File[] files = directoryScanner.getFiles(srcPath);

        if (!strategy.existsPath(dstPath)) {
            strategy.createDirectory(dstPath);
        }

        for(File file : files) {
            strategy.createFileBackup(file, dstPath, new BackupNameBuilder(caseNumber));
            strategy.transferFiles(file, dstPath);
            LIST_FILES_COPIED.add(String.format("%s/%s", dstPath, file.getName()));
        }

        for(File subdirectory : subdirectories) {
            String newDestination = String.format("%s/%s", dstPath, subdirectory.getName());

            if(!strategy.existsPath(newDestination)) {
                strategy.createDirectory(newDestination);
            }

            executeTransferFiles(subdirectory, newDestination, caseNumber);
        }
        return LIST_FILES_COPIED;
    }
}
