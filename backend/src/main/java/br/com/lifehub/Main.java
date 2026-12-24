package br.com.lifehub;

import java.time.LocalDate;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    static void main() {
        Tarefa tarefa = new Tarefa("Estudar", Prioridade.ALTA, 1);

        IO.println("Atrasada? " + tarefa.estaAtrasada());
        tarefa.setPrazo(LocalDate.of(2026, 12, 21));
        System.out.println("Atrasada? " + tarefa.estaAtrasada());

        tarefa.concluir();
        System.out.println("Atrasada? " + tarefa.estaAtrasada());

        tarefa.reabrir();
        System.out.println("Atrasada? " + tarefa.estaAtrasada());
        }

    }

