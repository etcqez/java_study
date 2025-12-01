package org.example.springboot.exception;

import lombok.extern.slf4j.Slf4j;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.method.HandlerMethod;

@Slf4j
@ControllerAdvice
public class GlobalExceptionHandler {

    //编写方法，处理指定的异常
    @ExceptionHandler({ArithmeticException.class, NullPointerException.class,AccessException.class})
    public String handleArithmeticException(Exception e, Model model, HandlerMethod handlerMethod) {
        log.info("异常信息 = {}", e.getMessage());

        model.addAttribute("msg",e.getMessage());
        log.info("异常发生的方法是 = {}", handlerMethod.getMethod());
        return "/error/global";
    }
}
