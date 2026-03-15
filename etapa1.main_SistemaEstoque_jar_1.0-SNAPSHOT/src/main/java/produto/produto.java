/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.produto to edit this template
 */
package produto;

/**
 *
 * @author ambro
 */
public class produto {
    int id;
    String nome;
    double preco;
    int quantidade;
    
    public produto (int id, String nome, double preco, int quantidade){
        this.id = id;
        this.nome = nome;
        this.preco = preco;
        this.quantidade = quantidade;
    }
    
    public void mostrarProduto() {
        System.out.println("Produto: " + nome);
        System.out.println("Preço: " + preco);
        System.out.println("Quantidade: " + quantidade);
    }
    
    public void retirarProduto(int qtd){
        if (qtd <= quantidade){
            quantidade -= qtd;
            System.out.println("Produto retirado do estoque");
        }
    }
    
    public void adicionarProduto (int qtd){
        quantidade +=qtd;
        System.out.println("Produto adicionado ao estoque");
    }
}
