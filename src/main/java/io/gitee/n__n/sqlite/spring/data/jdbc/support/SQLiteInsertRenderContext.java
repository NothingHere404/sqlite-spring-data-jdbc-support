package io.gitee.n__n.sqlite.spring.data.jdbc.support;

import org.jetbrains.annotations.NotNull;
import org.springframework.data.relational.core.dialect.InsertRenderContext;

public enum SQLiteInsertRenderContext implements InsertRenderContext {
    SQLite(" VALUES (null)");

    private final String defaultInsertPart;

    SQLiteInsertRenderContext(String defaultInsertPart) {
        this.defaultInsertPart = defaultInsertPart;
    }

    public @NotNull String getDefaultValuesInsertPart() {
        return this.defaultInsertPart;
    }
}
