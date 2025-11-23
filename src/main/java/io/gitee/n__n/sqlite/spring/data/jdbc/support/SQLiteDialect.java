package io.gitee.n__n.sqlite.spring.data.jdbc.support;

import org.jetbrains.annotations.NotNull;
import org.springframework.data.relational.core.dialect.*;
import org.springframework.data.relational.core.sql.LockOptions;

/**
 * SQLite Database Dialect.
 * <br></br>
 * Create by IDEA.
 *
 * @author 李会祥
 * @date 2025/2/21
 */
public class SQLiteDialect extends AbstractDialect {
    public static final Dialect INSTANCE = new SQLiteDialect();

    private static final LockClause LOCK_CLAUSE = new LockClause() {
        @Override
        public @NotNull String getLock(@NotNull LockOptions lockOptions) {
            return "WITH LOCK";
        }

        @Override
        public LockClause.@NotNull Position getClausePosition() {
            return LockClause.Position.AFTER_ORDER_BY;
        }
    };

    private static final LimitClause LIMIT_CLAUSE = new LimitClause() {
        @Override
        public @NotNull String getLimit(long limit) {
            return String.format("LIMIT %d", limit);
        }

        @Override
        public @NotNull String getOffset(long offset) {
            return String.format("LIMIT %d, 18446744073709551615", offset);
        }

        @Override
        public @NotNull String getLimitOffset(long limit, long offset) {
            return String.format("LIMIT %s, %s", offset, limit);
        }

        @Override
        public LimitClause.@NotNull Position getClausePosition() {
            return LimitClause.Position.AFTER_ORDER_BY;
        }
    };

    protected SQLiteDialect() {
    }

    @Override
    public @NotNull LockClause lock() {
        return LOCK_CLAUSE;
    }

    @Override
    public @NotNull ArrayColumns getArraySupport() {
        return ArrayColumns.Unsupported.INSTANCE;
    }

    @Override
    public @NotNull LimitClause limit() {
        return LIMIT_CLAUSE;
    }

    @Override
    public @NotNull InsertRenderContext getInsertRenderContext() {
        return SQLiteInsertRenderContext.SQLite;
    }
}
