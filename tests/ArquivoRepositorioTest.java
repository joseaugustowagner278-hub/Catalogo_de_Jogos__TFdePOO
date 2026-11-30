
package tests;

import static org.junit.Assert.*;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import org.junit.Before;
import org.junit.Test;

import models.*;
import repositories.ArquivoRepositorio;

public class ArquivoRepositorioTest {

    private ArquivoRepositorio repositorio;
    private List<Jogo> jogos;
    private final String caminho = "export/teste_jogos.dat";

    // Prepara os objetos utilizados nos testes.
    @Before
    public void configurar() {
        repositorio = new ArquivoRepositorio();
        jogos = new ArrayList<>();

        List<Plataforma> plataformas = new ArrayList<>();
        plataformas.add(new Plataforma("PC"));

        EstatisticasJogo estatisticas = new EstatisticasJogo(
                2011,
                93.0,
                50,
                2,
                1
        );

        JogoDigital jogo = new JogoDigital(
                "Minecraft",
                new Genero("Sandbox"),
                new Avaliacao(4.5, 1000),
                estatisticas,
                new TipoJogo("Singleplayer"),
                plataformas,
                new ClassificacaoIndicativa("Everyone 10+")
        );

        jogos.add(jogo);
    }

    // Grava os jogos em um arquivo binário.
    @Test
    public void deveSalvarJogos() throws IOException {
        repositorio.salvarJogos(jogos, caminho);

        File arquivo = new File(caminho);

        assertTrue(arquivo.exists());
        assertTrue(arquivo.length() > 0);
    }

    // Recupera os jogos e verifica a quantidade de objetos.
    @Test
    public void deveCarregarJogos() throws IOException, ClassNotFoundException {
        repositorio.salvarJogos(jogos, caminho);

        List<Jogo> recuperados = repositorio.carregarJogos(caminho);

        assertEquals(jogos.size(), recuperados.size());
    }

    // Verifica se os dados permanecem iguais após a desserialização.
    @Test
    public void devePreservarDadosDosJogos()
            throws IOException, ClassNotFoundException {

        repositorio.salvarJogos(jogos, caminho);

        List<Jogo> recuperados = repositorio.carregarJogos(caminho);

        Jogo original = jogos.get(0);
        Jogo recuperado = recuperados.get(0);

        assertEquals(original.getNome(), recuperado.getNome());
        assertEquals(original.getGeneroPrincipal().getNome(),
                recuperado.getGeneroPrincipal().getNome());
        assertEquals(original.getAvaliacao().getNota(),
                recuperado.getAvaliacao().getNota());
        assertEquals(original.getTipoJogo().getTipo(),
                recuperado.getTipoJogo().getTipo());

        // Verifica os dados armazenados em EstatisticasJogo.
        assertEquals(original.getEstatisticas().getAnoLancamento(),
                recuperado.getEstatisticas().getAnoLancamento());
        assertEquals(original.getEstatisticas().getNotaMetacritic(),
                recuperado.getEstatisticas().getNotaMetacritic());
        assertEquals(original.getEstatisticas().getTempoJogo(),
                recuperado.getEstatisticas().getTempoJogo());
        assertEquals(original.getEstatisticas().getQuantidadeGeneros(),
                recuperado.getEstatisticas().getQuantidadeGeneros());
        assertEquals(original.getEstatisticas().getQuantidadePlataformas(),
                recuperado.getEstatisticas().getQuantidadePlataformas());
    }

    // Verifica se um arquivo inexistente gera IOException.
    @Test(expected = IOException.class)
    public void deveTratarArquivoInexistente()
            throws IOException, ClassNotFoundException {

        repositorio.carregarJogos("export/arquivo_inexistente.dat");
    }

    // Verifica se uma lista vazia também pode ser gravada e recuperada.
    @Test
    public void deveSalvarListaVazia()
            throws IOException, ClassNotFoundException {

        repositorio.salvarJogos(new ArrayList<>(), caminho);

        List<Jogo> recuperados = repositorio.carregarJogos(caminho);

        assertTrue(recuperados.isEmpty());
    }
}
