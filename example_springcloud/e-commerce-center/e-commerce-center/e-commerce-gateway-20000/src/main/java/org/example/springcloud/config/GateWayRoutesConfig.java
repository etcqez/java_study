//package org.example.springcloud.config;
//
//import org.springframework.cloud.gateway.route.RouteLocator;
//import org.springframework.cloud.gateway.route.builder.RouteLocatorBuilder;
//import org.springframework.context.annotation.Bean;
//import org.springframework.context.annotation.Configuration;
//
//@Configuration
//public class GateWayRoutesConfig {
//
//    //了解，用配置类注入路由
//    @Bean
//    public RouteLocator myRouteLocator03(RouteLocatorBuilder builder){
//
//        RouteLocatorBuilder.Builder routes = builder.routes();
//
//        return routes.route("member_route03",r -> r.path("/member/get/**").uri("http://localhost:10000")).build();
//    }
//
//    @Bean
//    public RouteLocator myRouteLocator04(RouteLocatorBuilder builder){
//
//        RouteLocatorBuilder.Builder routes = builder.routes();
//
//        return routes.route("member_route04",r -> r.path("/member/save").uri("http://localhost:10000")).build();
//    }
//
//}
