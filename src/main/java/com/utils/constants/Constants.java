package com.utils.constants;

public class Constants {
    public static final String CONFIG_FILE_PATH = "src/main/resources/config.properties";

    public static final String BDD_HOST_KEY = "bdd.host";
    public static final String BDD_PORT_KEY = "bdd.port";
    public static final String BDD_USER_KEY = "bdd.user";
    public static final String BDD_PASSWORD_KEY = "bdd.password";

    public static final String SSH_HOST_KEY = "ssh.host";
    public static final String SSH_PORT_KEY = "ssh.port";
    public static final String SSH_USER_KEY = "ssh.user";
    public static final String SSH_PASSWORD_KEY = "ssh.password";

    public static final String SFTP_HOST_KEY = "sftp.host";
    public static final String SFTP_PORT_KEY = "sftp.port";
    public static final String SFTP_USER_DEV_KEY = "sftp.userDev";
    public static final String SFTP_PASSWORD_DEV_KEY = "sftp.passwordDev";
    public static final String SFTP_USER_CER_KEY = "sftp.userCer";
    public static final String SFTP_PASSWORD_CER_KEY = "sftp.passwordCer";

    public static final String COBISHOME_PATH_KEY = ".cobishomePath";
    public static final String NOTIFIER_INT_PATH_KEY = ".notifierInternetPath";
    public static final String NOTIFIER_BDD_PATH_KEY = ".notifierBddPath";
    public static final String MANUAL_CATALOGING_PATH_KEY = "CatalogingFolderManual";
    public static final String SQL_CATALOGING_PATH_KEY = "CatalogingFolderSql";
    public static final String SPSQL_CATALOGING_PATH_KEY = "CatalogingFolderSpsql";

    public static final String OLD = "_old_";
    public static final String BACKEND_FOLDER_NAME = "Backend";
    public static final String MANUAL_FOLDER_NAME = "MANUAL";
    public static final String SQL_FOLDER_NAME = "SQL";
    public static final String SPSQL_FOLDER_NAME = "SPSQL";
    public static final String MIDDLEWARE_FOLDER_NAME = "Middleware";
    public static final String COBISHOME_FOLDER_NAME = "cobishome";
    public static final String SCHEDULLER_FOLDER_NAME = "bsa-scheduller";
    public static final String BDD_NOTIFIER = "bdd/notification/";
    public static final String INTERNET_NOTIFIER = "internet1/notification/";
    public static final String NOTIFICATION_FOLDER = "notification";

    public static final String SSH_TYPE = "SSH";
    public static final String SFTP_TYPE = "SFTP";

    private Constants() {
        throw new UnsupportedOperationException("This class can't be instantiated.");
    }
}
