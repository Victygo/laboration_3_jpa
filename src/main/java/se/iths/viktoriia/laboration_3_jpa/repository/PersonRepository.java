package se.iths.viktoriia.laboration_3_jpa.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import se.iths.viktoriia.laboration_3_jpa.model.Person;

public interface PersonRepository extends JpaRepository<Person, Integer> {
}