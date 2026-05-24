package com.example.Gestion_produit.entity;



import jakarta.persistence.*;

@Entity

public class Article {

    @Id
    @GeneratedValue(
    strategy=
    GenerationType.IDENTITY)

    private Long id;

    private String title;

    @Column(
    length=1000)

    private String content;

    public Article(){}

    public Long getId(){
        return id;
    }

    public void setId(
    Long id){

        this.id=id;
    }

    public String getTitle(){
        return title;
    }

    public void setTitle(
    String title){

        this.title=title;
    }

    public String getContent(){
        return content;
    }

    public void setContent(
    String content){

        this.content=content;
    }

}
