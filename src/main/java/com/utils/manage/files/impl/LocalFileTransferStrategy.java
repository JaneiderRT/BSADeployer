package com.utils.manage.files.impl;

import com.utils.config.BackupNameBuilder;
import com.utils.manage.files.interfaces.IFileTransferStrategy;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.StandardCopyOption;

public class LocalFileTransferStrategy implements IFileTransferStrategy {

    @Override
    public void createFileBackup(File file, String dstPath, BackupNameBuilder backupNameBuilder) throws IOException {
        File dstFile = new File(String.format("%s/%s", dstPath, file.getName()));
        if(existsPath(dstFile.toString())) {
            File newPath = new File(dstFile.toString().concat(backupNameBuilder.getFullBackupName()));
            Files.move(dstFile.toPath(), newPath.toPath(), StandardCopyOption.REPLACE_EXISTING);
        }
    }

    @Override
    public void transferFiles(File srcPath, String dstPath) throws IOException {
        File dstFile = new File(String.format("%s/%s", dstPath, srcPath.getName()));
        Files.copy(srcPath.toPath(), dstFile.toPath(), StandardCopyOption.REPLACE_EXISTING);
    }

    @Override
    public boolean existsPath(String path) {
        return new File(path).exists();
    }

    @Override
    public void createDirectory(String path) {
        File newDestination = new File(path);
        String created = newDestination.mkdir() ? String.format("The directory was created: %s", newDestination)
                : String.format("The directory could not be created: %s", newDestination);
        System.out.println(created);
    }
}
