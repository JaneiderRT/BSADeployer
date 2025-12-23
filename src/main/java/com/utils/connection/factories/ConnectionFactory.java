package com.utils.connection.factories;

import com.utils.connection.interfaces.IConnection;

public abstract class ConnectionFactory {
    public abstract IConnection createConnection();
}
