package entity;

import lombok.*;

@Getter
@Setter
//@ToString
@NoArgsConstructor
@AllArgsConstructor
public class Pet {

    private Integer id;
    private String nickname;
    private User user;
}
