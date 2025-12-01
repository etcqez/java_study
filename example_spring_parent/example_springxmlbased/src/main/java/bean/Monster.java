package bean;

import lombok.*;

import java.util.Date;

@Getter
@Setter
@ToString
@NoArgsConstructor
@AllArgsConstructor
//@Data
public class Monster  {

    private Integer MonsterId;
    private String name;
    private String skill;
}
