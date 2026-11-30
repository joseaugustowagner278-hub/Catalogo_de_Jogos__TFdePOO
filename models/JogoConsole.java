
package models;

import java.util.List;

public class JogoConsole extends Jogo {

    public JogoConsole(String nome, Genero generoPrincipal,
                       Avaliacao avaliacao, EstatisticasJogo estatisticas,
                       TipoJogo tipoJogo, List<Plataforma> plataformas,
                       ClassificacaoIndicativa classificacaoIndicativa) {

        super(nome, generoPrincipal, avaliacao, estatisticas,
                tipoJogo, plataformas, classificacaoIndicativa);
    }

    // Verifica se o jogo possui disponibilidade para consoles.
    @Override
    public String getDescricaoDisponibilidade() {
        if (possuiPlataforma("Console")) {
            return "Disponível para consoles";
        }

        return "Não disponível para consoles";
    }
}
