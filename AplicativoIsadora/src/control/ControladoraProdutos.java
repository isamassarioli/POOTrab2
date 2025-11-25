/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */

package control;

import dao.ProdutoFileDao;
import dao.*;
import domain.Produto;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Vector;


public class ControladoraProdutos {
    private Vector<Produto> produtos;
    private int marcador;
    ProdutoFileDao produtoDao;
    
    private String obterNomeColunaBanco(String coluna) {
        if (coluna.equals("Código"))
            return "codigo";
        if (coluna.equals("Nome"))
            return "nome";
        if (coluna.equals("Categoria"))
            return "categoria";
        if (coluna.equals("Preço"))
            return "preco";
        if (coluna.equals("Fabricante"))
            return "fabricante";
        return "id";
    }

    public ControladoraProdutos() {
        this.produtoDao = new ProdutoFileDao();
    }
    
    private void atualizarProduto(Produto produto, Vector linha){
        produto.setCodigo(Integer.parseInt(linha.get(0).toString()));
        produto.setNome(linha.get(1).toString());
        produto.setCategoria(linha.get(2).toString());
        produto.setPreco(Double.parseDouble(linha.get(3).toString()));
        produto.setFabricante(linha.get(4).toString());       
    }
    
    private Vector criarLinhaProduto(Produto produto) {
        Vector linha = new Vector();
        linha.addElement(String.valueOf(produto.getCodigo()));
        linha.addElement(produto.getNome());
        linha.addElement(produto.getCategoria());
        linha.addElement(String.valueOf(produto.getPreco()));
        linha.addElement(produto.getFabricante());
        return linha;
    }
    
    public void inserirNovoProduto(Vector linha) throws FileNotFoundException, IOException, ClassNotFoundException{
        Produto produto = new Produto();
        this.atualizarProduto(produto, linha);
        this.produtos.add(produto);
        produtoDao.salvarProdutos(this.produtos);
    }
    
    public void setMarcador(int marcador){
        this.marcador = marcador;
    }

    public void alterarProduto(Vector linha) throws FileNotFoundException, IOException, ClassNotFoundException {
        Produto produto = produtos.get(marcador);
        this.atualizarProduto(produto, linha);
        produtoDao.salvarProdutos(this.produtos);
    }
    
    public void  excluirProduto() throws FileNotFoundException, IOException, ClassNotFoundException{
        produtos.remove(marcador);
        produtoDao.salvarProdutos(this.produtos);
    }
    
    private Vector<Produto> obterProdutos(String coluna, boolean crescente) throws FileNotFoundException, IOException, ClassNotFoundException{
        String nomeColunaBanco = this.obterNomeColunaBanco(coluna);
        produtos = produtoDao.obterProdutos(nomeColunaBanco, crescente);
        return produtos; 
    }

    public Vector obterLinhasProdutos(String coluna, boolean crescente) throws FileNotFoundException, IOException, ClassNotFoundException {
        Vector<Produto> produtos = obterProdutos(coluna, crescente);
        Vector linhas = new Vector();
        
        // Montando as linhas
        for(int i = 0; i < produtos.size(); i++){
            Produto produto = produtos.get(i);
            linhas.addElement(this.criarLinhaProduto(produto));
        }
        return linhas;
    }
}
