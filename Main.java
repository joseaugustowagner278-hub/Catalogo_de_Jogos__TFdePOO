import java.io.File;
import java.io.IOException;
import java.util.List;

import javax.swing.JOptionPane;
import javax.swing.SwingUtilities;

import exceptions.JogoInvalidoException;
import models.Jogo;
import repositories.CsvRepositorio;
import repositories.JogoRepositorio;
import ui.CatalogoJogosGUI;

public class Main {

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> iniciarAplicacao());
    }

    private static void iniciarAplicacao() {
        File diretorioProjeto = localizarProjeto();
        File arquivoCsv = new File(diretorioProjeto, "data/jogos.csv");

        try {
            List<Jogo> jogosImportados = new CsvRepositorio()
                    .carregarJogos(arquivoCsv.getPath());
            JogoRepositorio repositorio = new JogoRepositorio();

            for (Jogo jogo : jogosImportados) {
                repositorio.adicionar(jogo);
            }

            new CatalogoJogosGUI(repositorio,
                    new File(diretorioProjeto, "export/jogos.bin")).setVisible(true);
        } catch (IOException | JogoInvalidoException | IllegalArgumentException e) {
            JOptionPane.showMessageDialog(null,
                    "Não foi possível carregar o catálogo:\n" + e.getMessage(),
                    "Erro ao iniciar", JOptionPane.ERROR_MESSAGE);
        }
    }

    private static File localizarProjeto() {
        File atual = new File(".");
        if (new File(atual, "data/jogos.csv").isFile()) {
            return atual;
        }

        File pastaAninhada = new File(atual, "Catalogo_de_Jogos__TFdePOO-main");
        if (new File(pastaAninhada, "data/jogos.csv").isFile()) {
            return pastaAninhada;
        }

        return atual;
    }
}
