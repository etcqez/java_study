package mapper;

import entity.Person;

public interface PersonMapper {

    public Person getPersonById(Integer id);
    public Person getPersonById2(Integer id);
    public Person getPersonByCardId(Integer cardId);
}
