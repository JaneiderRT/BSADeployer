package com.utils.command.impl;

import com.utils.command.interfaces.ICommand;

public class ChmodCommand implements ICommand {
    private final String permissions;
    private final String file;

    public ChmodCommand(String permissions, String file) {
        this.permissions = permissions;
        this.file = file;
    }

    @Override
    public String getCommand() {
        return String.format("chmod %s %s", permissions, file);
    }
}
