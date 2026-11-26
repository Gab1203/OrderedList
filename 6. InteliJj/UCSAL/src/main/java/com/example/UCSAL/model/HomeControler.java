package model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

import java.io.Serializable;


@Entity
public class HomeControler implements Serializable { //Toda entidade precisa de um ID
    private static final long seralVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;
    private String nome01;
    private String nome02;
    private String nome03;

    public HomeControler() {} //Sempre criar um construtor vazio

    public HomeControler(String nome02, String nome03, String nome01, Long id) {
        this.nome02 = nome02;
        this.nome03 = nome03;
        this.nome01 = nome01;
        this.id = id;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNome03() {
        return nome03;
    }

    public void setNome03(String nome03) {
        this.nome03 = nome03;
    }

    public String getNome02() {
        return nome02;
    }

    public void setNome02(String nome02) {
        this.nome02 = nome02;
    }

    public String getNome01() {
        return nome01;
    }

    public void setNome01(String nome01) {
        this.nome01 = nome01;
    }
}
