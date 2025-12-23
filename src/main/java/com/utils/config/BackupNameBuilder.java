package com.utils.config;

import com.utils.constants.Constants;
import com.utils.date.DateManager;

public class BackupNameBuilder {
    private final String fullBackupName;

    public BackupNameBuilder(String caseNumber) {
        fullBackupName = Constants.OLD.concat(caseNumber.concat("_").concat(DateManager.getBackupDate()));
    }

    public String getFullBackupName() {
        return fullBackupName;
    }
}
