
package tests;

import static org.junit.Assert.*;

import java.util.ArrayList;
import java.util.List;

import org.junit.Before;
import org.junit.Test;

import exceptions.JogoInvalidoException;
import models.*;
import repositories.JogoRepositorio;

public class JogoRepositorioTest {

    private JogoRepositorio repositorio;
    private JogoDigital jogo;

    // Prepara um repositório e um jogo antes de cada teste.
    @Before
    public void configurar() {
        repositorio = new JogoRepositorio();

        List<Plataforma> plataformas = new ArrayList<>();
        plataformas.add(new Plataforma("PC"));

        EstatisticasJogo estatisticas = new EstatisticasJogo(
                2011,
                93.0,
                50,
                2,
                1
        );

        jogo = new JogoDigital(
                "Minecraft",
                new Genero("Sandbox"),
                new Avaliacao(4.5, 1000),
                estatisticas,
                new TipoJogo("Singleplayer"),
                plataformas,
                new ClassificacaoIndicativa("Everyone 10+")
        );
    }

    // Verifica se um jogo é adicionado corretamente.
    @Test
    public void deveAdicionarJogo() {
        repositorio.adicionar(jogo);

        assertEquals(1, repositorio.quantidade());
    }

    // Verifica se a listagem retorna os jogos cadastrados.
    @Test
    public void deveListarJogos() {
        repositorio.adicionar(jogo);

        List<Jogo> jogos = repositorio.listarTodos();

        assertEquals(1, jogos.size());
        assertEquals(jogo, jogos.get(0));
    }

    // Verifica se a busca encontra um jogo pelo nome.
    @Test
    public void deveBuscarJogoPorNome() {
        repositorio.adicionar(jogo);

        Jogo resultado = repositorio.buscarPorNome("minecraft");

        assertNotNull(resultado);
        assertEquals(jogo, resultado);
    }

    // Verifica se a busca retorna null quando não encontra o jogo.
    @Test
    public void deveRetornarNullQuandoJogoNaoExiste() {
        Jogo resultado = repositorio.buscarPorNome("GTA V");

        assertNull(resultado);
    }

    // Verifica se um jogo pode ser removido do catálogo.
    @Test
    public void deveRemoverJogo() {
        repositorio.adicionar(jogo);

        boolean removido = repositorio.remover(jogo);

        assertTrue(removido);
        assertEquals(0, repositorio.quantidade());
    }

    // Verifica se a exceção personalizada é lançada para um jogo nulo.
    @Test(expected = JogoInvalidoException.class)
    public void naoDeveAdicionarJogoNulo() {
        repositorio.adicionar(null);
    }

    // Verifica se o método limpar remove todos os jogos.
    @Test
    public void deveLimparRepositorio() {
        repositorio.adicionar(jogo);

        repositorio.limpar();

        assertEquals(0, repositorio.quantidade());
    }
}
