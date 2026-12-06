package br.com.gilvanmuniz.data.dto;
import br.com.gilvanmuniz.model.Person;
import br.com.gilvanmuniz.serializer.GenderSerializer;
import com.fasterxml.jackson.annotation.JsonFilter;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
//import com.fasterxml.jackson.annotation.JsonIgnore;
//import com.fasterxml.jackson.annotation.JsonProperty;
//import com.fasterxml.jackson.annotation.JsonPropertyOrder;

import java.io.Serializable;
import java.util.Date;
import java.util.Objects;
      // ordena a saida(retorno) do JSON é Opcional
    //  @JsonPropertyOrder({"id", "address", "firstName", "lastName", "gender"})
 //   @JsonPropertyOrder({"id", "address", "first_Name", "last_Name", "gender"})
   // recebendo como parametro o filtro
    // se quezer pode tirar o filtro // @JsonFilter("PersonFilter")
    @JsonFilter("PersonFilter")    // recebendo como parametro o filtro da classe Customize Toolbar...
      public class PersonDTO implements Serializable {

          private static final Long serialVersionUid = 1L;

          private Long id;
      //  @JsonProperty("first_Name")      // é opcional modifica na apresentação
          private String firstName;        // do campo

       // @JsonProperty("last_Name")
          // vai ter 2 verificações omitir ou não
          // incluir null ou vázio    // se ele tiver NULL ele não reinderiza
          @JsonInclude(JsonInclude.Include.NON_NULL)  //Ignorando Propriedades Condicionalmente
          private String lastName;

          private String address; // se nome = na entidade e no banco
          @JsonInclude(JsonInclude.Include.NON_EMPTY) //Ignorando Propriedades Condicionalmente
          private String phoneNumber;               // se ele tiver EMPTY ele não reinderiza

          @JsonFormat(pattern = "dd/MM/yyyy")  //formatar no padrão brasileiro
          private Date birthDay;  // o campo não existe na tabele vamos simular no controle mock


      //  @JsonIgnore             // omite na apresentação
          @JsonSerialize(using = GenderSerializer.class)     // ele traz o resultado
          private String gender;

          private String sensitiveData;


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

          public Date getBirthDay() {
              return birthDay;
          }

          public void setBirthDay(Date birthDay) {
              this.birthDay = birthDay;
          }

          public String getGender() {
              return gender;
          }

          public void setGender(String gender) {
              this.gender = gender;
          }

          public String getPhoneNumber() {
              return phoneNumber;
          }

          public void setPhoneNumber(String phoneNumber) {
              this.phoneNumber = phoneNumber;
          }

          public String getSensitiveData() {
              return sensitiveData;
          }

          public void setSensitiveData(String sensitiveData) {
              this.sensitiveData = sensitiveData;
          }

          @Override
          public boolean equals(Object o) {
              if (this == o) return true;
              if (o == null || getClass() != o.getClass()) return false;
              PersonDTO personDTO = (PersonDTO) o;
              return Objects.equals(getId(), personDTO.getId()) && Objects.equals(getFirstName(), personDTO.getFirstName()) && Objects.equals(getLastName(), personDTO.getLastName()) && Objects.equals(getAddress(), personDTO.getAddress()) && Objects.equals(getPhoneNumber(), personDTO.getPhoneNumber()) && Objects.equals(getBirthDay(), personDTO.getBirthDay()) && Objects.equals(getGender(), personDTO.getGender()) && Objects.equals(getSensitiveData(), personDTO.getSensitiveData());
          }

          @Override
          public int hashCode() {
              return Objects.hash(getId(), getFirstName(), getLastName(), getAddress(), getPhoneNumber(), getBirthDay(), getGender(), getSensitiveData());
          }
      }





