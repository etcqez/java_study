//package org.example.springcloud.controller;
//
//import com.alibaba.csp.sentinel.adapter.servlet.callback.UrlCleaner;
//import org.apache.commons.lang.StringUtils;
//import org.springframework.stereotype.Component;
//
//@Component
//public class CustomUrlCleaner implements UrlCleaner {
//
//    @Override
//    public String clean(String originUrl) {
//
//        //isBlank方法是判断 != null && 有长度 && 不是全部为空格
//        if (StringUtils.isBlank(originUrl)) {
//            return originUrl;
//        }
//        if (originUrl.startsWith("/member/get")) {
//            return "/member/get/*";
//        }
//        return originUrl;
//    }
//}
