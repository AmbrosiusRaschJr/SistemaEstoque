/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package etapa1.main.sistemaestoque;

import estoque.estoque;
import produto.produto;

/**
 *
 * @author ambro
 */
public class SistemaEstoque {

    public static void main(String[] args) {
        produto p1 = new produto(1, "Maçã", 5.50, 100);
        produto p2 = new produto(2, "Banana", 4.00, 80);
        
        estoque estoque = new estoque();
        
        estoque.adicionarProduto(p1);
        estoque.adicionarProduto(p2);
        
        System.out.println("produtos no estoque:");
        estoque.listarProduto();
        
        p1.retirarProduto(10);
        
        System.out.println("\n estoque após retirada:");
        estoque.listarProduto();
    }
}
