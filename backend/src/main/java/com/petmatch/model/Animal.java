package com.petmatch.model;

import jakarta.persistence.*;

@Entity
public class Animal {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nome;
    private String especie;
    private String porte;
    private int idade;
    private String descricao;

    private String energia;
    private String comportamento;

    private String status;

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }

    public String getEspecie() { return especie; }
    public void setEspecie(String especie) { this.especie = especie; }

    public String getPorte() { return porte; }
    public void setPorte(String porte) { this.porte = porte; }

    public int getIdade() { return idade; }
    public void setIdade(int idade) { this.idade = idade; }

    public String getDescricao() { return descricao; }
    public void setDescricao(String descricao) { this.descricao = descricao; }

    public String getEnergia() { return energia; }
    public void setEnergia(String energia) { this.energia = energia; }

    public String getComportamento() { return comportamento; }
    public void setComportamento(String comportamento) { this.comportamento = comportamento; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
}
