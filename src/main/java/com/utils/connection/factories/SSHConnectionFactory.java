package com.utils.connection.factories;

import com.utils.connection.interfaces.IConnection;
import com.utils.connection.impl.SSHConnection;

public class SSHConnectionFactory extends ConnectionFactory {
    @Override
    public IConnection createConnection() {
        return new SSHConnection();
    }
}
