package se.iths.viktoriia.laboration_3_jpa.model;

import jakarta.persistence.*;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "person")
public class Person {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "person_id")
    private Integer id;

    @Column(name = "first_name")
    private String firstName;

    @Column(name = "last_name")
    private String lastName;

    private LocalDate dob;

    private Double income;

    // cascade = ALL: spara/ta bort Person gäller även dess Tasks
    // orphanRemoval = true: en Task som tas ur listan tas bort ur databasen
    // EAGER: Tasks hämtas direkt, så de kan skrivas ut utan öppen transaktion
    @OneToMany(mappedBy = "person", cascade = CascadeType.ALL,
            orphanRemoval = true, fetch = FetchType.EAGER)
    private List<Task> tasks = new ArrayList<>();

    // Krävs av JPA/Hibernate
    public Person() {
    }

    public Person(String firstName, String lastName, LocalDate dob, Double income) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.dob = dob;
        this.income = income;
    }

    // Uppdaterar båda sidor av kopplingen
    public void addTask(Task task) {
        tasks.add(task);
        task.setPerson(this);
    }

    public Integer getId() { return id; }
    public String getFirstName() { return firstName; }
    public String getLastName() { return lastName; }
    public LocalDate getDob() { return dob; }
    public Double getIncome() { return income; }
    public List<Task> getTasks() { return tasks; }

    @Override
    public String toString() {
        return "Person{id=" + id +
                ", firstName='" + firstName + '\'' +
                ", lastName='" + lastName + '\'' +
                ", dob=" + dob +
                ", income=" + income + '}';
    }
}