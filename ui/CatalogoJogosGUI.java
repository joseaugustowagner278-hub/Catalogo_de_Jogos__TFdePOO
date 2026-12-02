package ui;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Component;
import java.awt.Cursor;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.io.File;
import java.io.IOException;
import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

import javax.swing.BorderFactory;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JCheckBox;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.ListSelectionModel;
import javax.swing.SwingConstants;
import javax.swing.UIManager;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;
import javax.swing.table.AbstractTableModel;
import javax.swing.table.DefaultTableCellRenderer;

import exceptions.JogoInvalidoException;
import models.Avaliacao;
import models.ClassificacaoIndicativa;
import models.EstatisticasJogo;
import models.Genero;
import models.Jogo;
import models.JogoConsole;
import models.JogoDigital;
import models.Plataforma;
import models.TipoJogo;
import repositories.ArquivoRepositorio;
import repositories.JogoRepositorio;

/** Janela principal do catálogo de jogos. */
public class CatalogoJogosGUI extends JFrame {

    private static final Color FUNDO = new Color(14, 18, 32);
    private static final Color PAINEL = new Color(23, 29, 48);
    private static final Color PAINEL_CLARO = new Color(31, 39, 62);
    private static final Color TEXTO = new Color(239, 242, 250);
    private static final Color TEXTO_SECUNDARIO = new Color(157, 168, 192);
    private static final Color DESTAQUE = new Color(120, 105, 255);
    private static final Color LINHA = new Color(45, 54, 78);

    private final JogoRepositorio repositorio;
    private final File arquivoExportacao;
    private final ModeloTabela modeloTabela = new ModeloTabela();
    private final List<Jogo> jogosVisiveis = new ArrayList<>();
    private final DecimalFormat formatoNota = new DecimalFormat("0.0#");

    private final JTextField campoBusca = new JTextField();
    private final JComboBox<String> filtroGenero = new JComboBox<>();
    private final JComboBox<String> filtroPlataforma = new JComboBox<>(
            new String[] { "Todas as plataformas", "PC", "Console", "Mobile" });
    private final JTable tabela = new JTable(modeloTabela);
    private final JLabel quantidadeLabel = new JLabel("0 jogos");
    private final JLabel detalheTitulo = new JLabel("Selecione um jogo");
    private final JLabel detalheGenero = new JLabel("—");
    private final JLabel detalheAno = new JLabel("—");
    private final JLabel detalheNota = new JLabel("—");
    private final JLabel detalheMetacritic = new JLabel("—");
    private final JLabel detalhePlataformas = new JLabel("—");
    private final JLabel detalheTipo = new JLabel("—");
    private final JLabel detalheClassificacao = new JLabel("—");
    private final JLabel totalLabel = new JLabel("0");
    private final JLabel generosLabel = new JLabel("0");
    private final JLabel mediaLabel = new JLabel("—");
    private final JLabel mensagemLabel = new JLabel("Catálogo carregado.");

    public CatalogoJogosGUI(JogoRepositorio repositorio, File arquivoExportacao) {
        super("Ludoteca | Catálogo de jogos");
        this.repositorio = repositorio;
        this.arquivoExportacao = arquivoExportacao;

        configurarJanela();
        montarInterface();
        atualizarFiltrosDeGenero();
        atualizarTabela();
        atualizarResumo();
    }

    private void configurarJanela() {
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setMinimumSize(new Dimension(1050, 680));
        setSize(1280, 800);
        setLocationRelativeTo(null);
        getContentPane().setBackground(FUNDO);
        UIManager.put("OptionPane.background", PAINEL);
        UIManager.put("Panel.background", PAINEL);
        UIManager.put("OptionPane.messageForeground", TEXTO);
    }

    private void montarInterface() {
        JPanel raiz = new JPanel(new BorderLayout(0, 22));
        raiz.setBackground(FUNDO);
        raiz.setBorder(BorderFactory.createEmptyBorder(26, 30, 20, 30));

        raiz.add(criarCabecalho(), BorderLayout.NORTH);
        raiz.add(criarConteudo(), BorderLayout.CENTER);
        raiz.add(criarRodape(), BorderLayout.SOUTH);
        setContentPane(raiz);
    }

