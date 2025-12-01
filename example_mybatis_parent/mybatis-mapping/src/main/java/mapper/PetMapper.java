package mapper;

import entity.Pet;

import java.util.List;

public interface PetMapper {

    List<Pet> getPetByUserId(Integer userId);

    Pet getPetById(Integer id);
}
