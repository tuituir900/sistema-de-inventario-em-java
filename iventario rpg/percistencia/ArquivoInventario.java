
package percistencia;

import java.io.*;
import java.nio.file.*;

import itens.*;
import itens.durabilidade.*;

public class ArquivoInventario {

    private static final String CAMINHO = "inventario.txt";

    public static void salvar(estruturaArray inv) throws IOException {

        try (BufferedWriter writer = Files.newBufferedWriter(
                Paths.get(CAMINHO))) {

            // Salvar armas
            for (int i = 0; i < inv.contadorArmas; i++) {

                armas a = inv.espacoArmas[i];

                writer.write(
                    "ARMA;" +
                    a.getNome() + ";" +
                    a.getRaridade() + ";" +
                    a.getDurabilidade() + ";" +
                    a.dano + ";" +
                    a.getPassiva()
                );

                writer.newLine();
            }

            // Salvar armaduras
            for (int i = 0; i < inv.contadorArmaduras; i++) {

                armadura a = inv.espacoArmaduras[i];

                writer.write(
                    "ARMADURA;" +
                    a.getNome() + ";" +
                    a.getRaridade() + ";" +
                    a.getDurabilidade() + ";" +
                    a.resistencia + ";" +
                    a.getPassiva()
                );

                writer.newLine();
            }

            // Salvar consumíveis
            for (int i = 0; i < inv.contadorConsumivel; i++) {

                consumivel c = inv.espacoConsumivel[i];

                writer.write(
                    "CONSUMIVEL;" +
                    c.getNome() + ";" +
                    c.getRaridade() + ";" +
                    c.efeito
                );

                writer.newLine();
            }

            // Salvar materiais
            for (int i = 0; i < inv.contadorMateriais; i++) {

                materiais m = inv.espacoMateriais[i];

                writer.write(
                    "MATERIAL;" +
                    m.getNome() + ";" +
                    m.getRaridade() + ";" +
                    m.quantidade
                );

                writer.newLine();
            }
        }
    }

    public static estruturaArray carregar() throws IOException {

        estruturaArray inv = new estruturaArray();

        Path arquivo = Paths.get(CAMINHO);

        if (!Files.exists(arquivo)) {
            return inv;
        }

        try (BufferedReader reader = Files.newBufferedReader(arquivo)) {

            String linha;

            while ((linha = reader.readLine()) != null) {

                String[] dados = linha.split(";", -1);

                switch (dados[0]) {

                    case "ARMA":

                        armas arma = new armas(
                            dados[1],
                            dados[2],
                            Float.parseFloat(dados[3]),
                            Float.parseFloat(dados[4]),
                            dados[5]
                        );

                        inv.adicionarArmas(arma);
                        break;

                    case "ARMADURA":

                        armadura armadura = new armadura(
                            dados[1],
                            dados[2],
                            Float.parseFloat(dados[3]),
                            dados[5],
                            Float.parseFloat(dados[4])
                        );

                        inv.adicionarArmadura(armadura);
                        break;

                    case "CONSUMIVEL":

                        consumivel consumivel = new consumivel(
                            dados[1],
                            dados[2],
                            dados[3]
                        );

                        inv.adicionarConsumivel(consumivel);
                        break;

                    case "MATERIAL":

                        materiais material = new materiais(
                            dados[1],
                            dados[2],
                            Integer.parseInt(dados[3])
                        );

                        inv.adicionarMateriais(material);
                        break;
                }
            }
        }

        return inv;
    }
}
