//package org.example.springcloud.filter;
//
//import org.springframework.cloud.gateway.filter.GatewayFilterChain;
//import org.springframework.cloud.gateway.filter.GlobalFilter;
//import org.springframework.core.Ordered;
//import org.springframework.http.HttpStatus;
//import org.springframework.stereotype.Component;
//import org.springframework.web.server.ServerWebExchange;
//import reactor.core.publisher.Mono;
//
//@Component
//public class CustomGateWayFilter implements GlobalFilter, Ordered {
//
//    //filter是核心方法，将我们的过滤的业务，写在方法中
//    @Override
//    public Mono<Void> filter(ServerWebExchange exchange, GatewayFilterChain chain) {
//        System.out.println("CustomGateWayFilter被执行");
//        //不能转成HttpServletRequest，因为没有引入web-start
////        String user = exchange.getRequest().getQueryParams().get("user").get(0);
//        String user = exchange.getRequest().getQueryParams().getFirst("user");
//        String pwd = exchange.getRequest().getQueryParams().getFirst("pwd");
//
//        //如果用户和密码不满足则返回NOT_ACCEPTABLE 406
//        if(!("example".equals(user) && "123456".equals(pwd))){
//            System.out.println("非法用户");
//            exchange.getResponse().setStatusCode(HttpStatus.NOT_ACCEPTABLE);
//            return exchange.getResponse().setComplete();
//        }
//        //放行
//        return chain.filter(exchange);
//    }
//
//    //order 表示过滤器执行的顺序，数字越小，优先级越高
//    @Override
//    public int getOrder() {
//        return 0;
//    }
//}
