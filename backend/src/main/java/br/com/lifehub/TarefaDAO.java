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
                tarefas.add(montarTarefa(resultado));
            }
        }

        return tarefas;
    }

    public List<Tarefa> listarPorStatus(Status status) throws SQLException, IOException {
        String sql = "SELECT * FROM tarefas WHERE status = ?";
        List<Tarefa> tarefas = new ArrayList<>();

        try (Connection conexao = ConexaoBanco.conectar();
             PreparedStatement comando = conexao.prepareStatement(sql)) {

            comando.setString(1, status.name());

            try (ResultSet resultado = comando.executeQuery()) {
                while (resultado.next()) {
                    tarefas.add(montarTarefa(resultado));
                }
            }
        }

        return tarefas;
    }

    public void atualizar(Tarefa tarefa) throws SQLException, IOException {
        String sql = "UPDATE tarefas SET titulo = ?, descricao = ?, prazo = ?, "
                + "prioridade = ?, status = ?, data_conclusao = ? WHERE id = ?";

        try (Connection conexao = ConexaoBanco.conectar();
             PreparedStatement comando = conexao.prepareStatement(sql)) {

            comando.setString(1, tarefa.getTitulo());
            comando.setString(2, tarefa.getDescricao());
            comando.setObject(3, tarefa.getPrazo());
            comando.setString(4, tarefa.getPrioridade().name());
            comando.setString(5, tarefa.getStatus().name());
            comando.setObject(6, tarefa.getDataConclusao());
            comando.setInt(7, tarefa.getId());

            comando.executeUpdate();
        }
    }

    public void excluir(int id) throws SQLException, IOException {
        String sql = "DELETE FROM tarefas WHERE id = ?";

        try (Connection conexao = ConexaoBanco.conectar();
             PreparedStatement comando = conexao.prepareStatement(sql)) {

            comando.setInt(1, id);
            comando.executeUpdate();
        }
    }

    private Tarefa montarTarefa(ResultSet resultado) throws SQLException {
        return new Tarefa(
                resultado.getInt("id"),
                resultado.getString("titulo"),
                resultado.getString("descricao"),
                resultado.getObject("prazo", LocalDate.class),
                Prioridade.valueOf(resultado.getString("prioridade")),
                Status.valueOf(resultado.getString("status")),
                resultado.getObject("data_conclusao", LocalDate.class),
                resultado.getInt("usuario_id"));
    }
}