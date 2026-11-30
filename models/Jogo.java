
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
    private Integer anoLancamento;
    private Double notaMetacritic;
    private Integer tempoJogo;
    private Integer quantidadeGeneros;
    private TipoJogo tipoJogo;
    private Integer quantidadePlataformas;
    private List<Plataforma> plataformas;
    private ClassificacaoIndicativa classificacaoIndicativa;

    public Jogo(String nome, Genero generoPrincipal, Avaliacao avaliacao,
            Integer anoLancamento, Double notaMetacritic,
            Integer tempoJogo, Integer quantidadeGeneros,
            TipoJogo tipoJogo, Integer quantidadePlataformas,
            List<Plataforma> plataformas,
            ClassificacaoIndicativa classificacaoIndicativa) {

        this.nome = nome;
        this.generoPrincipal = generoPrincipal;
        this.avaliacao = avaliacao;
        this.anoLancamento = anoLancamento;
        this.notaMetacritic = notaMetacritic;
        this.tempoJogo = tempoJogo;
        this.quantidadeGeneros = quantidadeGeneros;
        this.tipoJogo = tipoJogo;
        this.quantidadePlataformas = quantidadePlataformas;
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

    public Integer getAnoLancamento() {
        return anoLancamento;
    }

    public void setAnoLancamento(Integer anoLancamento) {
        this.anoLancamento = anoLancamento;
    }

    public Double getNotaMetacritic() {
        return notaMetacritic;
    }

    public void setNotaMetacritic(Double notaMetacritic) {
        this.notaMetacritic = notaMetacritic;
    }

    public Integer getTempoJogo() {
        return tempoJogo;
    }

    public void setTempoJogo(Integer tempoJogo) {
        this.tempoJogo = tempoJogo;
    }

    public Integer getQuantidadeGeneros() {
        return quantidadeGeneros;
    }

    public void setQuantidadeGeneros(Integer quantidadeGeneros) {
        this.quantidadeGeneros = quantidadeGeneros;
    }

    public TipoJogo getTipoJogo() {
        return tipoJogo;
    }

    public void setTipoJogo(TipoJogo tipoJogo) {
        this.tipoJogo = tipoJogo;
    }

    public Integer getQuantidadePlataformas() {
        return quantidadePlataformas;
    }

    public void setQuantidadePlataformas(Integer quantidadePlataformas) {
        this.quantidadePlataformas = quantidadePlataformas;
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
                && Objects.equals(anoLancamento, outro.anoLancamento);
    }

    @Override
    public int hashCode() {
        return Objects.hash(nome, anoLancamento);
    }

    // Retorna as principais informações do jogo em formato de texto.
    @Override
    public String toString() {
        return "Jogo{" +
                "nome='" + nome + '\'' +
                ", generoPrincipal=" + generoPrincipal +
                ", avaliacao=" + avaliacao +
                ", anoLancamento=" + anoLancamento +
                ", tipoJogo=" + tipoJogo +
                ", plataformas=" + plataformas +
                ", classificacaoIndicativa=" + classificacaoIndicativa +
                '}';
    }
}
