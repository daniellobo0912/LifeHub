package br.com.lifehub;

import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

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
    public List<Tarefa> listar() throws SQLException, IOException {
        String sql = "SELECT * FROM tarefas";
        List<Tarefa> tarefas = new ArrayList<>();

        try (Connection conexao = ConexaoBanco.conectar();
             PreparedStatement comando = conexao.prepareStatement(sql);
             ResultSet resultado = comando.executeQuery()) {

            while (resultado.next()) {
                Tarefa tarefa = new Tarefa(
                        resultado.getInt("id"),
                        resultado.getString("titulo"),
                        resultado.getString("descricao"),
                        resultado.getObject("prazo", LocalDate.class),
                        Prioridade.valueOf(resultado.getString("prioridade")),
                        Status.valueOf(resultado.getString("status")),
                        resultado.getObject("data_conclusao", LocalDate.class),
                        resultado.getInt("usuario_id")
                        );

                tarefas.add(tarefa);
            }
        }

        return tarefas;
    }
}