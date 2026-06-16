package dao;

import java.sql.Connection;

public class TesteConexao {

	public static void main(String[] args) {
		ConexaoDAO testeconexao = new ConexaoDAO();
		
		Connection conexao = testeconexao.conectar();
		
		if (conexao!=null) {
			System.out.println("Conexão realizada com sucesso!");
		} else {
			System.out.println("Ocorreu alguma falha ao se conectar ao banco de dados.");
		}
		
	}

}
