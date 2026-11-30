
package models;

import java.util.List;

public class JogoDigital extends Jogo {

    public JogoDigital(String nome, Genero generoPrincipal,
                       Avaliacao avaliacao, EstatisticasJogo estatisticas,
                       TipoJogo tipoJogo, List<Plataforma> plataformas,
                       ClassificacaoIndicativa classificacaoIndicativa) {

        super(nome, generoPrincipal, avaliacao, estatisticas,
                tipoJogo, plataformas, classificacaoIndicativa);
    }

    // Retorna as plataformas digitais disponíveis para o jogo.
    @Override
    public String getDescricaoDisponibilidade() {
        StringBuilder descricao = new StringBuilder();

        if (possuiPlataforma("PC")) {
            descricao.append("PC");
        }

        if (possuiPlataforma("Mobile")) {
            if (descricao.length() > 0) {
                descricao.append(", ");
            }

            descricao.append("Mobile");
        }

        if (descricao.length() == 0) {
            return "Nenhuma plataforma digital disponível";
        }

        return descricao.toString();
    }
}
