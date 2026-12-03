package br.com.gilvanmuniz.data.dto.V1;
import br.com.gilvanmuniz.model.Person;

import java.io.Serializable;
import java.util.Objects;


      public class PersonDTOV1 implements Serializable {

          private static final Long serialVersionUid = 1L;

          private Long id;
          private String firstName;
          private String lastName;
          private String address; // se nome = na entidade e no banco
          private String gender;


          public PersonDTOV1() {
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
              if (o == null || getClass() != o.getClass()) return false;
              PersonDTOV1 that = (PersonDTOV1) o;
              return Objects.equals(getId(), that.getId()) && Objects.equals(getFirstName(), that.getFirstName()) && Objects.equals(getLastName(), that.getLastName()) && Objects.equals(getAddress(), that.getAddress()) && Objects.equals(getGender(), that.getGender());
          }

          @Override
          public int hashCode() {
              return Objects.hash(getId(), getFirstName(), getLastName(), getAddress(), getGender());
          }
      }





