package models;

import jakarta.persistence.*;

@Entity
@Table(name = "alunos")
public class Aluno {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String nome;

    @Column(nullable = false, unique = true)
    private String ra;

    @ManyToOne
    @JoinColumn(name = "curso_id") // Nome da FK que será criada no banco
    private Curso curso;

    // Construtor vazio (obrigatório no JPA)
    public Aluno() {}

    // Construtor com parâmetros
    public Aluno(String nome, String ra, Curso curso) {
        this.nome = nome;
        this.ra = ra;
        this.curso = curso;
    }

    // Getters
    public Long getId() { return id; }
    public String getNome() { return nome; }
    public String getRa() { return ra; }
    public Curso getCurso() { return curso; }

    // Setters (opcional, mas recomendado)
    public void setNome(String nome) { this.nome = nome; }
    public void setRa(String ra) { this.ra = ra; }
    public void setCurso(Curso curso) { this.curso = curso; }
}