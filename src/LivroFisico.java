import br.com.casadocodigo.livraria.Autor;

public class LivroFisico  extends Livro implements Promocional {

    public LivroFisico(Autor autor){
        super(autor);
    }

    public double getTaxaDeImpressao() {
        return this.getValor() * 0.05;
    }



}
