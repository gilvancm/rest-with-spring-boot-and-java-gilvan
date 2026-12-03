package br.com.gilvanmuniz.services;

import br.com.gilvanmuniz.data.dto.V1.PersonDTOV1;
import br.com.gilvanmuniz.data.dto.V2.PersonDTOV2;
import br.com.gilvanmuniz.exception.ResourceNotFoundException;
import static br.com.gilvanmuniz.mapper.ObjectMapper.parseListObjects;
import static br.com.gilvanmuniz.mapper.ObjectMapper.parserObject;

import br.com.gilvanmuniz.mapper.custom.PersonMapper;
import br.com.gilvanmuniz.model.Person;
import br.com.gilvanmuniz.repository.PersonRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.concurrent.atomic.AtomicLong;


//trabalhamos com endpoint tipo get até agora atravez do navegador
// acessando o endpoint via GET via browse   verbo GET

@Service       //@Service  para este cara fique disponivel para
// injetar ele em outra classe
// e eu poder injetar de onde eu estiver
public class PersonServices {
    //oque vai ter as operações de cadastrar uma person = pessoa
   // vou lá numa classe controler GreetingController pegar o moco de contador
    private final AtomicLong count = new AtomicLong();  // contador

         // logger 	-----> registrador
  //  private Logger logger = Logger.getLogger(PersonServices.class.getName());
    //o logger severpara  acummula(guarda) dados importante da aplicação
    //as duas implementação funciona uma está melhor
    // essa linha melhorou a baixo
    private Logger logger = LoggerFactory.getLogger(PersonServices.class.getName());

    @Autowired    // feita a injeção de dependência
     PersonRepository repository;

    @Autowired    // feita a injeção de dependência
    PersonMapper converter;

    // ----------------------  endpoint via o verbo GET --> List<Person> findAll() ----------------------------

    //adicionar todos os registros na lista
    public List<PersonDTOV1> findAll() {
        logger.info(" finding all people ");
       // return  repository.findAll();  // antes ele retornava uma entidade
              //devemos que retonar um PersonDTOV1
           return parseListObjects(repository.findAll(), PersonDTOV1.class);

    }

    // --------------  endpoint via o verbo GET --> Person findById(String id)----------------------------
        // findById ---> busca por id
    public PersonDTOV1 findById(Long id){

        logger.info("Finding one Person");
       // return repository.findById(id)
          var entity =  repository.findById(id)
                .orElseThrow(()-> new ResourceNotFoundException("No records found for this Id!"));
        return parserObject(entity, PersonDTOV1.class);
    }

    // -------------------------------  endpoint o verbo POST --> Person create(Person person)  ---------------------------------------

        // create ---> criar um regestro pessoa = person
    public PersonDTOV1 create(PersonDTOV1 person){

        logger.info(" creating one person ");

        var entity = parserObject(person, Person.class);

       // vamos mock abaixo para testar temporaraiamente

      // return repository.save(person);
       return parserObject(repository.save(entity), PersonDTOV1.class);

    }

    public PersonDTOV2 createV2(PersonDTOV2 person){

        logger.info(" creating one person V2! ");

        var entity = converter.convertDTOtoEntity(person);

        // vamos mock abaixo para testar temporaraiamente

        // return repository.save(person);
        return converter.convertEntityToDTO(repository.save(entity));

    }


    // -------------------------------  endpoint via o verbo UPDATE --> Person update(Person person) ---------------------------------------

    public PersonDTOV1 update(PersonDTOV1 person){
        logger.info(" updating one person ");

        Person entity = repository.findById(person.getId())
            .orElseThrow(() -> new ResourceNotFoundException("No records found for the Id!"));

          // o id não precisa o banco se encarrega de colocar
        entity.setFirstName(person.getFirstName());
        entity.setLastName(person.getLastName());
        entity.setGender(person.getGender());
        entity.setGender(person.getGender());

      //  return repository.save(person);
        return parserObject(repository.save(entity), PersonDTOV1.class);
    }

    // ----------------------  endpoint via o verbo DELETE --> void delete(String id)-------------------


    // não retona nada só executar o delete não retorna conteudo ele pode ser um viod
    public void delete(Long id) {

        logger.info(" Deleting one Person ");

    Person entity = repository.findById(id)
                .orElseThrow(()-> new ResourceNotFoundException("No records found for this Id!"));
           repository.delete(entity);

    }

}
