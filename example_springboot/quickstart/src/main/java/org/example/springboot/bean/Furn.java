package org.example.springboot.bean;

import lombok.*;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Repository;

@Repository
@ConfigurationProperties(prefix = "furn01")
@NoArgsConstructor
@AllArgsConstructor
@ToString
@Setter//ConfigurationProperties 是通过此注解设置的
@Getter//json通过getter获取数据
public class Furn {
    private Integer id;
    private String name;
    private Double price;
}
