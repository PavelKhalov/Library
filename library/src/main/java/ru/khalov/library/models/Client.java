package ru.khalov.library.models;

import jakarta.persistence.*;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.Pattern;

import java.util.List;

@Entity
@Table(name = "Client")
public class Client {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private int id;

    @Column(name = "fio")
    @Pattern(regexp = "^[А-ЯЁ][а-яё]+ [А-ЯЁ][а-яё]+ [А-ЯЁ][а-яё]+$", message = "Valid fio: Surname Name Patronymic")
    private String fio;

    @Column(name = "yearofborn")
    @Min(value = 1951, message = "Year should be greatest than 1950")
    @Max(value = 2026, message = "Year should be lover than 2027")
    private int yearOfBorn;

    @OneToMany(mappedBy = "owner", fetch = FetchType.LAZY, cascade = CascadeType.PERSIST)
    private List<Book> books;

    public Client(){}

    public Client(String fio, int yearOfBorn) {
        this.fio = fio;
        this.yearOfBorn = yearOfBorn;
    }

    public int getId() {return id;}
    public void setId(int id) {this.id = id;}

    public String getFio() {return fio;}
    public void setFio(String fio) {this.fio = fio;}

    public int getYearOfBorn() {return yearOfBorn;}
    public void setYearOfBorn(int yearOfBorn) {this.yearOfBorn = yearOfBorn;}

    public List<Book> getBooks() {return books;}
    public void setBooks(List<Book> books) {this.books = books;}
}
