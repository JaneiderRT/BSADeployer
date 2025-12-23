package com.utils.manage.files.interfaces;

import com.jcraft.jsch.SftpException;
import com.utils.config.BackupNameBuilder;

import java.io.File;
import java.io.IOException;

public interface IFileTransferStrategy {
    void createFileBackup(File file, String dstPath, BackupNameBuilder backupNameBuilder) throws SftpException, IOException;
    void transferFiles(File srcPath, String dstPath) throws SftpException, IOException;
    boolean existsPath(String path);
    void createDirectory(String path) throws SftpException;

}
