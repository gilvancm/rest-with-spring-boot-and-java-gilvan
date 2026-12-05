package br.com.gilvanmuniz.mapper;

import com.github.dozermapper.core.DozerBeanMapperBuilder;
import com.github.dozermapper.core.Mapper;

import java.util.ArrayList;
import java.util.List;


public class ObjectMapper {
// essa metodo vai mapiar de entidade para DTO
// e tambem mapira de DTO pra entidade vise e versa
// vamos criar um Metodo Generico
private static final Mapper mapper = DozerBeanMapperBuilder.buildDefault();
    // generica <O, D> -- 01 primeiro Metodo
public static <O, D> D parserObject(O origin, Class<D> destination){
    return mapper.map(origin, destination);  // aqui fazemos a conversão para o objeto

}
// podemos receber um objeto ou uma lista
                     //  02 msegundo Metodo
public static <O, D>List<D> parseListObjects(List<O> origin, Class<D> destination){

    List<D> destinationObjects = new ArrayList<D>();
    //interamos objeto a uma lista, agora vamos converte um a um
    for (Object o : origin){
     // var b = mapper.map(o, destination);  // poderia ser assim
        destinationObjects.add(mapper.map(o, destination));  // aqui fazemos a conversão a lista de objetos
    }
    return destinationObjects;    // aqui lista estar convertida e pronta

}
















}
