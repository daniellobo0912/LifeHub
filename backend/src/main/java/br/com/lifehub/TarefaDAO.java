package br.com.lifehub;

import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class TarefaDAO {

    public void inserir(Tarefa tarefa) throws SQLException, IOException {
        String sql = "INSERT INTO tarefas (titulo, descricao, prazo, prioridade, status, usuario_id) "
                + "VALUES (?, ?, ?, ?, ?, ?)";

        try (Connection conexao = ConexaoBanco.conectar();
             PreparedStatement comando = conexao.prepareStatement(sql)) {

            comando.setString(1, tarefa.getTitulo());
            comando.setString(2, tarefa.getDescricao());
            comando.setObject(3, tarefa.getPrazo());
            comando.setString(4, tarefa.getPrioridade().name());
            comando.setString(5, tarefa.getStatus().name());
            comando.setInt(6, tarefa.getUsuarioId());

            comando.executeUpdate();
        }
    }
}