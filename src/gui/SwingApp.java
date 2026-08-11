package gui;

import factorymethod.Veiculo;
import factorymethod.VeiculoFactory;
import abstractfactory.MontadoraFactory;
import abstractfactory.FiatFactory;
import abstractfactory.VolksFactory;
import abstractfactory.Sedan;
import abstractfactory.Hatch;
import abstractfactory.SUV;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.border.TitledBorder;
import java.awt.*;
import java.io.ByteArrayOutputStream;
import java.io.PrintStream;

/**
 * Interface Gráfica Java Swing para demonstração dos Padrões Factory Method e Abstract Factory.
 */
public class SwingApp extends JFrame {

    private JTextArea logTextArea;

    public SwingApp() {
        setTitle("Fábrica de Veículos - Design Patterns (Factory Method & Abstract Factory)");
        setSize(850, 650);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));

        // Aplicar Look & Feel do Sistema ou Nimbus se disponível
        try {
            for (UIManager.LookAndFeelInfo info : UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (Exception ignored) {}

        // Painel Superior - Título
        JPanel headerPanel = new JPanel();
        headerPanel.setBackground(new Color(30, 41, 59));
        headerPanel.setBorder(new EmptyBorder(15, 15, 15, 15));
        JLabel titleLabel = new JLabel("🚗 Fábrica de Veículos — Padrões GoF em Java Swing", JLabel.CENTER);
        titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 20));
        titleLabel.setForeground(Color.WHITE);
        headerPanel.add(titleLabel);
        add(headerPanel, BorderLayout.NORTH);

        // Abas dos Padrões de Projeto
        JTabbedPane tabbedPane = new JTabbedPane();
        tabbedPane.setFont(new Font("Segoe UI", Font.BOLD, 14));

        tabbedPane.addTab("Parte 1: Factory Method", createFactoryMethodPanel());
        tabbedPane.addTab("Parte 2 & 3: Abstract Factory", createAbstractFactoryPanel());

        add(tabbedPane, BorderLayout.CENTER);

        // Painel Inferior - Log de Execução
        JPanel logPanel = new JPanel(new BorderLayout());
        logPanel.setBorder(BorderFactory.createTitledBorder(
                BorderFactory.createEtchedBorder(), "📋 Log de Execução do Sistema", TitledBorder.LEFT, TitledBorder.TOP,
                new Font("Segoe UI", Font.BOLD, 12), new Color(71, 85, 105)
        ));

        logTextArea = new JTextArea(7, 70);
        logTextArea.setFont(new Font("Consolas", Font.PLAIN, 13));
        logTextArea.setEditable(false);
        logTextArea.setBackground(new Color(248, 250, 252));
        JScrollPane scrollPane = new JScrollPane(logTextArea);
        logPanel.add(scrollPane, BorderLayout.CENTER);

        add(logPanel, BorderLayout.SOUTH);

        log("Sistema inicializado com sucesso. Selecione uma aba para testar os padrões de projeto!");
    }

    /**
     * Cria o painel de teste para a Parte 1: Factory Method.
     */
    private JPanel createFactoryMethodPanel() {
        JPanel panel = new JPanel(new BorderLayout(15, 15));
        panel.setBorder(new EmptyBorder(20, 20, 20, 20));

        JPanel controlPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 15, 10));
        controlPanel.setBorder(BorderFactory.createTitledBorder("Seleção do Tipo de Veículo"));

        JLabel typeLabel = new JLabel("Tipo de Veículo:");
        typeLabel.setFont(new Font("Segoe UI", Font.BOLD, 13));

        JComboBox<String> comboTipo = new JComboBox<>(new String[]{"CARRO", "MOTO"});
        comboTipo.setFont(new Font("Segoe UI", Font.PLAIN, 13));

        JButton btnCriar = new JButton("Criar Veículo via Factory");
        btnCriar.setFont(new Font("Segoe UI", Font.BOLD, 13));
        btnCriar.setBackground(new Color(37, 99, 235));
        btnCriar.setForeground(Color.WHITE);

        controlPanel.add(typeLabel);
        controlPanel.add(comboTipo);
        controlPanel.add(btnCriar);

        // Card de Resultado
        JPanel resultCard = new JPanel(new GridLayout(3, 1, 5, 5));
        resultCard.setBorder(BorderFactory.createTitledBorder("Resultado da Instanciação (Factory Method)"));
        
        JLabel lblClasse = new JLabel("Classe Instanciada: -");
        lblClasse.setFont(new Font("Segoe UI", Font.BOLD, 14));
        lblClasse.setForeground(new Color(15, 23, 42));

        JLabel lblToString = new JLabel("toString(): -");
        lblToString.setFont(new Font("Segoe UI", Font.PLAIN, 13));

        JLabel lblDetalhes = new JLabel("exibirDetalhes(): -");
        lblDetalhes.setFont(new Font("Segoe UI", Font.ITALIC, 13));
        lblDetalhes.setForeground(new Color(30, 64, 175));

        resultCard.add(lblClasse);
        resultCard.add(lblToString);
        resultCard.add(lblDetalhes);

        btnCriar.addActionListener(e -> {
            String tipo = (String) comboTipo.getSelectedItem();
            try {
                // Instanciação sem usar operator new diretamente para Carro ou Moto
                Veiculo veiculo = VeiculoFactory.criarVeiculo(tipo);

                lblClasse.setText("Classe Instanciada: " + veiculo.getClass().getName());
                lblToString.setText("toString(): " + veiculo.toString());

                // Captura saída de exibirDetalhes()
                ByteArrayOutputStream baos = new ByteArrayOutputStream();
                PrintStream ps = new PrintStream(baos);
                PrintStream oldOut = System.out;
                System.setOut(ps);
                veiculo.exibirDetalhes();
                System.setOut(oldOut);

                String detalhesOutput = baos.toString().trim();
                lblDetalhes.setText("exibirDetalhes(): " + detalhesOutput);

                log("[Factory Method] Sucesso ao criar veículo: " + veiculo.getClass().getSimpleName() + " (Tipo informado: " + tipo + ")");
                log("   ↳ Detalhes capturados: " + detalhesOutput);

            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, ex.getMessage(), "Erro", JOptionPane.ERROR_MESSAGE);
                log("[Factory Method] Erro ao criar veículo: " + ex.getMessage());
            }
        });

        panel.add(controlPanel, BorderLayout.NORTH);
        panel.add(resultCard, BorderLayout.CENTER);

        return panel;
    }

    /**
     * Cria o painel de teste para a Parte 2 e 3: Abstract Factory.
     */
    private JPanel createAbstractFactoryPanel() {
        JPanel panel = new JPanel(new BorderLayout(15, 15));
        panel.setBorder(new EmptyBorder(20, 20, 20, 20));

        JPanel controlPanel = new JPanel(new GridBagLayout());
        controlPanel.setBorder(BorderFactory.createTitledBorder("Configuração da Família & Produto"));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(8, 10, 8, 10);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        // Linha 1: Montadora Factory
        gbc.gridx = 0; gbc.gridy = 0;
        JLabel lblMontadora = new JLabel("Fábrica da Montadora:");
        lblMontadora.setFont(new Font("Segoe UI", Font.BOLD, 13));
        controlPanel.add(lblMontadora, gbc);

        gbc.gridx = 1;
        JComboBox<String> comboMontadora = new JComboBox<>(new String[]{"Fiat (FiatFactory)", "Volkswagen (VolksFactory)"});
        comboMontadora.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        controlPanel.add(comboMontadora, gbc);

        // Linha 2: Tipo do Carro
        gbc.gridx = 0; gbc.gridy = 1;
        JLabel lblTipoCarro = new JLabel("Categoria do Veículo:");
        lblTipoCarro.setFont(new Font("Segoe UI", Font.BOLD, 13));
        controlPanel.add(lblTipoCarro, gbc);

        gbc.gridx = 1;
        JComboBox<String> comboCategoria = new JComboBox<>(new String[]{"Sedan", "Hatch", "SUV (PARTE 3)"});
        comboCategoria.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        controlPanel.add(comboCategoria, gbc);

        // Linha 3: Botão de Fabricação
        gbc.gridx = 0; gbc.gridy = 2; gbc.gridwidth = 2;
        JButton btnFabricar = new JButton("Fabricar Veículo via Abstract Factory");
        btnFabricar.setFont(new Font("Segoe UI", Font.BOLD, 13));
        btnFabricar.setBackground(new Color(16, 185, 129));
        btnFabricar.setForeground(Color.WHITE);
        controlPanel.add(btnFabricar, gbc);

        // Card de Resultado
        JPanel resultCard = new JPanel(new GridLayout(4, 1, 5, 5));
        resultCard.setBorder(BorderFactory.createTitledBorder("Resultado da Fabricação (Abstract Factory)"));

        JLabel lblFabrica = new JLabel("Fábrica Utilizada: -");
        lblFabrica.setFont(new Font("Segoe UI", Font.BOLD, 13));

        JLabel lblModelo = new JLabel("Modelo Criado: -");
        lblModelo.setFont(new Font("Segoe UI", Font.BOLD, 14));
        lblModelo.setForeground(new Color(15, 23, 42));

        JLabel lblMetodoEspecifico = new JLabel("Método Específico do Produto: -");
        lblMetodoEspecifico.setFont(new Font("Segoe UI", Font.ITALIC, 13));
        lblMetodoEspecifico.setForeground(new Color(4, 120, 87));

        JLabel lblNotaParte3 = new JLabel("Nota Parte 3: SUV integrado à fábrica com sucesso!");
        lblNotaParte3.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        lblNotaParte3.setForeground(new Color(100, 116, 139));

        resultCard.add(lblFabrica);
        resultCard.add(lblModelo);
        resultCard.add(lblMetodoEspecifico);
        resultCard.add(lblNotaParte3);

        btnFabricar.addActionListener(e -> {
            int idxMontadora = comboMontadora.getSelectedIndex();
            int idxCategoria = comboCategoria.getSelectedIndex();

            MontadoraFactory factory = (idxMontadora == 0) ? new FiatFactory() : new VolksFactory();
            String nomeFabrica = factory.getClass().getSimpleName();
            lblFabrica.setText("Fábrica Utilizada: " + nomeFabrica);

            ByteArrayOutputStream baos = new ByteArrayOutputStream();
            PrintStream ps = new PrintStream(baos);
            PrintStream oldOut = System.out;
            System.setOut(ps);

            String modeloStr = "";
            String metodoChamado = "";

            if (idxCategoria == 0) { // Sedan
                Sedan sedan = factory.criarSedan();
                modeloStr = sedan.toString();
                sedan.exibirPortaMalas();
                metodoChamado = "exibirPortaMalas()";
            } else if (idxCategoria == 1) { // Hatch
                Hatch hatch = factory.criarHatch();
                modeloStr = hatch.toString();
                hatch.exibirConsumo();
                metodoChamado = "exibirConsumo()";
            } else { // SUV (Parte 3)
                SUV suv = factory.criarSUV();
                modeloStr = suv.toString();
                suv.exibirTracao();
                metodoChamado = "exibirTracao()";
            }

            System.setOut(oldOut);
            String outputMetodo = baos.toString().trim();

            lblModelo.setText("Modelo Criado: " + modeloStr);
            lblMetodoEspecifico.setText(metodoChamado + ": " + outputMetodo);

            log("[Abstract Factory] Fábrica: " + nomeFabrica + " | Veículo Criado: " + modeloStr);
            log("   ↳ Executado " + metodoChamado + ": " + outputMetodo);
        });

        panel.add(controlPanel, BorderLayout.NORTH);
        panel.add(resultCard, BorderLayout.CENTER);

        return panel;
    }

    private void log(String message) {
        logTextArea.append(message + "\n");
        logTextArea.setCaretPosition(logTextArea.getDocument().getLength());
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            SwingApp app = new SwingApp();
            app.setVisible(true);
        });
    }
}
