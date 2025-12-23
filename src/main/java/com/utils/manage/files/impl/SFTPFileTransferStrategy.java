package com.utils.manage.files.impl;

import com.jcraft.jsch.ChannelSftp;
import com.jcraft.jsch.SftpException;
import com.utils.config.BackupNameBuilder;
import com.utils.manage.files.interfaces.IFileTransferStrategy;

import java.io.File;

public class SFTPFileTransferStrategy implements IFileTransferStrategy {
    private final ChannelSftp channelSftp;

    public SFTPFileTransferStrategy(ChannelSftp channelSftp) {
        this.channelSftp = channelSftp;
    }

    @Override
    public void createFileBackup(File file, String dstPath, BackupNameBuilder backupNameBuilder) throws SftpException {
        String oldPath = String.format("%s/%s", dstPath, file.getName());

        if (channelSftp == null || !channelSftp.isConnected()) {
            throw new IllegalStateException("The SFTP connection is not active or the channel is not open.");
        }

        if(existsPath(oldPath)) {
            String newPath = String.format("%s/%s", dstPath, file.getName().concat(backupNameBuilder.getFullBackupName()));
            channelSftp.rename(oldPath, newPath);
        }
    }

    @Override
    public void transferFiles(File srcPath, String dstPath) throws SftpException {
        if (channelSftp == null || !channelSftp.isConnected()) {
            throw new IllegalStateException("The SFTP connection is not active or the channel is not open.");
        }

        channelSftp.cd(dstPath);
        channelSftp.put(srcPath.getAbsolutePath(), dstPath);
    }

    @Override
    public boolean existsPath(String path) {
        try {
            channelSftp.stat(path);
            return true;
        } catch (SftpException e) {
            if(e.id == ChannelSftp.SSH_FX_NO_SUCH_FILE) {
                return false;
            }
            throw new RuntimeException("Error checking if path exists: " + path, e);
        }
    }

    @Override
    public void createDirectory(String path) throws SftpException {
        try {
            channelSftp.mkdir(path);
        } catch (SftpException e) {
            if(e.id == ChannelSftp.SSH_FX_PERMISSION_DENIED) {
                throw new SftpException(e.id, "Permission denied.");
            }
            else if(e.id == ChannelSftp.SSH_FX_CONNECTION_LOST) {
                throw new SftpException(e.id, "Sftp connection lost.");
            }
            else if(e.id == ChannelSftp.SSH_FX_NO_SUCH_FILE) {
                throw new SftpException(e.id, "Parent path does not exist.");
            }
            else {
                throw new RuntimeException("The directory could not be created.");
            }
        }
        System.out.printf("The directory was created: %s\n", path);
    }
}
