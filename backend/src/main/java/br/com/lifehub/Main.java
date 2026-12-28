package br.com.lifehub;

public class Main {

    static void main() throws Exception {
        Tarefa tarefa = new Tarefa("Estudar GROUP BY", Prioridade.ALTA, 1);
        tarefa.setDescricao("Primeira tarefa cadastrada pelo Java");

        TarefaDAO dao = new TarefaDAO();
        dao.inserir(tarefa);

        System.out.println("Tarefa cadastrada!");
    }
}