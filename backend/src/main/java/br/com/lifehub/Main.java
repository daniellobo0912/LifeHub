package br.com.lifehub;

public class Main {

    static void main() throws Exception {
        TarefaDAO dao = new TarefaDAO();

        for (Tarefa tarefa : dao.listarPorStatus(Status.PENDENTE)) {
            System.out.println(tarefa.getId() + " | " + tarefa.getTitulo());
        }
}}