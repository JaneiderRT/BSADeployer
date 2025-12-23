package com.utils.connection.impl;

import com.jcraft.jsch.JSch;
import com.jcraft.jsch.JSchException;
import com.jcraft.jsch.Session;
import com.jcraft.jsch.ChannelExec;
import com.utils.connection.interfaces.IConnection;

public class SSHConnection implements IConnection {
    private Session session;

    public Session getSession() {
        return session;
    }

    @Override
    public void connect(String username, String host, int port, String password) throws JSchException {
        JSch jSch = new JSch();
        this.session = jSch.getSession(username, host, port);
        this.session.setPassword(password);
        // Configuración para evitar la comprobación estricta de la clave del host (usar con precaución en producción)
        this.session.setConfig("StrictHostKeyChecking", "no");
        this.session.connect();
        //System.out.println("Connected via SSH");
    }

    @Override
    public void disconnect() {
        if (this.session != null && this.session.isConnected()) {
            this.session.disconnect();
        }
    }
}
