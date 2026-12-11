package se.iths.viktoriia.laboration_3_jpa.service;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import se.iths.viktoriia.laboration_3_jpa.model.Person;
import se.iths.viktoriia.laboration_3_jpa.model.Task;
import se.iths.viktoriia.laboration_3_jpa.repository.PersonRepository;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Service
public class PersonService {

    private final PersonRepository personRepository;

    public PersonService(PersonRepository personRepository) {
        this.personRepository = personRepository;
    }

    public void createPerson(String firstName, String lastName, LocalDate dob, Double income) {
        if (firstName == null || firstName.isBlank()
                || lastName == null || lastName.isBlank()) {
            throw new IllegalArgumentException("Personen måste ha förnamn och efternamn.");
        }
        personRepository.save(new Person(firstName, lastName, dob, income));
    }

    public List<Person> findAll() {
        return personRepository.findAll();
    }

    public Optional<Person> findById(Integer id) {
        return personRepository.findById(id);
    }

    @Transactional
    public boolean addTask(Integer personId, String title) {
        Optional<Person> optionalPerson = personRepository.findById(personId);
        if (optionalPerson.isEmpty()) {
            return false;
        }
        optionalPerson.get().addTask(new Task(title));
        return true; // ändringen sparas när transaktionen slutförs
    }

    @Transactional
    public boolean deletePerson(Integer id) {
        if (!personRepository.existsById(id)) {
            return false;
        }
        personRepository.deleteById(id);
        return true;
    }
}