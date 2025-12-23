package com.utils.command.impl;

import com.utils.command.interfaces.ICommand;

public class ExecuteScriptCommand implements ICommand {
    private final String scriptPath;
    private final String[] args;

    public ExecuteScriptCommand(String scriptPath, String... args) {
        this.scriptPath = scriptPath;
        this.args = args;
    }

    @Override
    public String getCommand() {
        return String.format("%s %s", scriptPath, String.join(" ", args));
    }
}
