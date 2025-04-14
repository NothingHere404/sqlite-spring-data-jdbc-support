package io.gitee.n__n.sqlite.spring.data.jdbc.support;

import org.jetbrains.annotations.NotNull;
import org.springframework.data.jdbc.repository.config.DialectResolver.JdbcDialectProvider;
import org.springframework.data.relational.core.dialect.Dialect;
import org.springframework.jdbc.core.JdbcOperations;

import java.sql.Connection;
import java.sql.SQLException;
import java.util.Locale;
import java.util.Optional;

/**
 * SQLite Database Dialect Provider。
 * <br></br>
 * Create by IDEA.
 *
 * @author 李会祥
 * @date 2025/2/21
 */
public final class SQLiteDialectProvider implements JdbcDialectProvider {

    @Override
    public @NotNull Optional<Dialect> getDialect(JdbcOperations operations) {
        return Optional.ofNullable(operations.execute(this::getSqliteDialect));
    }

    /**
     * Detects the sqlite dialect from the connection metadata.
     *
     * @param connection The connection to use for detecting the dialect.
     * @return The detected dialect, or null if the connection does not belong to a sqlite database.
     * @throws SQLException if an error occurs while accessing the connection metadata.
     */
    private Dialect getSqliteDialect(Connection connection) throws SQLException {
        var metaData = connection.getMetaData();
        var name = metaData.getDatabaseProductName().toLowerCase(Locale.ROOT);
        if (name.contains("sqlite")) {
            return SQLiteDialect.INSTANCE;
        }
        return null;
    }
}