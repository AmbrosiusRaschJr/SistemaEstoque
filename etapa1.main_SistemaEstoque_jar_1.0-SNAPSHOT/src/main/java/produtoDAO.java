
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author ambro
 */
public class produtoDAO {
     public void cadastrar(String nome, int quantidade, double preco) {

        try {

            Connection conn = conexao.conectar();

            String sql = "INSERT INTO produto (nome, quantidade, preco) VALUES (?, ?, ?)";

            PreparedStatement stmt = conn.prepareStatement(sql);

            stmt.setString(1, nome);
            stmt.setInt(2, quantidade);
            stmt.setDouble(3, preco);

            stmt.execute();

            System.out.println("Produto cadastrado!");

        } catch (Exception e) {

            System.out.println("Erro: " + e.getMessage());

        }
    }
     
     public ResultSet listarProdutos() {

        try {

            Connection conn = conexao.conectar();

            String sql = "SELECT * FROM produto";

            PreparedStatement stmt = conn.prepareStatement(sql);

            return stmt.executeQuery();

        } catch (Exception e) {

            System.out.println("Erro: " + e.getMessage());
            return null;

        }
    }

}
