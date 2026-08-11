import factorymethod.Veiculo;
import factorymethod.VeiculoFactory;
import abstractfactory.MontadoraFactory;
import abstractfactory.FiatFactory;
import abstractfactory.VolksFactory;
import abstractfactory.Sedan;
import abstractfactory.Hatch;
import abstractfactory.SUV;
import gui.SwingApp;

import javax.swing.SwingUtilities;
import java.awt.GraphicsEnvironment;

/**
 * Classe de Teste no Cliente (Main).
 * Demonstra a utilização do Factory Method (Parte 1) e Abstract Factory (Parte 2 e Parte 3).
 * Também permite inicializar a Interface Gráfica Java Swing.
 */
public class Main {

    public static void main(String[] args) {
        System.out.println("===============================================================================");
        System.out.println("   DEMONSTRAÇÃO DOS PADRÕES DE PROJETO - FACTORY METHOD & ABSTRACT FACTORY");
        System.out.println("===============================================================================\n");

        // ---------------------------------------------------------------------------------
        // PARTE 1: TESTE FACTORY METHOD
        // ---------------------------------------------------------------------------------
        System.out.println("--- [PARTE 1] TESTE DO FACTORY METHOD ---");
        System.out.println("Instanciando veículos sem utilizar o operador 'new' diretamente nas classes concretas:");

        // Instanciando Carro através da fábrica
        Veiculo v1 = VeiculoFactory.criarVeiculo("CARRO");
        System.out.print("Veículo 1 (" + v1.getClass().getSimpleName() + "): ");
        v1.exibirDetalhes();

        // Instanciando Moto através da fábrica
        Veiculo v2 = VeiculoFactory.criarVeiculo("MOTO");
        System.out.print("Veículo 2 (" + v2.getClass().getSimpleName() + "): ");
        v2.exibirDetalhes();

        System.out.println();

        // ---------------------------------------------------------------------------------
        // PARTE 2: TESTE ABSTRACT FACTORY (PRODUTOS INICIAIS: SEDAN E HATCH)
        // ---------------------------------------------------------------------------------
        System.out.println("--- [PARTE 2] TESTE DO ABSTRACT FACTORY (FAMÍLIAS FIAT E VOLKSWAGEN) ---");

        // Fábrica Concreta Fiat
        MontadoraFactory fiatFactory = new FiatFactory();
        System.out.println("\n-> Fábrica Selecionada: " + fiatFactory.getClass().getSimpleName());
        Sedan sedanFiat = fiatFactory.criarSedan();
        Hatch hatchFiat = fiatFactory.criarHatch();
        
        System.out.print("   Sedan Fiat (" + sedanFiat.getClass().getSimpleName() + "): ");
        sedanFiat.exibirPortaMalas();
        System.out.print("   Hatch Fiat (" + hatchFiat.getClass().getSimpleName() + "): ");
        hatchFiat.exibirConsumo();

        // Fábrica Concreta Volkswagen
        MontadoraFactory volksFactory = new VolksFactory();
        System.out.println("\n-> Fábrica Selecionada: " + volksFactory.getClass().getSimpleName());
        Sedan sedanVolks = volksFactory.criarSedan();
        Hatch hatchVolks = volksFactory.criarHatch();

        System.out.print("   Sedan Volks (" + sedanVolks.getClass().getSimpleName() + "): ");
        sedanVolks.exibirPortaMalas();
        System.out.print("   Hatch Volks (" + hatchVolks.getClass().getSimpleName() + "): ");
        hatchVolks.exibirConsumo();

        System.out.println();

        // ---------------------------------------------------------------------------------
        // PARTE 3: O DESAFIO - NOVO PRODUTO SUV INTEGRADO ÀS FÁBRICAS
        // ---------------------------------------------------------------------------------
        System.out.println("--- [PARTE 3] TESTE DO NOVO PRODUTO SUV (EVOLUÇÃO DAS MONTADORAS) ---");
        System.out.println("Mercado alterado: adicionando o método criarSUV() na MontadoraFactory.");

        // SUV Fiat
        SUV suvFiat = fiatFactory.criarSUV();
        System.out.print("-> SUV Fiat (" + suvFiat.getClass().getSimpleName() + "): ");
        suvFiat.exibirTracao();

        // SUV Volkswagen
        SUV suvVolks = volksFactory.criarSUV();
        System.out.print("-> SUV Volks (" + suvVolks.getClass().getSimpleName() + "): ");
        suvVolks.exibirTracao();

        System.out.println("\n===============================================================================");
        System.out.println("   TESTE NO CONSOLE CONCLUÍDO COM SUCESSO!");
        System.out.println("===============================================================================\n");

        // Lançar Interface Gráfica Java Swing se ambiente gráfico estiver disponível
        if (!GraphicsEnvironment.isHeadless()) {
            System.out.println("Inicializando Interface Gráfica Java Swing...");
            SwingUtilities.invokeLater(() -> {
                SwingApp app = new SwingApp();
                app.setVisible(true);
            });
        } else {
            System.out.println("Ambiente sem suporte a GUI (headless mode). Execução em modo apenas console.");
        }
    }
}
