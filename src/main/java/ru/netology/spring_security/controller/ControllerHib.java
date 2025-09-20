package ru.netology.spring_security.controller;

import jakarta.annotation.security.RolesAllowed;
import lombok.AllArgsConstructor;
import org.springframework.security.access.annotation.Secured;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import ru.netology.spring_security.entity.Person;
import ru.netology.spring_security.service.ServiceHib;

import java.util.List;
import java.util.Optional;

@RestController
@AllArgsConstructor
public class ControllerHib {

    private final ServiceHib serviceHib;

    @GetMapping("/persons/welcome")
    public String welcome() {
        return "Welcome";
    }

    @GetMapping("/persons/all-persons")
    @Secured("ROLE_DELETE")
    public List<Person> getAllPersons() {
        return serviceHib.getAllPersons();
    }

    @GetMapping("/persons/by-city")
    @Secured("ROLE_READ")
    public List<Person> getPersons(@RequestParam("city") String city) {
        return serviceHib.getPersons(city);
    }

    @GetMapping("/persons/find-name-surname")
    @RolesAllowed("ROLE_READ")
    public Optional<Person> getPersons(@RequestParam("name") String name,
                                       @RequestParam("surname") String surname) {
        return serviceHib.getPersonByNameAndSurname(name, surname);
    }

    @GetMapping("/persons/find-age")
    @PreAuthorize("hasRole('ROLE_READ') or hasRole('ROLE_WRITE')")
    public List<Person> getPersons(@RequestParam("age") int age) {
        return serviceHib.getPersonsYoungerThan(age);
    }

    @PostMapping("/persons/add")
    @RolesAllowed("ROLE_WRITE")
    public Person add(@RequestBody Person person) {
        return serviceHib.savePerson(person);
    }

    @GetMapping("/persons/username")
    @PreAuthorize("#username == authentication.principal.username")
    public String halloUser(@RequestParam("username") String username) {
        return "Hallo user: " + username;
    }
}



