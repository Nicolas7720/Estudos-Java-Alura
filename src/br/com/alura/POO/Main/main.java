import br.com.alura.POO.calculos.CalculadoraDeTempo;
import br.com.alura.POO.calculos.FiltroRecomendacao;
import br.com.alura.POO.model.Episodio;
import br.com.alura.POO.model.Filme;
import br.com.alura.POO.model.Serie;

import java.util.ArrayList;

public class main {
    public static void main(String[] args) {
        Filme meuFilme = new Filme("Demolidor", 2014, 180, 5);
        meuFilme.exibeFichaTecnica();

        meuFilme.avalia(8);
        meuFilme.avalia(9);
        meuFilme.avalia(10);
        System.out.println(meuFilme.getSomaDasAvaliacoes());
        System.out.println(meuFilme.getTotalDeAvaliacoes());
        System.out.println(meuFilme.media());

        Serie lost = new Serie(50, "Lost", 2000, 2, 12, false);

        System.out.println("A série " + lost.getNome() + " foi lançada em " + lost.getAnoDeLancamento() + ", ela possui " + lost.getTemporadas() + " Temporadas e cada uma tem " + lost.getEpisodiosPorTemporada() + " episódios");
        System.out.println("O programa possui um total de: " + lost.getDuracoesEmMinutos() + " Minutos");

        Filme outroFilme = new Filme("Avatar 2", 2023, 200, 9);

        CalculadoraDeTempo calculadora = new CalculadoraDeTempo();
        calculadora.calcularTempo(meuFilme);
        calculadora.calcularTempo(outroFilme);
        calculadora.calcularTempo(lost);
        System.out.println(calculadora.getTempoTotal());

        FiltroRecomendacao filtro = new FiltroRecomendacao();
        filtro.filtro(meuFilme);

        Episodio episodio = new Episodio();
        episodio.setNumero(1);
        episodio.setSerie(lost);
        episodio.setTotalDeVisualizacoes(300);
        filtro.filtro((episodio));

        Filme filmeDoNicolas = new Filme("Star Wars", 120, 1990, 10);

        ArrayList<Filme> listaDeFilme = new ArrayList<>();
        listaDeFilme.add(filmeDoNicolas);
        listaDeFilme.add(outroFilme);
        listaDeFilme.add(meuFilme);
        System.out.println("Tamanho da lista: " + listaDeFilme.size());
        System.out.println("Primeiro filme: " + listaDeFilme.get(0).getNome());
        System.out.println(listaDeFilme);
        System.out.println(listaDeFilme.get(0).toString());
        filmeDoNicolas.toString();
    }
}
