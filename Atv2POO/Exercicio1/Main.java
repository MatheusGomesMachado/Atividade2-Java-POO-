package Exercicio1;

import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        ArrayList<Aluno> alunos = new ArrayList<>();

        // Adicionando 3 alunos
        alunos.add(new Aluno("Ana Silva", "2021001", "Engenharia"));
        alunos.add(new Aluno("Carlos Souza", "2021002", "Direito"));
        alunos.add(new Aluno("Mariana Lima", "2021003", "Medicina"));

        for (Aluno aluno : alunos) {
            System.out.println(aluno);
        }
    }
}
