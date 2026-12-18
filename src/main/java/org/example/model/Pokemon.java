package org.example.model;


import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.util.List;

@Document(collection ="pokemon")
public class Pokemon {

    @Id
    private String id;
    private String nome;
    private List<String> tipo;
    private int nivel;
    private List<String> habilidades;
    private String idAdestrador;

    public Pokemon() {
    }

    public Pokemon(String nome, List<String> tipo, int nivel, List<String> habilidades, String idAdestrador) {
        this.nome = nome;
        this.tipo = tipo;
        this.nivel = nivel;
        this.habilidades = habilidades;
        this.idAdestrador = idAdestrador;
    }

    public Pokemon(String id, String nome, List<String> tipo, int nivel, List<String> habilidades, String idAdestrador) {
        this.id = id;
        this.nome = nome;
        this.tipo = tipo;
        this.nivel = nivel;
        this.habilidades = habilidades;
        this.idAdestrador = idAdestrador;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public List<String> getTipo() {
        return tipo;
    }

    public void setTipo(List<String> tipo) {
        this.tipo = tipo;
    }

    public int getNivel() {
        return nivel;
    }

    public void setNivel(int nivel) {
        this.nivel = nivel;
    }

    public List<String> getHabilidades() {
        return habilidades;
    }

    public void setHabilidades(List<String> habilidades) {
        this.habilidades = habilidades;
    }

    public String getIdAdestrador() {
        return idAdestrador;
    }

    public void setIdAdestrador(String idAdestrador) {
        this.idAdestrador = idAdestrador;
    }
}