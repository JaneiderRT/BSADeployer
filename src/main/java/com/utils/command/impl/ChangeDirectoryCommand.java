package com.utils.command.impl;

import com.utils.command.interfaces.ICommand;

public class ChangeDirectoryCommand implements ICommand {
    private final String path;

    public ChangeDirectoryCommand(String path) {
        this.path = path;
    }

    @Override
    public String getCommand() {
        return String.format("cd %s", path);
    }
}
