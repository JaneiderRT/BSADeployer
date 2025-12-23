package com.utils.connection.interfaces;

import com.jcraft.jsch.JSchException;

public interface IConnection {
    public void connect(String username, String host, int port, String password) throws JSchException;
    public void disconnect();
}
