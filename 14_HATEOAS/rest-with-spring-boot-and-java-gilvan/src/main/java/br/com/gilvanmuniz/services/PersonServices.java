package br.com.gilvanmuniz.services;

import br.com.gilvanmuniz.controllers.PersonController;
import br.com.gilvanmuniz.data.dto.PersonDTO;
import br.com.gilvanmuniz.exception.RequiredObjectIsNullException;
import br.com.gilvanmuniz.exception.ResourceNotFoundException;
import static br.com.gilvanmuniz.mapper.ObjectMapper.parseListObjects;
import static br.com.gilvanmuniz.mapper.ObjectMapper.parserObject;
import br.com.gilvanmuniz.model.Person;
import br.com.gilvanmuniz.repository.PersonRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.linkTo;
import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.methodOn;

import org.springframework.stereotype.Service;

import java.util.*;
//import java.util.concurrent.atomic.AtomicLong;


//trabalhamos com endpoint tipo get até agora atravez do navegador
// acessando o endpoint via GET via browse   verbo GET

@Service       //@Service  para este cara fique disponivel para
// injetar ele em outra classe
// e eu poder injetar de onde eu estiver
public class PersonServices {
    //oque vai ter as operações de cadastrar uma person = pessoa
   // vou lá numa classe controler GreetingController pegar o moco de contador
  //  private final AtomicLong count = new AtomicLong();  // contador

         // logger 	-----> registrador
  //  private Logger logger = Logger.getLogger(PersonServices.class.getName());
    //o logger severpara  acummula(guarda) dados importante da aplicação
    //as duas implementação funciona uma está melhor
    // essa linha melhorou a baixo
    private Logger logger = LoggerFactory.getLogger(PersonServices.class.getName());

    @Autowired    // feita a injeção de dependência
     PersonRepository repository;

    // ----------------------  endpoint via o verbo GET --> List<Person> findAll() ----------------------------

    //adicionar todos os registros na lista
    public List<PersonDTO> findAll() {
        logger.info(" finding all people ");
       // return  repository.findAll();  // antes ele retornava uma entidade
              //devemos que retonar um PersonDTO
           var persons = parseListObjects(repository.findAll(), PersonDTO.class);

        // no findAll fazemos diferente

      // persons.forEach(p ->addHateoasLinks(p));
       //fica maos exuto se colocarmos um metodo referência é :: 4 pontos
        //este metodo é statico , temo que tirar do metodo lá em baixo
     //   persons.forEach(this::addHateoasLinks);

       // devemos remover o metodo addHateoasLinks
     //   addHateoasLinks(dto);

       // persons.forEach(p -> addHateoasLinks(p));

        persons.forEach(this:: addHateoasLinks);

        return persons;

    // return persons;
    }

    // --------------  endpoint via o verbo GET --> Person findById(String id)----------------------------
        // findById ---> busca por id
    public PersonDTO findById(Long id){

        logger.info("Finding one Person");
       // return repository.findById(id)
        // recupera a entity
          var entity =  repository.findById(id)
                .orElseThrow(()-> new ResourceNotFoundException("No records found for this Id!"));
          // recupera o DTO
     // return parserObject(entity, PersonDTO.class);
        var dto = parserObject(entity, PersonDTO.class);
                     // referenciar do metodo controle, vai ser uma auto referência
       // dto.add(linkTo(methodOn(PersonController.class).findById(id)).withSelfRel().withType("GET"));
       // chamamos um metodo extraido foi lá pra o final
        addHateoasLinks(dto);
        return dto;
    }

    // -------------------------------  endpoint o verbo POST --> Person create(Person person)  ---------------------------------------

        // create ---> criar um regestro pessoa = person
    public PersonDTO create(PersonDTO person){

        if (person == null) {
            throw new RequiredObjectIsNullException(
                    "It is not allowed to persist a null object!"
            );
        }


        logger.info(" creating one person ");

        var entity = parserObject(person, Person.class);

       // vamos mock abaixo para testar temporaraiamente

      // return repository.save(person);
       var dto = parserObject(repository.save(entity), PersonDTO.class);
           addHateoasLinks(dto);
       return dto;
    }

    // -------------------------------  endpoint via o verbo UPDATE --> Person update(Person person) ---------------------------------------

    public PersonDTO update(PersonDTO person){
        if (person == null) {
            throw new RequiredObjectIsNullException(
                    "It is not allowed to persist a null object!");
        }

        logger.info(" updating one person ");

        Person entity = repository.findById(person.getId())
            .orElseThrow(() -> new ResourceNotFoundException("No records found for the Id!"));

          // o id não precisa o banco se encarrega de colocar
        entity.setFirstName(person.getFirstName());
        entity.setLastName(person.getLastName());
        entity.setGender(person.getGender());
        entity.setGender(person.getGender());

      //  return repository.save(person);
        var dto = parserObject(repository.save(entity), PersonDTO.class);
            addHateoasLinks(dto);
        return dto;
    }

    // ----------------------  endpoint via o verbo DELETE --> void delete(String id)-------------------


    // não retona nada só executar o delete não retorna conteudo ele pode ser um viod
    public void delete(Long id) {

        logger.info(" Deleting one Person ");

    Person entity = repository.findById(id)
                .orElseThrow(()-> new ResourceNotFoundException("No records found for this Id!"));
                repository.delete(entity);
            // não precisa chamar o metodo addHateoasLinks
    }


     // Método  HATEOAS  linkTo no RESTFULL
  // private static void extracted(Long id, PersonDTO dto) {


    private void addHateoasLinks(PersonDTO dto) {
        dto.add(linkTo(methodOn(PersonController.class).findById(dto.getId())).withSelfRel().withType("GET"));
        dto.add(linkTo(methodOn(PersonController.class).findAll()).withRel("findAll").withType("GET"));
        dto.add(linkTo(methodOn(PersonController.class).create(dto)).withRel("create").withType("POST"));
        dto.add(linkTo(methodOn(PersonController.class).update(dto)).withRel("update").withType("PUT"));
        dto.add(linkTo(methodOn(PersonController.class).delete(dto.getId())).withRel("delete").withType("DELETE"));
    }


}
