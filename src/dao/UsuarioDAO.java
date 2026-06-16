package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import model.Usuario;

public class UsuarioDAO {

	public Usuario autenticar(String login, String senha) {
		String sql = "SELECT  FROM usuario WHERE login = ? AND senha = ?";
		
		try {
			Connection conexao = new ConexaoDAO().conectar();
			PreparedStatement stmt = conexao.prepareStatement(sql);
			stmt.setString(1, login);
			stmt.setString(2, senha);
			ResultSet rs = stmt.executeQuery();
		} catch (SQLException e) {
			e.printStackTrace();
		}
		
		return null;
		
	}
	
}
