package br.com.gilvanmuniz.data.dto;
import br.com.gilvanmuniz.model.Person;
import org.springframework.hateoas.RepresentationModel;

import java.io.Serializable;
import java.util.Objects;

   // extends RepresentationModel<PersonDTO> para que nossa classe suporte HATOEAS, vamos colocar
   // no controle no services  --> PersonServices
      public class PersonDTO extends RepresentationModel<PersonDTO> implements Serializable {

          private static final Long serialVersionUid = 1L;

          private Long id;
          private String firstName;
          private String lastName;
          private String address; // se nome = na entidade e no banco
          private String gender;


          public PersonDTO() {
          }

          public Long getId() {
              return id;
          }

          public void setId(Long id) {
              this.id = id;
          }

          public String getFirstName() {
              return firstName;
          }

          public void setFirstName(String firstName) {
              this.firstName = firstName;
          }

          public String getLastName() {
              return lastName;
          }

          public void setLastName(String lastName) {
              this.lastName = lastName;
          }

          public String getAddress() {
              return address;
          }

          public void setAddress(String address) {
              this.address = address;
          }

          public String getGender() {
              return gender;
          }

          public void setGender(String gender) {
              this.gender = gender;
          }

          @Override
          public boolean equals(Object o) {
              if (this == o) return true;
              if (!(o instanceof Person person)) return false;
              return Objects.equals(getId(), person.getId()) && Objects.equals(getFirstName(), person.getFirstName()) && Objects.equals(getLastName(), person.getLastName()) && Objects.equals(getAddress(), person.getAddress()) && Objects.equals(getGender(), person.getGender());
          }

          @Override
          public int hashCode() {
              return Objects.hash(getId(), getFirstName(), getLastName(), getAddress(), getGender());
          }

          public Person orElseThrow(Object o) {

              return null;
          }
      }





