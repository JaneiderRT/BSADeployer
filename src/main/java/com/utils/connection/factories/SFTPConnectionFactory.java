package com.utils.connection.factories;

import com.utils.connection.interfaces.IConnection;
import com.utils.connection.impl.SFTPConnection;

public class SFTPConnectionFactory extends ConnectionFactory {
    @Override
    public IConnection createConnection() {
        return new SFTPConnection();
    }
}
