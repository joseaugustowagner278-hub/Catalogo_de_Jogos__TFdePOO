
package models;

import java.util.List;

public class JogoConsole extends Jogo {

    public JogoConsole(String nome, Genero generoPrincipal,
                       Avaliacao avaliacao, Integer anoLancamento,
                       Double notaMetacritic, Integer tempoJogo,
                       Integer quantidadeGeneros, TipoJogo tipoJogo,
                       Integer quantidadePlataformas,
                       List<Plataforma> plataformas,
                       ClassificacaoIndicativa classificacaoIndicativa) {

        super(nome, generoPrincipal, avaliacao, anoLancamento,
                notaMetacritic, tempoJogo, quantidadeGeneros,
                tipoJogo, quantidadePlataformas, plataformas,
                classificacaoIndicativa);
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
