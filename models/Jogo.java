
package models;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public abstract class Jogo implements Serializable {

    private static final long serialVersionUID = 1L;

    private String nome;
    private Genero generoPrincipal;
    private Avaliacao avaliacao;
    private EstatisticasJogo estatisticas;
    private TipoJogo tipoJogo;
    private List<Plataforma> plataformas;
    private ClassificacaoIndicativa classificacaoIndicativa;

    public Jogo(String nome, Genero generoPrincipal, Avaliacao avaliacao,
            EstatisticasJogo estatisticas, TipoJogo tipoJogo,
            List<Plataforma> plataformas,
            ClassificacaoIndicativa classificacaoIndicativa) {

        this.nome = nome;
        this.generoPrincipal = generoPrincipal;
        this.avaliacao = avaliacao;
        this.estatisticas = estatisticas;
        this.tipoJogo = tipoJogo;
        this.plataformas = new ArrayList<>(plataformas);
        this.classificacaoIndicativa = classificacaoIndicativa;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public Genero getGeneroPrincipal() {
        return generoPrincipal;
    }

    public void setGeneroPrincipal(Genero generoPrincipal) {
        this.generoPrincipal = generoPrincipal;
    }

    public Avaliacao getAvaliacao() {
        return avaliacao;
    }

    public void setAvaliacao(Avaliacao avaliacao) {
        this.avaliacao = avaliacao;
    }

    public EstatisticasJogo getEstatisticas() {
        return estatisticas;
    }

    public void setEstatisticas(EstatisticasJogo estatisticas) {
        this.estatisticas = estatisticas;
    }

    // Mantém os métodos antigos, acessando os dados de EstatisticasJogo.
    public Integer getAnoLancamento() {
        return estatisticas.getAnoLancamento();
    }

    public void setAnoLancamento(Integer anoLancamento) {
        estatisticas.setAnoLancamento(anoLancamento);
    }

    public Double getNotaMetacritic() {
        return estatisticas.getNotaMetacritic();
    }

    public void setNotaMetacritic(Double notaMetacritic) {
        estatisticas.setNotaMetacritic(notaMetacritic);
    }

    public Integer getTempoJogo() {
        return estatisticas.getTempoJogo();
    }

    public void setTempoJogo(Integer tempoJogo) {
        estatisticas.setTempoJogo(tempoJogo);
    }

    public Integer getQuantidadeGeneros() {
        return estatisticas.getQuantidadeGeneros();
    }

    public void setQuantidadeGeneros(Integer quantidadeGeneros) {
        estatisticas.setQuantidadeGeneros(quantidadeGeneros);
    }

    public Integer getQuantidadePlataformas() {
        return estatisticas.getQuantidadePlataformas();
    }

    public void setQuantidadePlataformas(Integer quantidadePlataformas) {
        estatisticas.setQuantidadePlataformas(quantidadePlataformas);
    }

    public TipoJogo getTipoJogo() {
        return tipoJogo;
    }

    public void setTipoJogo(TipoJogo tipoJogo) {
        this.tipoJogo = tipoJogo;
    }

    public List<Plataforma> getPlataformas() {
        return new ArrayList<>(plataformas);
    }

    public void setPlataformas(List<Plataforma> plataformas) {
        this.plataformas = new ArrayList<>(plataformas);
    }

    public ClassificacaoIndicativa getClassificacaoIndicativa() {
        return classificacaoIndicativa;
    }

    public void setClassificacaoIndicativa(
            ClassificacaoIndicativa classificacaoIndicativa) {
        this.classificacaoIndicativa = classificacaoIndicativa;
    }

    // Verifica se o jogo está disponível em determinada plataforma.
    public boolean possuiPlataforma(String nomePlataforma) {
        for (Plataforma plataforma : plataformas) {
            if (plataforma.getNome().equalsIgnoreCase(nomePlataforma)) {
                return true;
            }
        }

        return false;
    }

    // Cada tipo de jogo deverá apresentar sua própria descrição.
    public abstract String getDescricaoDisponibilidade();

    // Compara dois jogos pelo nome e ano de lançamento.
    @Override
    public boolean equals(Object obj) {
        if (this == obj)
            return true;
        if (obj == null || getClass() != obj.getClass())
            return false;

        Jogo outro = (Jogo) obj;

        return Objects.equals(nome, outro.nome)
                && Objects.equals(getAnoLancamento(), outro.getAnoLancamento());
    }

    @Override
    public int hashCode() {
        return Objects.hash(nome, getAnoLancamento());
    }

    // Retorna as principais informações do jogo em formato de texto.
    @Override
    public String toString() {
        return "Jogo{" +
                "nome='" + nome + '\'' +
                ", generoPrincipal=" + generoPrincipal +
                ", avaliacao=" + avaliacao +
                ", estatisticas=" + estatisticas +
                ", tipoJogo=" + tipoJogo +
                ", plataformas=" + plataformas +
                ", classificacaoIndicativa=" + classificacaoIndicativa +
                '}';
    }
}
