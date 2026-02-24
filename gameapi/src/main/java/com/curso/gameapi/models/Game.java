package com.curso.gameapi.models;

import jakarta.persistence.*;

import java.time.Year;

@Entity //Responsavel por levar uma classe como uma entidade para o BD

public class Game {

    //propriedades
    @Id //Indica a chave primaria - PK
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column //Indica um campo/coluna em uma entidade
    private String title;

    @Column
    private String publisher;

    @Column
    private String gender;

    @Column
    private Year releaseyear;

    //Construtores
    public Game(String title, String publisher, String gender, Year year) {
        this.title = title;
        this.publisher = publisher;
        this.gender = gender;
        this.releaseyear = year;
    }

    //Gatters


    public Integer getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public String getPublisher() {
        return publisher;
    }

    public String getGender() {
        return gender;
    }

    public Year getYear() {
        return releaseyear;
    }

    //Setters

    public void setTitle(String title) {
        this.title = title;
    }

    public void setPublisher(String publisher) {
        this.publisher = publisher;
    }

    public void setGender(String gender) {
        this.gender = gender;
    }

    public void setYear(Year year) {
        this.releaseyear = year;
    }


//Métodos sobrescritos


    @Override
    public String toString() {
        return "Game{" +
                "id=" + id +
                ", title='" + title + '\'' +
                ", publisher='" + publisher + '\'' +
                ", gender='" + gender + '\'' +
                ", year=" + releaseyear +
                '}';
    }
}
