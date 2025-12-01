package entity;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@ToString
public class IdenCard {
    private Integer id;
    private String card_sn;
    private Person person;
}
