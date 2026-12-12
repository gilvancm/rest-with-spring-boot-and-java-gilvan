
package br.com.gilvanmuniz.services;

import br.com.gilvanmuniz.exception.RequiredObjectIsNullException;
import br.com.gilvanmuniz.model.Person;
import br.com.gilvanmuniz.repository.PersonRepository;
import br.com.gilvanmuniz.unitetests.mapper.mocks.MockPerson;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;

import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;
import java.util.Optional;

import static org.mockito.Mockito.*;
import static org.junit.jupiter.api.Assertions.*;

@ExtendWith(MockitoExtension.class)
class PersonServicesTest {

    MockPerson input;

    @InjectMocks
    private PersonServices service;

    @Mock
    private PersonRepository repository;

    @BeforeEach
    void setUp() {
        input = new MockPerson();
    }

    @Test
    void findById() {

        Person person = input.mockEntity(1);
        person.setId(1L);

        when(repository.findById(1L))
                .thenReturn(Optional.of(person));

        var result = service.findById(1L);

        assertNotNull(result);
        assertNotNull(result.getId());
        assertEquals(1L, result.getId());

        assertNotNull(result.getLinks());

        assertTrue(result.getLinks().stream()
                .anyMatch(link ->
                        link.getRel().value().equals("self")
                                && link.getHref().endsWith("/api/person/v1/1")
                                && link.getType().equals("GET")
                ));


        assertTrue(result.getLinks().stream()
                .anyMatch(link ->
                        link.getRel().value().equals("findAll")
                        && link.getHref().endsWith("/api/person/v1")
                        && link.getType().equals("GET")
                )
        );

        assertTrue(result.getLinks().stream()
                .anyMatch(link ->
                        link.getRel().value().equals("create")
                        && link.getHref().endsWith("/api/person/v1")
                        && link.getType().equals("POST")
                )
        );

        assertTrue(result.getLinks().stream()
                .anyMatch(link -> link.getRel().value().equals("delete")
                        && link.getHref().endsWith("/api/person/v1/1")
                        && link.getType().equals("DELETE")
                )
        );

      // o valor pega no arquivo MockPerson   person.setAddress("Address Test" + number);
      // fica "Address Test1"

        assertEquals("Address Test1", result.getAddress());
        assertEquals("First Name Test1", result.getFirstName());
        assertEquals("Last Name Test1", result.getLastName());
        assertEquals("Female", result.getGender());

    }


    @Test
    void create() {

        Person person = input.mockEntity(1);
        Person savedPerson = input.mockEntity(1);
        savedPerson.setId(1L);

        var dto = input.mockDTO(1);

        when(repository.save(any(Person.class)))
                .thenReturn(savedPerson);

        var result = service.create(dto);

        assertNotNull(result);
        assertNotNull(result.getId());
        assertEquals(1L, result.getId());
        assertNotNull(result.getLinks());

        verify(repository, times(1))
                .save(any(Person.class));

        assertTrue(result.getLinks().stream()
                .anyMatch(link -> link.getRel().value().equals("self")
                        && link.getHref().endsWith("/api/person/v1/1")
                        && link.getType().equals("GET")
                ));

        assertTrue(result.getLinks().stream()
                .anyMatch(link -> link.getRel().value().equals("findAll")
                        && link.getHref().endsWith("/api/person/v1")
                        && link.getType().equals("GET")
                )
        );

        assertTrue(result.getLinks().stream()
                .anyMatch(link -> link.getRel().value().equals("create")
                        && link.getHref().endsWith("/api/person/v1")
                        && link.getType().equals("POST")
                )
        );


        assertTrue(result.getLinks().stream()
                .anyMatch(link -> link.getRel().value().equals("update")
                        && link.getHref().endsWith("/api/person/v1")
                        && link.getType().equals("PUT")
                )
        );

        assertTrue(result.getLinks().stream()
                .anyMatch(link -> link.getRel().value().equals("delete")
                        && link.getHref().endsWith("/api/person/v1/1")
                        && link.getType().equals("DELETE")
                )
        );

        assertEquals("Address Test1", result.getAddress());
        assertEquals("First Name Test1", result.getFirstName());
        assertEquals("Last Name Test1", result.getLastName());
        assertEquals("Female", result.getGender());


    }

