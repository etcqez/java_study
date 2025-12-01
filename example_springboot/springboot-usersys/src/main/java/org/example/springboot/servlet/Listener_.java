package org.example.springboot.servlet;

import lombok.extern.slf4j.Slf4j;

import javax.servlet.ServletContextEvent;
import javax.servlet.ServletContextListener;
import javax.servlet.annotation.WebListener;

@Slf4j
//@WebListener
public class Listener_ implements ServletContextListener {
    @Override
    public void contextInitialized(ServletContextEvent sce) {
        log.info("Listener_ contextInitialized 项目初始化ok");
    }

    @Override
    public void contextDestroyed(ServletContextEvent sce) {
        log.info("Listener_ contextDestroyed 项目销毁");

    }
}
