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
public class ComparatorProdutoPorCodigoDecrescente implements Comparator<Produto> {

    @Override
    public int compare(Produto p1, Produto p2) {
        return Integer.compare(p2.getCodigo(), p1.getCodigo());
    }
}
