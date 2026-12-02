package br.com.casadocodigo.livraria.produtos;

import br.com.casadocodigo.livraria.Autor;

public class Ebook extends Livro implements Promocional {

//    private String nome;
//    private String descricao;
//    private double valor;
//    private br.com.casadocodigo.livraria.Autor autor;
    private String waterMark;

    public Ebook(Autor autor) {
        super (autor);
    }

    public void setWaterMark(String waterMark) {
        this.waterMark = waterMark;
    }

    public String getWaterMark() {
        return waterMark;
    }

    @Override
    public boolean aplicaDescontoDe(double porcentagem) {
        if (porcentagem > 0.15) {
            return false;
        }
        System.out.println("aplicando desconto no br.com.casadocodigo.livraria.produtos.Ebook");
        return super.aplicaDescontoDe(porcentagem);
    }
}
