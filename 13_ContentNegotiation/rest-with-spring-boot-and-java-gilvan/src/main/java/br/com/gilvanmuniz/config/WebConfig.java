package br.com.gilvanmuniz.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.http.MediaType;
import org.springframework.web.context.WebApplicationContext;
import org.springframework.web.servlet.config.annotation.ContentNegotiationConfigurer;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration
public class WebConfig implements WebMvcConfigurer {
    //temos que escolher um metodo com Alt+insert é o segundo
    @Override
    public void configureContentNegotiation(ContentNegotiationConfigurer configurer) {
       // tira a linha abaixo ou podemos apagar e depois vamos setar algumas configurar
        // WebMvcConfigurer.super.configureContentNegotiation(configurer);
        // na versão anteriores até o spring boot 2.6 , atraves do sufixo na url eretorna o mideatype desejado
        //VIA EXTENSION : http://localhost:8080/api/person/v1/4.xml or http://localhost:8080/api/person/v1/4.json
        //VIA QUERY PARAM : http://localhost:8080/api/person/v1/4?mediaType=xml
        // temos que acresentar mais um parametro  ?mediatype=xml vamso testar abaixo
      /* // vamos atualizar a abaixo
         configurer.favorParameter(true)
            .parameterName("mediaType")
            .ignoreAcceptHeader(true)   //ignora o que tiver lá sobrescreve
            .useRegisteredExtensionsOnly(false)
            .defaultContentType(MediaType.APPLICATION_JSON)
               .mediaType("json", MediaType.APPLICATION_JSON)// suporta estas extenssão
               .mediaType("xml", MediaType.APPLICATION_XML)
               .mediaType("yaml", MediaType.APPLICATION_YAML);
           //devemos ir ao controle e colocar as MediaType que ele aceita

        */
        configurer.favorParameter(false)
          .ignoreAcceptHeader(false)   //ignora o que tiver lá sobrescreve
          .useRegisteredExtensionsOnly(false)
          .defaultContentType(MediaType.APPLICATION_JSON)
            .mediaType("json", MediaType.APPLICATION_JSON)// suporta estas extenssão
            .mediaType("xml", MediaType.APPLICATION_XML)
            .mediaType("yaml", MediaType.APPLICATION_YAML);

    }
}
