/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package funcionario;

/**
 *
 * @author ambro
 */
public class funcionario {
    int id;
    String nome;
    String login;
    String senha;
    String TipoAcesso;
    
    public funcionario (int id, String nome, String login, String senha, String TipoAcesso){
        this.id = id;
        this.nome = nome;
        this.login = login;
        this.senha = senha;
        this.TipoAcesso = TipoAcesso;
    }
    
    public void mostrarFuncionarios(){
        System.out.println("Funcionário: " + nome);
        System.out.println("Login: " + login);
        System.out.println("Tipo de acesso: " + TipoAcesso);
    }
}
