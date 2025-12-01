package org.example.examplemybatis.config;

import java.util.List;

// 对mapper信息进行封装
public class MapperBean {

    // 接口全类名
    private String interfaceName;

    // 接口下的所有方法-集合
    private List<Function> functions;

    @Override
    public String toString() {
        return "MapperBean{" +
                "interfaceName='" + interfaceName + '\'' +
                ", functions=" + functions +
                '}';
    }

    public String getInterfaceName() {
        return interfaceName;
    }

    public void setInterfaceName(String interfaceName) {
        this.interfaceName = interfaceName;
    }

    public List<Function> getFunctions() {
        return functions;
    }

    public void setFunctions(List<Function> functions) {
        this.functions = functions;
    }
}
