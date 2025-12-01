package org.example.examplemybatis.sqlsession;

public interface Executor {
    public <T> T query(String statement, Object parameter);
}
