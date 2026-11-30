
import java.io.IOException;
import java.util.List;

import exceptions.JogoInvalidoException;
import models.Jogo;
import repositories.ArquivoRepositorio;
import repositories.CsvRepositorio;
import repositories.JogoRepositorio;

public class Main {

    public static void main(String[] args) {

        JogoRepositorio jogoRepositorio = new JogoRepositorio();
        CsvRepositorio csvRepositorio = new CsvRepositorio();
        ArquivoRepositorio arquivoRepositorio = new ArquivoRepositorio();

        try {
            // Importa os jogos do arquivo CSV.
            List<Jogo> jogosImportados =
                    csvRepositorio.carregarJogos("data/jogos.csv");

            // Armazena os jogos no repositório.
            for (Jogo jogo : jogosImportados) {
                jogoRepositorio.adicionar(jogo);
            }

            System.out.println("Jogos importados: "
                    + jogoRepositorio.quantidade());

            // Grava os objetos em um arquivo binário.
            arquivoRepositorio.salvarJogos(
                    jogoRepositorio.listarTodos(),
                    "export/jogos.bin"
            );

            System.out.println("Arquivo binário salvo com sucesso!");

            // Recupera os objetos armazenados no arquivo binário.
            List<Jogo> jogosRecuperados =
                    arquivoRepositorio.carregarJogos("export/jogos.bin");

            System.out.println("Jogos recuperados: "
                    + jogosRecuperados.size());

        } catch (IOException e) {
            System.out.println("Erro ao acessar os arquivos: "
                    + e.getMessage());

        } catch (ClassNotFoundException e) {
            System.out.println("Erro ao recuperar os objetos: "
                    + e.getMessage());

        } catch (JogoInvalidoException e) {
            System.out.println("Erro ao cadastrar jogo: "
                    + e.getMessage());

        } catch (IllegalArgumentException e) {
            System.out.println("Erro nos dados: "
                    + e.getMessage());
        }
    }
}
