package se.iths.viktoriia.laboration_3_jpa.model;

import jakarta.persistence.*;

@Entity
@Table(name = "task")
public class Task {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    private String title;

    // Många Tasks hör till exakt en Person
    @ManyToOne(optional = false)
    @JoinColumn(name = "person_id")
    private Person person;

    public Task() {
    }

    public Task(String title) {
        this.title = title;
    }

    public Integer getId() { return id; }
    public String getTitle() { return title; }
    public Person getPerson() { return person; }

    public void setPerson(Person person) {
        this.person = person;
    }

    // Skriver inte ut person här, annars blir det en oändlig loop
    @Override
    public String toString() {
        return "Task{id=" + id + ", title='" + title + "'}";
    }
}