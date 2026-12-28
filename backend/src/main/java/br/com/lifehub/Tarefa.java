package br.com.lifehub;

import java.time.LocalDate;

public class Tarefa {
    private Integer id;
    private String titulo;
    private String descricao;
    private LocalDate prazo;
    private Prioridade prioridade;
    private Status status;
    private LocalDate dataConclusao;
    private Integer usuarioId;

    public Tarefa(String titulo, Prioridade prioridade, Integer usuarioId) {
        this.titulo = titulo;
        this.prioridade = prioridade;
        this.usuarioId = usuarioId;

        status = Status.PENDENTE;
    }

    public Tarefa(int id, String titulo, String descricao, LocalDate prazo, Prioridade prioridade, Status status, LocalDate dataConclusao, Integer usuarioId){
        this.id = id;
        this.titulo = titulo;
        this.descricao = descricao;
        this.prazo = prazo;
        this.prioridade = prioridade;
        this.status = status;
        this.dataConclusao = dataConclusao;
        this.usuarioId = usuarioId;

    }

    public void setDescricao(String descricao){
        this.descricao = descricao;
    }

    public void setPrazo(LocalDate prazo){
        this.prazo = prazo;
    }

    public void concluir(){
        status = Status.CONCLUIDO;
        dataConclusao = LocalDate.now();
    }

    public void reabrir(){
        status = Status.PENDENTE;
        dataConclusao = null;
    }

    public boolean estaAtrasada(){
        return prazo != null && prazo.isBefore(LocalDate.now()) && status != Status.CONCLUIDO;
    }

    public Integer getId() {
        return id;
    }

    public String getTitulo() {
        return titulo;
    }

    public String getDescricao() {
        return descricao;
    }

    public LocalDate getPrazo() {
        return prazo;
    }

    public Prioridade getPrioridade() {
        return prioridade;
    }

    public Status getStatus() {
        return status;
    }

    public LocalDate getDataConclusao() {
        return dataConclusao;
    }

    public Integer getUsuarioId() {
        return usuarioId;
    }
}
