package app;

import javax.swing.*;
import java.awt.*;
import java.io.IOException;

import itens.estruturaArray;
import itens.consumivel;
import itens.materiais;
import itens.durabilidade.armas;
import itens.durabilidade.armadura;
import percistencia.ArquivoInventario;

public class InventarioGUI extends JFrame {

    // Inventário que será utilizado pela interface
    private estruturaArray inventario;

    // Componentes da interface
    private JComboBox<String> tipoItem;

    private JTextField campoNome;
    private JTextField campoRaridade;
    private JTextField campoDurabilidade;
    private JTextField campoValor;
    private JTextField campoExtra;
    private JTextField campoPosicao;

    private JTextArea areaInventario;

    public InventarioGUI() {

        // Carrega os dados do arquivo TXT
        try {
            inventario = ArquivoInventario.carregar();

        } catch (IOException e) {
            inventario = new estruturaArray();

            JOptionPane.showMessageDialog(
                this,
                "Não foi possível carregar o inventário."
            );
        }

        // Configurações da janela
        setTitle("Inventário RPG");
        setSize(750, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        criarInterface();
        atualizarInventario();

        // Salva os dados ao fechar a janela
        addWindowListener(new java.awt.event.WindowAdapter() {
            @Override
            public void windowClosing(java.awt.event.WindowEvent e) {
                salvarInventario();
            }
        });
    }

    private void criarInterface() {

        setLayout(new BorderLayout(10, 10));

        // Painel dos campos
        JPanel painelCampos = new JPanel(new GridLayout(7, 2, 8, 8));

        painelCampos.setBorder(
            BorderFactory.createTitledBorder("Dados do item")
        );

        tipoItem = new JComboBox<>(new String[]{
            "Arma",
            "Armadura",
            "Consumível",
            "Material"
        });

        campoNome = new JTextField();
        campoRaridade = new JTextField();
        campoDurabilidade = new JTextField();
        campoValor = new JTextField();
        campoExtra = new JTextField();
        campoPosicao = new JTextField();

        painelCampos.add(new JLabel("Tipo do item:"));
        painelCampos.add(tipoItem);

        painelCampos.add(new JLabel("Nome:"));
        painelCampos.add(campoNome);

        painelCampos.add(new JLabel("Raridade:"));
        painelCampos.add(campoRaridade);

        painelCampos.add(new JLabel("Durabilidade:"));
        painelCampos.add(campoDurabilidade);

        painelCampos.add(new JLabel("Dano / Resistência / Quantidade:"));
        painelCampos.add(campoValor);

        painelCampos.add(new JLabel("Passiva / Efeito:"));
        painelCampos.add(campoExtra);

        painelCampos.add(new JLabel("Posição do item:"));
        painelCampos.add(campoPosicao);

        // Painel dos botões
        JPanel painelBotoes = new JPanel(new GridLayout(1, 4, 8, 8));

        JButton botaoAdicionar = new JButton("Adicionar");
        JButton botaoSubstituir = new JButton("Substituir");
        JButton botaoRemover = new JButton("Remover");
        JButton botaoExibir = new JButton("Exibir inventário");

        painelBotoes.add(botaoAdicionar);
        painelBotoes.add(botaoSubstituir);
        painelBotoes.add(botaoRemover);
        painelBotoes.add(botaoExibir);

        // Área onde os itens serão exibidos
        areaInventario = new JTextArea();
        areaInventario.setEditable(false);

        JScrollPane rolagem = new JScrollPane(areaInventario);

        rolagem.setBorder(
            BorderFactory.createTitledBorder("Inventário")
        );

        // Adiciona os painéis à janela
        add(painelCampos, BorderLayout.NORTH);
        add(rolagem, BorderLayout.CENTER);
        add(painelBotoes, BorderLayout.SOUTH);

        // Ações dos botões
        botaoAdicionar.addActionListener(e -> adicionarItem());

        botaoSubstituir.addActionListener(e -> substituirItem());

        botaoRemover.addActionListener(e -> removerItem());

        botaoExibir.addActionListener(e -> atualizarInventario());
    }

    // ADICIONAR ITEM
    private void adicionarItem() {

        try {

            String tipo = (String) tipoItem.getSelectedItem();

            String nome = campoNome.getText();
            String raridade = campoRaridade.getText();

            if (nome.isBlank() || raridade.isBlank()) {
                JOptionPane.showMessageDialog(
                    this,
                    "Preencha o nome e a raridade."
                );
                return;
            }

            switch (tipo) {

                case "Arma":

                    if (inventario.contadorArmas >= inventario.espacoArmas.length) {
                        throw new IllegalArgumentException("Arsenal cheio!");
                    }

                    float durabilidadeArma =
                        Float.parseFloat(campoDurabilidade.getText());

                    float dano =
                        Float.parseFloat(campoValor.getText());

                    String passivaArma = campoExtra.getText();

                    armas arma = new armas(
                        nome,
                        raridade,
                        durabilidadeArma,
                        dano,
                        passivaArma
                    );

                    inventario.adicionarArmas(arma);
                    break;

                case "Armadura":

                    if (inventario.contadorArmaduras >= inventario.espacoArmaduras.length) {
                        throw new IllegalArgumentException("Espaço para armaduras cheio!");
                    }

                    float durabilidadeArmadura =
                        Float.parseFloat(campoDurabilidade.getText());

                    float resistencia =
                        Float.parseFloat(campoValor.getText());

                    String passivaArmadura = campoExtra.getText();

                    armadura armadura = new armadura(
                        nome,
                        raridade,
                        durabilidadeArmadura,
                        passivaArmadura,
                        resistencia
                    );

                    inventario.adicionarArmadura(armadura);
                    break;

                case "Consumível":

                    if (inventario.contadorConsumivel >= inventario.espacoConsumivel.length) {
                        throw new IllegalArgumentException("Bolsa de consumíveis cheia!");
                    }

                    String efeito = campoExtra.getText();

                    consumivel consumivel = new consumivel(
                        nome,
                        raridade,
                        efeito
                    );

                    inventario.adicionarConsumivel(consumivel);
                    break;

                case "Material":

                    if (inventario.contadorMateriais >= inventario.espacoMateriais.length) {
                        throw new IllegalArgumentException("Espaço para materiais cheio!");
                    }

                    int quantidade =
                        Integer.parseInt(campoValor.getText());

                    materiais material = new materiais(
                        nome,
                        raridade,
                        quantidade
                    );

                    inventario.adicionarMateriais(material);
                    break;
            }

            salvarInventario();
            atualizarInventario();
            limparCampos();

            JOptionPane.showMessageDialog(
                this,
                "Item adicionado com sucesso!"
            );

        } catch (NumberFormatException e) {

            JOptionPane.showMessageDialog(
                this,
                "Verifique os campos numéricos."
            );

        } catch (IllegalArgumentException e) {

            JOptionPane.showMessageDialog(
                this,
                e.getMessage()
            );
        }
    }

    // SUBSTITUIR ITEM
    private void substituirItem() {

        try {

            String tipo = (String) tipoItem.getSelectedItem();

            int posicao = Integer.parseInt(campoPosicao.getText()) - 1;

            String nome = campoNome.getText();
            String raridade = campoRaridade.getText();

            if (nome.isBlank() || raridade.isBlank()) {
                throw new IllegalArgumentException(
                    "Preencha o nome e a raridade."
                );
            }

            switch (tipo) {

                case "Arma":

                    float durabilidadeArma =
                        Float.parseFloat(campoDurabilidade.getText());

                    float dano =
                        Float.parseFloat(campoValor.getText());

                    armas arma = new armas(
                        nome,
                        raridade,
                        durabilidadeArma,
                        dano,
                        campoExtra.getText()
                    );

                    inventario.substituirArmas(posicao, arma);
                    break;

                case "Armadura":

                    float durabilidadeArmadura =
                        Float.parseFloat(campoDurabilidade.getText());

                    float resistencia =
                        Float.parseFloat(campoValor.getText());

                    armadura armadura = new armadura(
                        nome,
                        raridade,
                        durabilidadeArmadura,
                        campoExtra.getText(),
                        resistencia
                    );

                    inventario.substituirArmadura(posicao, armadura);
                    break;

                case "Consumível":

                    consumivel consumivel = new consumivel(
                        nome,
                        raridade,
                        campoExtra.getText()
                    );

                    inventario.substituirConsumivel(posicao, consumivel);
                    break;

                case "Material":

                    int quantidade =
                        Integer.parseInt(campoValor.getText());

                    materiais material = new materiais(
                        nome,
                        raridade,
                        quantidade
                    );

                    inventario.substituirMateriais(posicao, material);
                    break;
            }

            salvarInventario();
            atualizarInventario();
            limparCampos();

            JOptionPane.showMessageDialog(
                this,
                "Operação de substituição realizada. Confira o inventário."
            );

        } catch (NumberFormatException e) {

            JOptionPane.showMessageDialog(
                this,
                "Verifique a posição e os campos numéricos."
            );
        }
    }

    // REMOVER ITEM
    private void removerItem() {

        try {

            String tipo = (String) tipoItem.getSelectedItem();

            int posicao = Integer.parseInt(campoPosicao.getText()) - 1;

            switch (tipo) {

                case "Arma":
                    inventario.removerArma(posicao);
                    break;

                case "Armadura":
                    inventario.removerArmadura(posicao);
                    break;

                case "Consumível":
                    inventario.removerConsumivel(posicao);
                    break;

                case "Material":
                    inventario.removerMateriais(posicao);
                    break;
            }

            salvarInventario();
            atualizarInventario();

            JOptionPane.showMessageDialog(
                this,
                "Operação de remoção realizada. Confira o inventário."
            );

        } catch (NumberFormatException e) {

            JOptionPane.showMessageDialog(
                this,
                "Digite uma posição válida."
            );
        }
    }

    // EXIBIR INVENTÁRIO
    private void atualizarInventario() {

        StringBuilder texto = new StringBuilder();

        texto.append("========== ARMAS ==========\n");

        for (int i = 0; i < inventario.contadorArmas; i++) {

            armas a = inventario.espacoArmas[i];

            texto.append("\nPosição: ").append(i + 1);
            texto.append("\nNome: ").append(a.getNome());
            texto.append("\nRaridade: ").append(a.getRaridade());
            texto.append("\nDurabilidade: ").append(a.getDurabilidade());
            texto.append("\nDano: ").append(a.dano);
            texto.append("\nPassiva: ").append(a.getPassiva());
            texto.append("\n-------------------------\n");
        }

        texto.append("\n========== ARMADURAS ==========\n");

        for (int i = 0; i < inventario.contadorArmaduras; i++) {

            armadura a = inventario.espacoArmaduras[i];

            texto.append("\nPosição: ").append(i + 1);
            texto.append("\nNome: ").append(a.getNome());
            texto.append("\nRaridade: ").append(a.getRaridade());
            texto.append("\nDurabilidade: ").append(a.getDurabilidade());
            texto.append("\nResistência: ").append(a.resistencia);
            texto.append("\nPassiva: ").append(a.getPassiva());
            texto.append("\n-------------------------\n");
        }

        texto.append("\n========== CONSUMÍVEIS ==========\n");

        for (int i = 0; i < inventario.contadorConsumivel; i++) {

            consumivel c = inventario.espacoConsumivel[i];

            texto.append("\nPosição: ").append(i + 1);
            texto.append("\nNome: ").append(c.getNome());
            texto.append("\nRaridade: ").append(c.getRaridade());
            texto.append("\nEfeito: ").append(c.efeito);
            texto.append("\n-------------------------\n");
        }

        texto.append("\n========== MATERIAIS ==========\n");

        for (int i = 0; i < inventario.contadorMateriais; i++) {

            materiais m = inventario.espacoMateriais[i];

            texto.append("\nPosição: ").append(i + 1);
            texto.append("\nNome: ").append(m.getNome());
            texto.append("\nRaridade: ").append(m.getRaridade());
            texto.append("\nQuantidade: ").append(m.quantidade);
            texto.append("\n-------------------------\n");
        }

        areaInventario.setText(texto.toString());
    }

    // SALVAR NO ARQUIVO TXT
    private void salvarInventario() {

        try {

            ArquivoInventario.salvar(inventario);

        } catch (IOException e) {

            JOptionPane.showMessageDialog(
                this,
                "Erro ao salvar o inventário."
            );
        }
    }

    // LIMPAR OS CAMPOS
    private void limparCampos() {

        campoNome.setText("");
        campoRaridade.setText("");
        campoDurabilidade.setText("");
        campoValor.setText("");
        campoExtra.setText("");
        campoPosicao.setText("");
    }
}