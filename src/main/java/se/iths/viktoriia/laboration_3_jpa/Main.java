package se.iths.viktoriia.laboration_3_jpa;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import se.iths.viktoriia.laboration_3_jpa.model.Person;
import se.iths.viktoriia.laboration_3_jpa.model.Task;
import se.iths.viktoriia.laboration_3_jpa.service.PersonService;

import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.List;
import java.util.Optional;
import java.util.Scanner;

@SpringBootApplication
public class Main implements CommandLineRunner {

    private final PersonService personService;

    // Spring skickar in servicen hit (dependency injection)
    public Main(PersonService personService) {
        this.personService = personService;
    }

    public static void main(String[] args) {
        SpringApplication.run(Main.class, args);
    }

    @Override
    public void run(String... args) {
        Scanner scanner = new Scanner(System.in);
        boolean running = true;

        while (running) {
            System.out.println();
            System.out.println("=== Meny ===");
            System.out.println("1. Skapa ny person");
            System.out.println("2. Visa alla personer");
            System.out.println("3. Lägg till uppgift (Task) för person");
            System.out.println("4. Visa en person med uppgifter");
            System.out.println("5. Ta bort en person");
            System.out.println("6. Avsluta");
            System.out.print("Val: ");

            switch (scanner.nextLine().trim()) {
                case "1" -> createPerson(scanner);
                case "2" -> showAllPersons();
                case "3" -> addTaskToPerson(scanner);
                case "4" -> showPerson(scanner);
                case "5" -> deletePerson(scanner);
                case "6" -> {
                    System.out.println("Avslutar applikationen.");
                    running = false;
                }
                default -> System.out.println("Ogiltigt val, försök igen.");
            }
        }
    }

    private void createPerson(Scanner scanner) {
        System.out.print("Förnamn: ");
        String firstName = scanner.nextLine().trim();

        System.out.print("Efternamn: ");
        String lastName = scanner.nextLine().trim();

        LocalDate dob;
        try {
            System.out.print("Födelsedatum (åååå-mm-dd): ");
            dob = LocalDate.parse(scanner.nextLine().trim());
        } catch (DateTimeParseException e) {
            System.out.println("Ogiltigt datum. Personen sparades inte.");
            return;
        }

        Double income;
        try {
            System.out.print("Inkomst: ");
            income = Double.parseDouble(scanner.nextLine().trim().replace(',', '.'));
        } catch (NumberFormatException e) {
            System.out.println("Ogiltig inkomst. Personen sparades inte.");
            return;
        }

        try {
            personService.createPerson(firstName, lastName, dob, income);
            System.out.println("Personen sparades.");
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }
    }

    private void showAllPersons() {
        List<Person> persons = personService.findAll();
        if (persons.isEmpty()) {
            System.out.println("Inga personer i databasen.");
            return;
        }
        for (Person person : persons) {
            System.out.println(person);
        }
    }

    private void addTaskToPerson(Scanner scanner) {
        Integer id = readId(scanner);
        if (id == null) {
            return;
        }

        System.out.print("Titel på uppgiften: ");
        String title = scanner.nextLine().trim();

        if (personService.addTask(id, title)) {
            System.out.println("Uppgiften sparades.");
        } else {
            System.out.println("Ingen person med id " + id + " hittades.");
        }
    }

    private void showPerson(Scanner scanner) {
        Integer id = readId(scanner);
        if (id == null) {
            return;
        }

        Optional<Person> optionalPerson = personService.findById(id);
        if (optionalPerson.isEmpty()) {
            System.out.println("Ingen person med id " + id + " hittades.");
            return;
        }

        Person person = optionalPerson.get();
        System.out.println(person);

        if (person.getTasks().isEmpty()) {
            System.out.println("Personen har inga uppgifter.");
        } else {
            for (Task task : person.getTasks()) {
                System.out.println("  " + task);
            }
        }
    }

    private void deletePerson(Scanner scanner) {
        Integer id = readId(scanner);
        if (id == null) {
            return;
        }

        if (personService.deletePerson(id)) {
            System.out.println("Personen och personens uppgifter togs bort.");
        } else {
            System.out.println("Ingen person med id " + id + " hittades.");
        }
    }

    private Integer readId(Scanner scanner) {
        System.out.print("Ange personens id: ");
        try {
            return Integer.parseInt(scanner.nextLine().trim());
        } catch (NumberFormatException e) {
            System.out.println("Ogiltigt id.");
            return null;
        }
    }
}