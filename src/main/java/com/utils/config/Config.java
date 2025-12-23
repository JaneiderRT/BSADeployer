package com.utils.config;

import com.utils.constants.Constants;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class Config {
    private final Properties properties;

    public Config(String propertiesFilePath) throws IOException {
        properties = new Properties();
        try (FileInputStream input = new FileInputStream(propertiesFilePath)) {
            properties.load(input);
        }
    }

    private String getProperty(String key) {
        return properties.getProperty(key);
    }

    public String getBddHost() {
        return getProperty(Constants.BDD_HOST_KEY);
    }

    public int getBddPort() {
        return Integer.parseInt(getProperty(Constants.BDD_PORT_KEY));
    }

    public String getBddUser() {
        return getProperty(Constants.BDD_USER_KEY);
    }

    public String getBddPassword() {
        return getProperty(Constants.BDD_PASSWORD_KEY);
    }

    public String getSshHost() {
        return getProperty(Constants.SSH_HOST_KEY);
    }

    public int getSshPort() {
        return Integer.parseInt(getProperty(Constants.SSH_PORT_KEY));
    }

    public String getSshUser() {
        return getProperty(Constants.SSH_USER_KEY);
    }

    public String getSshPassword() {
        return getProperty(Constants.SSH_PASSWORD_KEY);
    }

    public String getSftpHost() {
        return getProperty(Constants.SFTP_HOST_KEY);
    }

    public int getSftpPort() {
        return Integer.parseInt(getProperty(Constants.SFTP_PORT_KEY));
    }

    public String getSftpUserDev() {
        return getProperty(Constants.SFTP_USER_DEV_KEY);
    }

    public String getSftpPasswordDev() {
        return getProperty(Constants.SFTP_PASSWORD_DEV_KEY);
    }

    public String getSftpUserCer() {
        return getProperty(Constants.SFTP_USER_CER_KEY);
    }

    public String getSftpPasswordCer() {
        return getProperty(Constants.SFTP_PASSWORD_CER_KEY);
    }

    public String getCobishomePath() {
        return getProperty(Constants.COBISHOME_PATH_KEY);
    }

    public String getNotifierIntPath() {
        return getProperty(Constants.NOTIFIER_INT_PATH_KEY);
    }

    public String getNotifierBddPath() {
        return getProperty(Constants.NOTIFIER_BDD_PATH_KEY);
    }

    public String getManualCatalogingPath() {
        return getProperty(Constants.MANUAL_CATALOGING_PATH_KEY);
    }

    public String getSqlCatalogingPath() { return getProperty(Constants.SQL_CATALOGING_PATH_KEY); }

    public String getSpsqlCatalogingPath() { return getProperty(Constants.SPSQL_CATALOGING_PATH_KEY); }
}
