package com.utils.command.impl;

import com.utils.command.interfaces.ICommand;

import java.util.List;

public class CompositeCommand implements ICommand {
    private final List<ICommand> commands;

    public CompositeCommand(List<ICommand> commands) {
        this.commands = commands;
    }

    @Override
    public String getCommand() {
        StringBuilder stringBuilder = new StringBuilder();
        for (ICommand command : commands) {
            stringBuilder.append(command.getCommand()).append(" && ");
        }
        return stringBuilder.substring(0, stringBuilder.length() - 4);
    }
}
