package com.utils.command.DTO;

import java.util.Arrays;

public class CommandDTO {
    private String command;
    private String[] params;

    public CommandDTO(String command) {
        this.command = command;
    }

    public CommandDTO(String command, String... params) {
        this.command = command;
        this.params = params;
    }

    public String getCommand() {
        return command;
    }

    public void setCommand(String command) {
        this.command = command;
    }

    public String[] getParams() {
        return params;
    }

    public void setParams(String[] params) {
        this.params = params;
    }

    @Override
    public String toString() {
        return "CommandDTO{" +
                "command='" + command + '\'' +
                ", params=" + Arrays.toString(params) +
                '}';
    }
}