    private JPanel criarCabecalho() {
        JPanel cabecalho = new JPanel(new BorderLayout(20, 0));
        cabecalho.setOpaque(false);

        JPanel identidade = new JPanel(new BorderLayout(14, 0));
        identidade.setOpaque(false);
        JLabel icone = new JLabel("L", SwingConstants.CENTER);
        icone.setOpaque(true);
        icone.setBackground(DESTAQUE);
        icone.setForeground(Color.WHITE);
        icone.setFont(new Font("Segoe UI", Font.BOLD, 24));
        icone.setPreferredSize(new Dimension(48, 48));

        JPanel titulos = new JPanel();
        titulos.setOpaque(false);
        titulos.setLayout(new BoxLayout(titulos, BoxLayout.Y_AXIS));
        JLabel marca = new JLabel("LUDOTECA");
        marca.setFont(new Font("Segoe UI", Font.BOLD, 12));
        marca.setForeground(new Color(172, 162, 255));
        JLabel titulo = new JLabel("Catálogo de jogos");
        titulo.setFont(new Font("Segoe UI", Font.BOLD, 25));
        titulo.setForeground(TEXTO);
        titulos.add(marca);
        titulos.add(Box.createVerticalStrut(3));
        titulos.add(titulo);
        identidade.add(icone, BorderLayout.WEST);
        identidade.add(titulos, BorderLayout.CENTER);

        JPanel botoes = new JPanel();
        botoes.setOpaque(false);
        JButton salvar = criarBotao("Salvar catálogo", false);
        salvar.addActionListener(e -> salvarCatalogo());
        JButton adicionar = criarBotao("+  Adicionar jogo", true);
        adicionar.addActionListener(e -> abrirCadastro());
        botoes.add(salvar);
        botoes.add(Box.createHorizontalStrut(8));
        botoes.add(adicionar);

        cabecalho.add(identidade, BorderLayout.WEST);
        cabecalho.add(botoes, BorderLayout.EAST);
        return cabecalho;
    }

    private JPanel criarConteudo() {
        JPanel conteudo = new JPanel(new BorderLayout(0, 20));
        conteudo.setOpaque(false);
        conteudo.add(criarCartoesResumo(), BorderLayout.NORTH);

        JPanel principal = new JPanel(new BorderLayout(18, 0));
        principal.setOpaque(false);
        principal.add(criarLista(), BorderLayout.CENTER);
        principal.add(criarPainelDetalhes(), BorderLayout.EAST);
        conteudo.add(principal, BorderLayout.CENTER);
        return conteudo;
    }

    private JPanel criarCartoesResumo() {
        JPanel cartoes = new JPanel(new GridBagLayout());
        cartoes.setOpaque(false);
        cartoes.setPreferredSize(new Dimension(0, 100));
        adicionarCartao(cartoes, "JOGOS NO CATÁLOGO", totalLabel, 0);
        adicionarCartao(cartoes, "GÊNEROS DIFERENTES", generosLabel, 1);
        adicionarCartao(cartoes, "MÉDIA DAS NOTAS", mediaLabel, 2);
        return cartoes;
    }

    private void adicionarCartao(JPanel destino, String titulo, JLabel valor, int coluna) {
        JPanel cartao = painel(PAINEL);
        cartao.setLayout(new BoxLayout(cartao, BoxLayout.Y_AXIS));
        cartao.setBorder(BorderFactory.createEmptyBorder(14, 18, 14, 18));
        JLabel rotulo = texto(titulo, 11, TEXTO_SECUNDARIO, Font.BOLD);
        valor.setFont(new Font("Segoe UI", Font.BOLD, 25));
        valor.setForeground(TEXTO);
        cartao.add(rotulo);
        cartao.add(Box.createVerticalStrut(7));
        cartao.add(valor);

        GridBagConstraints c = new GridBagConstraints();
        c.gridx = coluna;
        c.gridy = 0;
        c.weightx = 1;
        c.fill = GridBagConstraints.BOTH;
        c.insets = new Insets(0, coluna == 0 ? 0 : 8, 0, coluna == 2 ? 0 : 8);
        destino.add(cartao, c);
    }

