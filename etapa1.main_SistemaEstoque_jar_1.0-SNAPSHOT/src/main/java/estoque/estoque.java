/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.estoque to edit this template
 */
package estoque;

import java.util.ArrayList;
import produto.produto;

/**
 *
 * @author ambro
 */
public class estoque {
    ArrayList <produto> listaProdutos = new ArrayList<>();
    
    public void adicionarProduto(produto p){
        listaProdutos.add(p);
        System.out.println("Produto adicionado ao estoque!");
    }
    
    public void listarProduto(){
        for (produto p : listaProdutos){
            p.mostrarProduto();
            System.out.println("----------");
        }
    }
}
