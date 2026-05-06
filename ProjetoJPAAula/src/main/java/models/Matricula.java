package models;

import jakarta.persistence.*;
import java.util.Date;

@Entity
@Table(name = "matriculas")
public class Matricula {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column
    private Date dataMatricula;

    // Várias matrículas podem pertencer a um mesmo aluno
    @ManyToOne
    @JoinColumn(name = "aluno_id", nullable = false)
    private Aluno aluno;

    // Várias matrículas podem ser para uma mesma disciplina
    @ManyToOne
    @JoinColumn(name = "disciplina_id", nullable = false)
    private Disciplina disciplina;

    // Construtores
    public Matricula() {}

    public Matricula(Aluno aluno, Disciplina disciplina) {
        this.aluno = aluno;
        this.disciplina = disciplina;
        this.dataMatricula = new Date(); // Salva a data atual na hora de criar
    }

    // Getters
    public Long getId() { return id; }
    public Date getDataMatricula() { return dataMatricula; }
    public Aluno getAluno() { return aluno; }
    public Disciplina getDisciplina() { return disciplina; }
}