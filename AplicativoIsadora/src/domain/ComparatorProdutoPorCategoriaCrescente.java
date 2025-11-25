/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */

package domain;

import java.util.Comparator;

/**
 *
 * @author isama
 */
public class ComparatorProdutoPorCategoriaCrescente implements Comparator<Produto> {

    @Override
    public int compare(Produto p1, Produto p2) {
        return p1.getCategoria().compareToIgnoreCase(p2.getCategoria());
    }
}
