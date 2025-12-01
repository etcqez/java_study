package org.example.springboot.config;

import org.example.springboot.servlet.Filter_;
import org.example.springboot.servlet.Listener_;
import org.example.springboot.servlet.Servlet_;
import org.springframework.boot.web.servlet.FilterRegistrationBean;
import org.springframework.boot.web.servlet.ServletListenerRegistrationBean;
import org.springframework.boot.web.servlet.ServletRegistrationBean;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import java.util.Arrays;

@Configuration(proxyBeanMethods = true)
public class RegisterConfig_ {

    @Bean
    public ServletRegistrationBean servlet_() {
        Servlet_ servlet_ = new Servlet_();
        return new ServletRegistrationBean(servlet_,"/servlet01", "/servlet02");
    }

    @Bean
    public FilterRegistrationBean filter_(){
        Filter_ filter_ = new Filter_();
        FilterRegistrationBean filterRegistrationBean = new FilterRegistrationBean(filter_);
        filterRegistrationBean.setUrlPatterns(Arrays.asList("/images/*"));
        return filterRegistrationBean;
    }

    @Bean
    public ServletListenerRegistrationBean listener_() {

        Listener_ listener_ = new Listener_();
        return  new ServletListenerRegistrationBean(listener_);
    }
}
