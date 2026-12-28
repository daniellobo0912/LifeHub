package br.com.lifehub;

public class Main {

    static void main() throws Exception {
        TarefaDAO dao = new TarefaDAO();

        for (Tarefa tarefa : dao.listar()) {
            System.out.println(tarefa.getTitulo() + " | " + tarefa.getStatus() + " | " + tarefa.estaAtrasada());
        }
    }
}