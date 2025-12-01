package entity;

import lombok.*;

import java.util.List;

@Getter
@Setter
//@ToString
@NoArgsConstructor
@AllArgsConstructor
public class User {

    private Integer id;
    private String name;
    //因为一个user可以养多个宠物，mybatis使用集合体现这个关系
    private List<Pet> pets;
}
