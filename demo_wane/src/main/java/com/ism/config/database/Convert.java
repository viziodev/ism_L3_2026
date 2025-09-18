package com.ism.config.database;

import java.sql.SQLException;

@FunctionalInterface
public interface Convert<T> {
 T toEntity(java.sql.ResultSet rs) throws SQLException;
}