    @Test
    void testCreateWithNullPerson() {
        Exception exception = assertThrows(RequiredObjectIsNullException.class,
                () -> {
                    service.create(null);
                });

        String expectedMessage = "It is not allowed to persist a null object!";
        String actualMessage = exception.getMessage();

        assertTrue(actualMessage.contains(expectedMessage));
    }

// --------------------------------- fiz até aqui  - --------------------------
    @Test
    void update() {

        Person person = input.mockEntity(1);
        person.setId(1L);

        var dto = input.mockDTO(1);
        dto.setId(1L);

        when(repository.findById(1L))
                .thenReturn(Optional.of(person));

        when(repository.save(any(Person.class)))
                .thenAnswer(invocation -> invocation.getArgument(0));

        var result = service.update(dto);

        assertEquals(dto.getFirstName(), result.getFirstName());
        assertEquals(dto.getLastName(), result.getLastName());
        assertEquals(dto.getGender(), result.getGender());


        verify(repository, times(1))
                .findById(1L);

        verify(repository, times(1))
                .save(any(Person.class));

        assertTrue(result.getLinks().stream()
                .anyMatch(link -> link.getRel().value().equals("self")
                        && link.getHref().endsWith("/api/person/v1/1")
                        && link.getType().equals("GET")
                ));


        assertTrue(result.getLinks().stream()
                .anyMatch(link -> link.getRel().value().equals("findAll")
                        && link.getHref().endsWith("/api/person/v1")
                        && link.getType().equals("GET")
                )
        );

        assertTrue(result.getLinks().stream()
                .anyMatch(link -> link.getRel().value().equals("create")
                        && link.getHref().endsWith("/api/person/v1")
                        && link.getType().equals("POST")
                )
        );


        assertTrue(result.getLinks().stream()
                .anyMatch(link -> link.getRel().value().equals("update")
                        && link.getHref().endsWith("/api/person/v1")
                        && link.getType().equals("PUT")
                )
        );

        assertTrue(result.getLinks().stream()
                .anyMatch(link -> link.getRel().value().equals("delete")
                        && link.getHref().endsWith("/api/person/v1/1")
                        && link.getType().equals("DELETE")
                )
        );

        assertEquals("Address Test1", result.getAddress());
        assertEquals("First Name Test1", result.getFirstName());
        assertEquals("Last Name Test1", result.getLastName());
        assertEquals("Female", result.getGender());


    }

    @Test
    void testUpdateWithNullPerson() {
        Exception exception = assertThrows(RequiredObjectIsNullException.class,
                () -> {
                    service.update(null);
                });

        String expectedMessage = "It is not allowed to persist a null object!";
        String actualMessage = exception.getMessage();

        assertTrue(actualMessage.contains(expectedMessage));
    }

    @Test
    void delete() {

        Person person = input.mockEntity(1);
        person.setId(1L);

        when(repository.findById(1L))
                .thenReturn(Optional.of(person));

        service.delete(1L);

        verify(repository, times(1))
                .findById(1L);

        verify(repository, times(1))
                .delete(person);

        verifyNoMoreInteractions(repository);

    }


    @Test
    void findAll() {

        List<Person> persons = input.mockEntityList();

        when(repository.findAll()).thenReturn(persons);

        var result = service.findAll();

        assertNotNull(result);
        assertEquals(14, result.size());

        // Validação dos links de todas as pessoas
        result.forEach(person -> {

            assertNotNull(person.getId());
            assertNotNull(person.getLinks());

            // Link self
            assertTrue(person.getLinks().stream()
                    .anyMatch(link ->
                            link.getRel().value().equals("self")
                                    && link.getHref().endsWith(
                                    "/api/person/v1/" + person.getId())
                                    && link.getType().equals("GET")));

            // Link findAll
            assertTrue(person.getLinks().stream()
                    .anyMatch(link ->
                            link.getRel().value().equals("findAll")
                                    && link.getHref().endsWith("/api/person/v1")
                                    && link.getType().equals("GET")));

            // Link create
            assertTrue(person.getLinks().stream()
                    .anyMatch(link ->
                            link.getRel().value().equals("create")
                                    && link.getHref().endsWith("/api/person/v1")
                                    && link.getType().equals("POST")));

            // Link update
            assertTrue(person.getLinks().stream()
                    .anyMatch(link ->
                            link.getRel().value().equals("update")
                                    && link.getHref().endsWith("/api/person/v1")
                                    && link.getType().equals("PUT")));

            // Link delete
            assertTrue(person.getLinks().stream()
                    .anyMatch(link ->
                            link.getRel().value().equals("delete")
                                    && link.getHref().endsWith(
                                    "/api/person/v1/" + person.getId())
                                    && link.getType().equals("DELETE")));
        });

        // Validação da pessoa quatro
        var personFour = result.get(4);

        assertNotNull(personFour);
        assertEquals("Address Test4", personFour.getAddress());
        assertEquals("First Name Test4", personFour.getFirstName());
        assertEquals("Last Name Test4", personFour.getLastName());
        assertEquals("Male", personFour.getGender());

        // Validação da pessoa sete
        var personSeven = result.get(7);

        assertNotNull(personSeven);
        assertEquals("Address Test7", personSeven.getAddress());
        assertEquals("First Name Test7", personSeven.getFirstName());
        assertEquals("Last Name Test7", personSeven.getLastName());
        assertEquals("Female", personSeven.getGender());

        verify(repository, times(1)).findAll();
    }



}
