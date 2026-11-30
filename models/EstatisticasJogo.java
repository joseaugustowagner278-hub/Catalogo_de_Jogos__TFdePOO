
package models;

import java.io.Serializable;
import java.util.Objects;

public class EstatisticasJogo implements Serializable {

    private static final long serialVersionUID = 1L;

    private Integer anoLancamento;
    private Double notaMetacritic;
    private Integer tempoJogo;
    private Integer quantidadeGeneros;
    private Integer quantidadePlataformas;

    public EstatisticasJogo(Integer anoLancamento, Double notaMetacritic,
            Integer tempoJogo, Integer quantidadeGeneros,
            Integer quantidadePlataformas) {

        this.anoLancamento = anoLancamento;
        this.notaMetacritic = notaMetacritic;
        this.tempoJogo = tempoJogo;
        this.quantidadeGeneros = quantidadeGeneros;
        this.quantidadePlataformas = quantidadePlataformas;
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

    public Integer getQuantidadePlataformas() {
        return quantidadePlataformas;
    }

    public void setQuantidadePlataformas(Integer quantidadePlataformas) {
        this.quantidadePlataformas = quantidadePlataformas;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;

        EstatisticasJogo outra = (EstatisticasJogo) obj;

        return Objects.equals(anoLancamento, outra.anoLancamento)
                && Objects.equals(notaMetacritic, outra.notaMetacritic)
                && Objects.equals(tempoJogo, outra.tempoJogo)
                && Objects.equals(quantidadeGeneros, outra.quantidadeGeneros)
                && Objects.equals(quantidadePlataformas, outra.quantidadePlataformas);
    }

    @Override
    public int hashCode() {
        return Objects.hash(anoLancamento, notaMetacritic, tempoJogo,
                quantidadeGeneros, quantidadePlataformas);
    }

    @Override
    public String toString() {
        return "EstatisticasJogo{" +
                "anoLancamento=" + anoLancamento +
                ", notaMetacritic=" + notaMetacritic +
                ", tempoJogo=" + tempoJogo +
                ", quantidadeGeneros=" + quantidadeGeneros +
                ", quantidadePlataformas=" + quantidadePlataformas +
                '}';
    }
}
