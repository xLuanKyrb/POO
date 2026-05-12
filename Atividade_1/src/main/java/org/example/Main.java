package org.example;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;
import jakarta.persistence.TypedQuery;
import models.Aluno;
import models.Curso;
import models.Disciplina;
import models.Matricula;

import java.util.List;

public class Main {
    public static void main(String[] args) {
        EntityManagerFactory emf = Persistence.createEntityManagerFactory("projetoJPA");
        EntityManager em = emf.createEntityManager();

        em.getTransaction().begin();

        // --- PREPARAÇÃO DOS DADOS BÁSICOS ---
        Curso cursoAds = new Curso("Análise e Desenvolvimento de Sistemas");
        em.persist(cursoAds);

        Aluno alunoLima = new Aluno("Lima", "2024934349", cursoAds);
        Aluno alunoCarlos = new Aluno("Carlos", "111222333", cursoAds);
        em.persist(alunoLima);
        em.persist(alunoCarlos);


        // ==========================================
        // 1. INCLUIR DISCIPLINA
        // ==========================================
        Disciplina discBancoDados = new Disciplina("Banco de Dados", "80h", cursoAds);
        Disciplina discJava = new Disciplina("Programação Java", "120h", cursoAds);

        em.persist(discBancoDados);
        em.persist(discJava);
        System.out.println("✅ Disciplinas incluídas com sucesso!");


        // ==========================================
        // 2. INCLUIR MATRÍCULA
        // ==========================================
        // Lima se matricula em Banco de Dados e Java
        Matricula mat1 = new Matricula(alunoLima, discBancoDados);
        Matricula mat2 = new Matricula(alunoLima, discJava);

        // Carlos se matricula apenas em Banco de Dados
        Matricula mat3 = new Matricula(alunoCarlos, discBancoDados);

        em.persist(mat1);
        em.persist(mat2);
        em.persist(mat3);
        System.out.println("✅ Matrículas incluídas com sucesso!\n");

        em.getTransaction().commit();


        // ==========================================
        // 3. LISTAR DISCIPLINAS DE UM CURSO
        // ==========================================
        System.out.println("--- Disciplinas do Curso: " + cursoAds.getNome() + " ---");
        String jpqlCurso = "SELECT d FROM Disciplina d WHERE d.curso.id = :idCurso";
        List<Disciplina> disciplinasDoCurso = em.createQuery(jpqlCurso, Disciplina.class)
                .setParameter("idCurso", cursoAds.getId())
                .getResultList();

        for (Disciplina d : disciplinasDoCurso) {
            System.out.println("- " + d.getNome() + " (" + d.getCargaHoraria() + ")");
        }


        // ==========================================
        // 4. LISTAR DISCIPLINAS DE UM ALUNO
        // ==========================================
        System.out.println("\n--- Disciplinas do Aluno: " + alunoLima.getNome() + " ---");
        String jpqlAluno = "SELECT m.disciplina FROM Matricula m WHERE m.aluno.id = :idAluno";
        List<Disciplina> disciplinasDoAluno = em.createQuery(jpqlAluno, Disciplina.class)
                .setParameter("idAluno", alunoLima.getId())
                .getResultList();

        for (Disciplina d : disciplinasDoAluno) {
            System.out.println("- " + d.getNome());
        }


        // ==========================================
        // 5. LISTAR ALUNOS DE UMA DISCIPLINA
        // ==========================================
        System.out.println("\n--- Alunos matriculados em: " + discBancoDados.getNome() + " ---");
        String jpqlDisciplina = "SELECT m.aluno FROM Matricula m WHERE m.disciplina.id = :idDisciplina";
        List<Aluno> alunosDaDisciplina = em.createQuery(jpqlDisciplina, Aluno.class)
                .setParameter("idDisciplina", discBancoDados.getId())
                .getResultList();

        for (Aluno a : alunosDaDisciplina) {
            System.out.println("- " + a.getNome() + " (RA: " + a.getRa() + ")");
        }

        // Fechando as conexões
        em.close();
        emf.close();
    }
}