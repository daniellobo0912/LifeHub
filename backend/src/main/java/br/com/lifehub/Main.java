package br.com.lifehub;

import java.sql.Connection;


public class Main {
    static void main() throws Exception {
        try(Connection conexao = ConexaoBanco.conectar()){
            System.out.println("Conectou!");
        }
        }
    }

