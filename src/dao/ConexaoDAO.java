package dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConexaoDAO {

	String serverName = "localhost";
	String mydatabase = "pedido_interno_impressao";
	String username = "root";
	String password = "123456";
	String url = "jdbc:mysql://" + serverName + ":3306/" + mydatabase;

	public Connection conectar() {
		try {
			Connection conexao = DriverManager.getConnection(url, username, password);
			return conexao;

		} catch (SQLException e) {
			e.printStackTrace();
			System.out.println("Erro ao conectar com o Banco de Dados");
			return null;

		}

	}

}
