package org.example.furn.bean;

import lombok.Getter;
import lombok.Setter;

import java.util.HashMap;
import java.util.Map;

@Getter
@Setter
public class Msg {

    private int code;
    private String msg;
    private Map<String, Object> extend = new HashMap<>();

    //编写几个常用的方法
    public static Msg success() {

        Msg msg = new Msg();
        msg.setCode(200);
        msg.setMsg("success");
        return msg;
    }

    public static Msg fail() {
        Msg msg = new Msg();
        msg.setCode(400);
        msg.setMsg("fail");
        return msg;
    }

    public Msg add(String key, Object value) {
        extend.put(key, value);
        return this;
    }
}
