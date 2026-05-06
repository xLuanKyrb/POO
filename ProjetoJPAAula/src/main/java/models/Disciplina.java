package models;

import jakarta.persistence.*;

@Entity
@Table(name = "disciplinas")
public class Disciplina {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column
    private String nome;

    @Column
    private String cargaHoraria;

    @ManyToOne
    @JoinColumn(name = "curso_id", nullable = false)
    private Curso curso;

    public Disciplina() {}

    public Disciplina(String nome, String cargaHoraria, Curso curso) {
        this.nome = nome;
        this.cargaHoraria = cargaHoraria;
        this.curso = curso;
    }

    // Getters
    public Long getId() { return id; }
    public String getNome() { return nome; }
    public String getCargaHoraria() { return cargaHoraria; }
    public Curso getCurso() { return curso; }
}