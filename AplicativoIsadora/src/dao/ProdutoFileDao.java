package dao;



import domain.ComparatorProdutoPorCodigoCrescente;
import domain.ComparatorProdutoPorCodigoDecrescente;
import domain.ComparatorProdutoPorCategoriaCrescente;
import domain.ComparatorProdutoPorCategoriaDecrescente;
import domain.ComparatorProdutoPorNomeCrescente;
import domain.ComparatorProdutoPorNomeDecrescente;
import domain.ComparatorProdutoPorPrecoCrescente;
import domain.ComparatorProdutoPorPrecoDecrescente;
import domain.ComparatorProdutoPorFabricanteCrescente;
import domain.ComparatorProdutoPorFabricanteDecrescente;
import domain.Produto;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.Collections;
import java.util.Vector;

/**
 *
 * @author isama
 */
public class ProdutoFileDao {

    public void salvarProdutos(Vector<Produto> produtos) throws FileNotFoundException, IOException, ClassNotFoundException {
        FileOutputStream arquivo = new FileOutputStream(ProdutoFileInformation.getCaminhoArquivo() + ProdutoFileInformation.getNomeArquivo());

        //Classe responsavel por inserir os objetos
        ObjectOutputStream objGravar = new ObjectOutputStream(arquivo);

        //Grava o objeto de vetor de produtos no arquivo
        objGravar.writeObject(produtos);
        objGravar.flush();
        objGravar.close();
        arquivo.flush();
        arquivo.close();
    }

    private boolean estaArquivoVazio() throws FileNotFoundException, IOException {
        //Carrega o arquivo
        String local_arquivo = ProdutoFileInformation.getCaminhoArquivo() + ProdutoFileInformation.getNomeArquivo();
        File arquivo = new File(local_arquivo);
        
        // Se o arquivo não existe, retorna true (vazio)
        if (!arquivo.exists()) {
            return true;
        }
        
        FileInputStream arquivoLeitura = new FileInputStream(local_arquivo);
        boolean estaVazio = (arquivoLeitura.read() == -1);
        arquivoLeitura.close();
        return estaVazio;
    }

    public Vector<Produto> obterProdutos() throws FileNotFoundException, IOException, ClassNotFoundException {
        //Carrega o arquivo
        if (estaArquivoVazio()) {
            return new Vector<Produto>();
        } else {
            //Classe responsavel por recuperar os objetos do arquivo
            String local_arquivo = ProdutoFileInformation.getCaminhoArquivo() + ProdutoFileInformation.getNomeArquivo();
            FileInputStream arquivoLeitura = new FileInputStream(local_arquivo);
            ObjectInputStream objLeitura = new ObjectInputStream(arquivoLeitura);
            Vector<Produto> vetor = (Vector<Produto>) objLeitura.readObject();
            objLeitura.close();
            arquivoLeitura.close();
            return vetor;
        }
    }

   
    public Vector<Produto> obterProdutos(String coluna, boolean crescente) throws FileNotFoundException, IOException, ClassNotFoundException {
        Vector<Produto> produtos = this.obterProdutos();
        if (coluna.equals("codigo")){
            if (crescente) Collections.sort(produtos, new ComparatorProdutoPorCodigoCrescente());
            else Collections.sort(produtos, new ComparatorProdutoPorCodigoDecrescente());
        }
        else if (coluna.equals("nome")){
            if (crescente) Collections.sort(produtos, new ComparatorProdutoPorNomeCrescente());
            else Collections.sort(produtos, new ComparatorProdutoPorNomeDecrescente());
        }
        else if (coluna.equals("categoria")){
            if (crescente) Collections.sort(produtos, new ComparatorProdutoPorCategoriaCrescente());
            else Collections.sort(produtos, new ComparatorProdutoPorCategoriaDecrescente());
        }
        else if (coluna.equals("preco")){
            if (crescente) Collections.sort(produtos, new ComparatorProdutoPorPrecoCrescente());
            else Collections.sort(produtos, new ComparatorProdutoPorPrecoDecrescente());
        }
        else if (coluna.equals("fabricante")){
            if (crescente) Collections.sort(produtos, new ComparatorProdutoPorFabricanteCrescente());
            else Collections.sort(produtos, new ComparatorProdutoPorFabricanteDecrescente());
        }
        return produtos;
    }
}
