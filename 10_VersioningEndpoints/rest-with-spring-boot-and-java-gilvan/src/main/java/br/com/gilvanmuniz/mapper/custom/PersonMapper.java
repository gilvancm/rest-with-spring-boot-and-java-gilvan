package br.com.gilvanmuniz.mapper.custom;

import br.com.gilvanmuniz.data.dto.V2.PersonDTOV2;
import br.com.gilvanmuniz.model.Person;
import org.springframework.stereotype.Service;
import java.util.Date;

// devemos acresentar o @Service para usa-lo atráves do @Autowired em outra classe
// ele vai poder ser injetado

@Service
public class PersonMapper {

    public PersonDTOV2 convertEntityToDTO(Person person){

        PersonDTOV2 dto = new PersonDTOV2();
        dto.setId(person.getId()); // para funcionar  acresentei
        dto.setFirstName(person.getFirstName());
        dto.setLastName(person.getLastName());
        dto.setBirthDay(new Date());          //só acesentou este campa no PersonDTOv2
        dto.setAddress(person.getAddress());
        dto.setGender(person.getGender());

        return dto;
    }

    public Person convertDTOtoEntity(PersonDTOV2 person){

        Person entity = new Person();
        entity.setId(person.getId()); // para funcionar  acresentei
        entity.setFirstName(person.getFirstName());
        entity.setLastName(person.getLastName());
      //  entity.setBirthDay(new Date());  //não existe este campono banco nem na Person
        entity.setAddress(person.getAddress());
        entity.setGender(person.getGender());

        return entity;
    }
}