    private JPanel criarLista() {
        JPanel area = painel(PAINEL);
        area.setLayout(new BorderLayout(0, 14));
        area.setBorder(BorderFactory.createEmptyBorder(18, 18, 16, 18));

        JPanel topo = new JPanel(new BorderLayout(12, 10));
        topo.setOpaque(false);
        JPanel tituloArea = new JPanel(new BorderLayout());
        tituloArea.setOpaque(false);
        JLabel titulo = texto("Biblioteca", 19, TEXTO, Font.BOLD);
        quantidadeLabel.setForeground(TEXTO_SECUNDARIO);
        quantidadeLabel.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        tituloArea.add(titulo, BorderLayout.WEST);
        tituloArea.add(quantidadeLabel, BorderLayout.EAST);

        campoBusca.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        campoBusca.setForeground(TEXTO);
        campoBusca.setCaretColor(TEXTO);
        campoBusca.setBackground(PAINEL_CLARO);
        campoBusca.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(LINHA),
                BorderFactory.createEmptyBorder(9, 12, 9, 12)));
        campoBusca.setToolTipText("Buscar por nome do jogo");
        campoBusca.getDocument().addDocumentListener(new DocumentListener() {
            public void insertUpdate(DocumentEvent e) { atualizarTabela(); }
            public void removeUpdate(DocumentEvent e) { atualizarTabela(); }
            public void changedUpdate(DocumentEvent e) { atualizarTabela(); }
        });

        filtroGenero.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        filtroPlataforma.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        estilizarCombo(filtroGenero);
        estilizarCombo(filtroPlataforma);
        filtroGenero.addActionListener(e -> atualizarTabela());
        filtroPlataforma.addActionListener(e -> atualizarTabela());

        JPanel filtros = new JPanel(new BorderLayout(10, 0));
        filtros.setOpaque(false);
        filtros.add(campoBusca, BorderLayout.CENTER);
        JPanel seletores = new JPanel();
        seletores.setOpaque(false);
        filtroGenero.setPreferredSize(new Dimension(150, 38));
        filtroPlataforma.setPreferredSize(new Dimension(165, 38));
        seletores.add(filtroGenero);
        seletores.add(filtroPlataforma);
        filtros.add(seletores, BorderLayout.EAST);

        JPanel tituloEBusca = new JPanel(new BorderLayout(0, 13));
        tituloEBusca.setOpaque(false);
        tituloEBusca.add(tituloArea, BorderLayout.NORTH);
        tituloEBusca.add(filtros, BorderLayout.CENTER);
        topo.add(tituloEBusca, BorderLayout.CENTER);

        prepararTabela();
        JScrollPane rolagem = new JScrollPane(tabela);
        rolagem.setBorder(BorderFactory.createLineBorder(LINHA));
        rolagem.getViewport().setBackground(PAINEL);
        area.add(topo, BorderLayout.NORTH);
        area.add(rolagem, BorderLayout.CENTER);
        return area;
    }

    private void prepararTabela() {
        tabela.setFillsViewportHeight(true);
        tabela.setRowHeight(43);
        tabela.setShowVerticalLines(false);
        tabela.setShowHorizontalLines(true);
        tabela.setGridColor(LINHA);
        tabela.setBackground(PAINEL);
        tabela.setForeground(TEXTO);
        tabela.setSelectionBackground(new Color(61, 58, 105));
        tabela.setSelectionForeground(Color.WHITE);
        tabela.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        tabela.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        tabela.setAutoCreateRowSorter(true);
        tabela.getTableHeader().setReorderingAllowed(false);
        tabela.getTableHeader().setBackground(PAINEL_CLARO);
        tabela.getTableHeader().setForeground(TEXTO_SECUNDARIO);
        tabela.getTableHeader().setFont(new Font("Segoe UI", Font.BOLD, 11));
        tabela.getTableHeader().setPreferredSize(new Dimension(0, 38));
        tabela.setDefaultRenderer(Object.class, new RendererTabela());
        tabela.setDefaultRenderer(Integer.class, new RendererTabela());
        tabela.setDefaultRenderer(Double.class, new RendererTabela());
        tabela.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) {
                atualizarDetalhesSelecionados();
            }
        });
        tabela.getColumnModel().getColumn(0).setPreferredWidth(240);
        tabela.getColumnModel().getColumn(1).setPreferredWidth(70);
        tabela.getColumnModel().getColumn(2).setPreferredWidth(75);
        tabela.getColumnModel().getColumn(3).setPreferredWidth(125);
    }

    private JPanel criarPainelDetalhes() {
        JPanel detalhes = painel(PAINEL);
        detalhes.setPreferredSize(new Dimension(285, 0));
        detalhes.setLayout(new BoxLayout(detalhes, BoxLayout.Y_AXIS));
        detalhes.setBorder(BorderFactory.createEmptyBorder(20, 18, 18, 18));

        JLabel rotulo = texto("DETALHES DO JOGO", 11, new Color(172, 162, 255), Font.BOLD);
        detalheTitulo.setForeground(TEXTO);
        detalheTitulo.setFont(new Font("Segoe UI", Font.BOLD, 20));
        detalheTitulo.setAlignmentX(Component.LEFT_ALIGNMENT);
        detalheTitulo.setMaximumSize(new Dimension(Integer.MAX_VALUE, 58));

        detalhes.add(rotulo);
        detalhes.add(Box.createVerticalStrut(14));
        detalhes.add(detalheTitulo);
        detalhes.add(Box.createVerticalStrut(20));
        adicionarCampoDetalhe(detalhes, "GÊNERO", detalheGenero);
        adicionarCampoDetalhe(detalhes, "LANÇAMENTO", detalheAno);
        adicionarCampoDetalhe(detalhes, "AVALIAÇÃO", detalheNota);
        adicionarCampoDetalhe(detalhes, "METACRITIC", detalheMetacritic);
        adicionarCampoDetalhe(detalhes, "PLATAFORMAS", detalhePlataformas);
        adicionarCampoDetalhe(detalhes, "TIPO", detalheTipo);
        adicionarCampoDetalhe(detalhes, "CLASSIFICAÇÃO", detalheClassificacao);
        detalhes.add(Box.createVerticalGlue());

        JButton remover = criarBotao("Remover jogo selecionado", false);
        remover.setForeground(new Color(255, 145, 155));
        remover.setAlignmentX(Component.LEFT_ALIGNMENT);
        remover.setMaximumSize(new Dimension(Integer.MAX_VALUE, 42));
        remover.addActionListener(e -> removerJogoSelecionado());
        detalhes.add(remover);
        return detalhes;
    }

    private void adicionarCampoDetalhe(JPanel destino, String nome, JLabel valor) {
        JPanel grupo = new JPanel();
        grupo.setOpaque(false);
        grupo.setLayout(new BoxLayout(grupo, BoxLayout.Y_AXIS));
        grupo.setAlignmentX(Component.LEFT_ALIGNMENT);
        grupo.setMaximumSize(new Dimension(Integer.MAX_VALUE, 54));
        grupo.add(texto(nome, 10, TEXTO_SECUNDARIO, Font.BOLD));
        valor.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        valor.setForeground(TEXTO);
        grupo.add(Box.createVerticalStrut(4));
        grupo.add(valor);
        destino.add(grupo);
        destino.add(Box.createVerticalStrut(12));
    }

    private JPanel criarRodape() {
        JPanel rodape = new JPanel(new BorderLayout());
        rodape.setOpaque(false);
        mensagemLabel.setFont(new Font("Segoe UI", Font.PLAIN, 11));
        mensagemLabel.setForeground(TEXTO_SECUNDARIO);
        rodape.add(mensagemLabel, BorderLayout.WEST);
        JLabel fonte = texto("CATÁLOGO LOCAL", 10, TEXTO_SECUNDARIO, Font.BOLD);
        rodape.add(fonte, BorderLayout.EAST);
        return rodape;
    }

    private void atualizarTabela() {
        if (modeloTabela == null) {
            return;
        }
        jogosVisiveis.clear();
        String busca = campoBusca.getText().trim().toLowerCase();
        String genero = (String) filtroGenero.getSelectedItem();
        String plataforma = (String) filtroPlataforma.getSelectedItem();

        for (Jogo jogo : repositorio.listarTodos()) {
            String nome = jogo.getNome() == null ? "" : jogo.getNome().toLowerCase();
            String nomeGenero = nomeGenero(jogo).toLowerCase();
            if (!nome.contains(busca)) continue;
            if (genero != null && !"Todos os gêneros".equals(genero)
                    && !genero.equalsIgnoreCase(nomeGenero(jogo))) continue;
            if (plataforma != null && !"Todas as plataformas".equals(plataforma)
                    && !jogo.possuiPlataforma(plataforma)) continue;
            jogosVisiveis.add(jogo);
        }

        modeloTabela.fireTableDataChanged();
        quantidadeLabel.setText(jogosVisiveis.size() +
                (jogosVisiveis.size() == 1 ? " jogo" : " jogos"));
        atualizarDetalhesSelecionados();
    }

    private void atualizarResumo() {
        List<Jogo> todos = repositorio.listarTodos();
        Set<String> generos = new LinkedHashSet<>();
        double soma = 0;
        int avaliados = 0;

        for (Jogo jogo : todos) {
            String genero = nomeGenero(jogo);
            if (!genero.isEmpty() && !"—".equals(genero)) generos.add(genero);
            if (jogo.getAvaliacao() != null && jogo.getAvaliacao().getNota() != null) {
                soma += jogo.getAvaliacao().getNota();
                avaliados++;
            }
        }

        totalLabel.setText(String.valueOf(todos.size()));
        generosLabel.setText(String.valueOf(generos.size()));
        mediaLabel.setText(avaliados == 0 ? "—" : formatoNota.format(soma / avaliados));
    }

    private void atualizarFiltrosDeGenero() {
        Set<String> generos = new LinkedHashSet<>();
        for (Jogo jogo : repositorio.listarTodos()) {
            String genero = nomeGenero(jogo);
            if (!genero.isEmpty() && !"—".equals(genero)) generos.add(genero);
        }
        filtroGenero.removeAllItems();
        filtroGenero.addItem("Todos os gêneros");
        for (String genero : generos) filtroGenero.addItem(genero);
    }

    private void atualizarDetalhesSelecionados() {
        int linha = tabela.getSelectedRow();
        if (linha < 0) {
            limparDetalhes();
            return;
        }
        int indiceModelo = tabela.convertRowIndexToModel(linha);
        if (indiceModelo < 0 || indiceModelo >= jogosVisiveis.size()) {
            limparDetalhes();
            return;
        }

        Jogo jogo = jogosVisiveis.get(indiceModelo);
        detalheTitulo.setText(jogo.getNome() == null ? "Sem nome" : jogo.getNome());
        detalheGenero.setText(nomeGenero(jogo));
        detalheAno.setText(textoSeguro(jogo.getAnoLancamento()));
        detalheNota.setText(jogo.getAvaliacao() == null
                ? "—" : textoSeguro(jogo.getAvaliacao().getNota()));
        detalheMetacritic.setText(textoSeguro(jogo.getNotaMetacritic()));
        detalhePlataformas.setText(nomePlataformas(jogo));
        detalheTipo.setText(jogo.getTipoJogo() == null
                ? "—" : textoSeguro(jogo.getTipoJogo().getTipo()));
        detalheClassificacao.setText(jogo.getClassificacaoIndicativa() == null
                ? "—" : textoSeguro(jogo.getClassificacaoIndicativa().getClassificacao()));
    }

    private void limparDetalhes() {
        detalheTitulo.setText("Selecione um jogo");
        detalheGenero.setText("—");
        detalheAno.setText("—");
        detalheNota.setText("—");
        detalheMetacritic.setText("—");
        detalhePlataformas.setText("—");
        detalheTipo.setText("—");
        detalheClassificacao.setText("—");
    }

    private void abrirCadastro() {
        JTextField nome = novoCampo();
        JTextField genero = novoCampo();
        JTextField nota = novoCampo();
        JTextField quantidadeAvaliacoes = novoCampo();
        JTextField ano = novoCampo();
        JTextField metacritic = novoCampo();
        JTextField tempo = novoCampo();
        JComboBox<String> tipo = new JComboBox<>(new String[] {
                "Singleplayer", "Multiplayer", "Both", "Online", "Offline" });
        JComboBox<String> classificacao = new JComboBox<>(new String[] {
                "Livre", "+10", "+12", "+14", "+16", "+18" });
        JCheckBox pc = new JCheckBox("PC");
        JCheckBox console = new JCheckBox("Console");
        JCheckBox mobile = new JCheckBox("Mobile");
        estilizarCombo(tipo);
        estilizarCombo(classificacao);
        estilizarCheckBox(pc);
        estilizarCheckBox(console);
        estilizarCheckBox(mobile);

        JPanel formulario = new JPanel(new GridBagLayout());
        formulario.setBackground(PAINEL);
        formulario.setBorder(BorderFactory.createEmptyBorder(8, 4, 8, 4));
        int linha = 0;
        linha = adicionarCampoFormulario(formulario, linha, "Nome do jogo *", nome);
        linha = adicionarCampoFormulario(formulario, linha, "Gênero principal *", genero);
        linha = adicionarCampoFormulario(formulario, linha, "Nota dos usuários", nota);
        linha = adicionarCampoFormulario(formulario, linha, "Quantidade de avaliações", quantidadeAvaliacoes);
        linha = adicionarCampoFormulario(formulario, linha, "Ano de lançamento", ano);
        linha = adicionarCampoFormulario(formulario, linha, "Nota Metacritic", metacritic);
        linha = adicionarCampoFormulario(formulario, linha, "Tempo de jogo (horas)", tempo);
        linha = adicionarCampoFormulario(formulario, linha, "Tipo", tipo);
        linha = adicionarCampoFormulario(formulario, linha, "Classificação indicativa", classificacao);
        JPanel plataformas = new JPanel();
        plataformas.setOpaque(false);
        plataformas.add(pc);
        plataformas.add(console);
        plataformas.add(mobile);
        adicionarCampoFormulario(formulario, linha, "Plataformas", plataformas);

        JScrollPane rolagem = new JScrollPane(formulario);
        rolagem.setPreferredSize(new Dimension(430, 480));
        rolagem.setBorder(BorderFactory.createEmptyBorder());
        int escolha = JOptionPane.showConfirmDialog(this, rolagem,
                "Adicionar jogo ao catálogo", JOptionPane.OK_CANCEL_OPTION,
                JOptionPane.PLAIN_MESSAGE);
        if (escolha != JOptionPane.OK_OPTION) return;

        if (nome.getText().trim().isEmpty() || genero.getText().trim().isEmpty()) {
            mostrarErro("Preencha o nome e o gênero do jogo.");
            return;
        }
        if (!pc.isSelected() && !console.isSelected() && !mobile.isSelected()) {
            mostrarErro("Selecione ao menos uma plataforma.");
            return;
        }

        try {
            List<Plataforma> plataformasSelecionadas = new ArrayList<>();
            if (pc.isSelected()) plataformasSelecionadas.add(new Plataforma("PC"));
            if (console.isSelected()) plataformasSelecionadas.add(new Plataforma("Console"));
            if (mobile.isSelected()) plataformasSelecionadas.add(new Plataforma("Mobile"));

            String titulo = nome.getText().trim();
            String nomeGenero = genero.getText().trim();
            Integer anoNumero = inteiroOpcional(ano.getText(), "Ano de lançamento");
            Double metacriticNumero = decimalOpcional(metacritic.getText(), "Nota Metacritic");
            Integer tempoNumero = inteiroOpcional(tempo.getText(), "Tempo de jogo");
            Avaliacao avaliacao = new Avaliacao(
                    decimalOpcional(nota.getText(), "Nota dos usuários"),
                    inteiroOpcional(quantidadeAvaliacoes.getText(), "Quantidade de avaliações"));
            EstatisticasJogo estatisticas = new EstatisticasJogo(anoNumero,
                    metacriticNumero, tempoNumero, 1, plataformasSelecionadas.size());
            TipoJogo tipoJogo = new TipoJogo((String) tipo.getSelectedItem());
            ClassificacaoIndicativa faixa = new ClassificacaoIndicativa(
                    (String) classificacao.getSelectedItem());

            Jogo novoJogo;
            if (console.isSelected()) {
                novoJogo = new JogoConsole(titulo, new Genero(nomeGenero), avaliacao,
                        estatisticas, tipoJogo, plataformasSelecionadas, faixa);
            } else {
                novoJogo = new JogoDigital(titulo, new Genero(nomeGenero), avaliacao,
                        estatisticas, tipoJogo, plataformasSelecionadas, faixa);
            }
            repositorio.adicionar(novoJogo);
            atualizarFiltrosDeGenero();
            atualizarTabela();
            atualizarResumo();
            mensagemLabel.setText("Jogo adicionado: " + titulo);
        } catch (IllegalArgumentException e) {
            mostrarErro("Confira os campos numéricos: " + e.getMessage());
        } catch (JogoInvalidoException e) {
            mostrarErro(e.getMessage());
        }
    }

    private int adicionarCampoFormulario(JPanel formulario, int linha,
            String rotulo, Component campo) {
        GridBagConstraints c = new GridBagConstraints();
        c.gridx = 0;
        c.gridy = linha;
        c.weightx = 1;
        c.fill = GridBagConstraints.HORIZONTAL;
        c.anchor = GridBagConstraints.WEST;
        c.insets = new Insets(6, 8, 3, 8);
        JLabel label = texto(rotulo, 12, TEXTO_SECUNDARIO, Font.BOLD);
        formulario.add(label, c);

        c.gridy = linha + 1;
        c.insets = new Insets(0, 8, 8, 8);
        campo.setPreferredSize(new Dimension(380, 34));
        if (campo instanceof JTextField) {
            JTextField input = (JTextField) campo;
            input.setBackground(PAINEL_CLARO);
            input.setForeground(TEXTO);
            input.setCaretColor(TEXTO);
            input.setBorder(BorderFactory.createCompoundBorder(
                    BorderFactory.createLineBorder(LINHA),
                    BorderFactory.createEmptyBorder(6, 9, 6, 9)));
        }
        formulario.add(campo, c);
        return linha + 2;
    }

    private void removerJogoSelecionado() {
        int linha = tabela.getSelectedRow();
        if (linha < 0) {
            mostrarErro("Selecione um jogo na tabela para removê-lo.");
            return;
        }
        int indiceModelo = tabela.convertRowIndexToModel(linha);
        Jogo jogo = jogosVisiveis.get(indiceModelo);
        int confirmacao = JOptionPane.showConfirmDialog(this,
                "Remover “" + jogo.getNome() + "” do catálogo?",
                "Confirmar remoção", JOptionPane.YES_NO_OPTION,
                JOptionPane.WARNING_MESSAGE);
        if (confirmacao == JOptionPane.YES_OPTION) {
            repositorio.remover(jogo);
            atualizarFiltrosDeGenero();
            atualizarTabela();
            atualizarResumo();
            mensagemLabel.setText("Jogo removido do catálogo.");
        }
    }

    private void salvarCatalogo() {
        try {
            File pasta = arquivoExportacao.getParentFile();
            if (pasta != null && !pasta.exists() && !pasta.mkdirs()) {
                throw new IOException("Não foi possível criar a pasta de exportação.");
            }
            new ArquivoRepositorio().salvarJogos(repositorio.listarTodos(),
                    arquivoExportacao.getPath());
            mensagemLabel.setText("Catálogo salvo em " + arquivoExportacao.getPath());
            JOptionPane.showMessageDialog(this,
                    "Catálogo salvo com " + repositorio.quantidade() + " jogos.",
                    "Salvo", JOptionPane.INFORMATION_MESSAGE);
        } catch (IOException e) {
            mostrarErro("Não foi possível salvar o catálogo: " + e.getMessage());
        }
    }

    private void mostrarErro(String mensagem) {
        JOptionPane.showMessageDialog(this, mensagem,
                "Verifique os dados", JOptionPane.ERROR_MESSAGE);
    }

    private JTextField novoCampo() {
        return new JTextField();
    }

    private Integer inteiroOpcional(String valor, String nomeCampo) {
        if (valor.trim().isEmpty()) return null;
        try {
            return Integer.valueOf(valor.trim());
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException(nomeCampo + " deve ser um número inteiro.");
        }
    }

    private Double decimalOpcional(String valor, String nomeCampo) {
        if (valor.trim().isEmpty()) return null;
        try {
            return Double.valueOf(valor.trim().replace(',', '.'));
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException(nomeCampo + " deve ser um número válido.");
        }
    }

    private String nomeGenero(Jogo jogo) {
        return jogo.getGeneroPrincipal() == null
                ? "—" : textoSeguro(jogo.getGeneroPrincipal().getNome());
    }

    private String nomePlataformas(Jogo jogo) {
        List<Plataforma> plataformas = jogo.getPlataformas();
        if (plataformas.isEmpty()) return "—";
        List<String> nomes = new ArrayList<>();
        for (Plataforma plataforma : plataformas) {
            if (plataforma != null && plataforma.getNome() != null) {
                nomes.add(plataforma.getNome());
            }
        }
        return nomes.isEmpty() ? "—" : String.join(", ", nomes);
    }

    private String textoSeguro(Object valor) {
        return valor == null ? "—" : String.valueOf(valor);
    }

    private JPanel painel(Color cor) {
        JPanel panel = new JPanel();
        panel.setBackground(cor);
        panel.setBorder(BorderFactory.createLineBorder(LINHA));
        return panel;
    }

    private JLabel texto(String conteudo, int tamanho, Color cor, int estilo) {
        JLabel label = new JLabel(conteudo);
        label.setFont(new Font("Segoe UI", estilo, tamanho));
        label.setForeground(cor);
        return label;
    }

    private JButton criarBotao(String conteudo, boolean primario) {
        JButton botao = new JButton(conteudo);
        botao.setFont(new Font("Segoe UI", Font.BOLD, 12));
        botao.setForeground(primario ? Color.WHITE : TEXTO);
        botao.setBackground(primario ? DESTAQUE : PAINEL_CLARO);
        botao.setFocusPainted(false);
        botao.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(primario ? DESTAQUE : LINHA),
                BorderFactory.createEmptyBorder(10, 15, 10, 15)));
        botao.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        return botao;
    }

    private void estilizarCombo(JComboBox<String> combo) {
        combo.setBackground(PAINEL_CLARO);
        combo.setForeground(TEXTO);
        combo.setFocusable(false);
    }

    private void estilizarCheckBox(JCheckBox checkBox) {
        checkBox.setOpaque(false);
        checkBox.setForeground(TEXTO);
        checkBox.setFont(new Font("Segoe UI", Font.PLAIN, 12));
    }

    private class ModeloTabela extends AbstractTableModel {
        private final String[] colunas = { "JOGO", "ANO", "NOTA", "GÊNERO", "PLATAFORMAS" };

        public int getRowCount() { return jogosVisiveis.size(); }
        public int getColumnCount() { return colunas.length; }
        public String getColumnName(int coluna) { return colunas[coluna]; }

        public Class<?> getColumnClass(int coluna) {
            if (coluna == 1) return Integer.class;
            if (coluna == 2) return Double.class;
            return String.class;
        }

        public Object getValueAt(int linha, int coluna) {
            Jogo jogo = jogosVisiveis.get(linha);
            switch (coluna) {
                case 0: return jogo.getNome() == null ? "Sem nome" : jogo.getNome();
                case 1: return jogo.getAnoLancamento();
                case 2: return jogo.getAvaliacao() == null
                            ? null : jogo.getAvaliacao().getNota();
                case 3: return nomeGenero(jogo);
                case 4: return nomePlataformas(jogo);
                default: return "";
            }
        }
    }

    private class RendererTabela extends DefaultTableCellRenderer {
        public Component getTableCellRendererComponent(JTable table, Object value,
                boolean selected, boolean focused, int row, int column) {
            Component componente = super.getTableCellRendererComponent(table,
                    value == null ? "—" : value, selected, focused, row, column);
            componente.setBackground(selected ? new Color(61, 58, 105) : PAINEL);
            componente.setForeground(selected ? Color.WHITE : TEXTO);
            setBorder(BorderFactory.createEmptyBorder(0, 10, 0, 8));
            if (column == 2 && value instanceof Number) {
                setText(formatoNota.format(((Number) value).doubleValue()));
            }
            return componente;
        }
    }
}
