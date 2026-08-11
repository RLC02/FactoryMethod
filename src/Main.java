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
 * ============================================================================
 * CLASSE CLIENTE / TESTE PRINCIPAL (Main)
 * ============================================================================
 * Esta classe atua como o Cliente do sistema, demonstrando a aplicação e os 
 * testes de execução de ambas as partes da atividade:
 * 
 * 1. [PARTE 1] Factory Method: Instanciação de Veículos (Carro e Moto) via fábrica
 *    sem utilizar o operador 'new' diretamente nas classes concretas.
 * 2. [PARTE 2] Abstract Factory: Fabricação de famílias completas de veículos (Sedan e Hatch)
 *    das montadoras Fiat e Volkswagen.
 * 3. [PARTE 3] O Desafio SUV: Demonstração do novo modelo SUV fabricado por ambas as montadoras.
 * 4. Inicialização opcional da Interface Gráfica Java Swing.
 */
public class Main {

    public static void main(String[] args) {
        System.out.println("===============================================================================");
        System.out.println("   DEMONSTRAÇÃO DOS PADRÕES DE PROJETO - FACTORY METHOD & ABSTRACT FACTORY");
        System.out.println("===============================================================================\n");

        // ---------------------------------------------------------------------------------
        // [PARTE 1] TESTE DO FACTORY METHOD
        // ---------------------------------------------------------------------------------
        System.out.println("--- [PARTE 1] TESTE DO FACTORY METHOD ---");
        System.out.println("Instanciando veículos sem utilizar o operador 'new' diretamente nas classes concretas:");

        // Instanciando Carro através da fábrica estática (VeiculoFactory)
        Veiculo v1 = VeiculoFactory.criarVeiculo("CARRO");
        System.out.print("Veículo 1 (" + v1.getClass().getSimpleName() + "): ");
        v1.exibirDetalhes();

        // Instanciando Moto através da fábrica estática (VeiculoFactory)
        Veiculo v2 = VeiculoFactory.criarVeiculo("MOTO");
        System.out.print("Veículo 2 (" + v2.getClass().getSimpleName() + "): ");
        v2.exibirDetalhes();

        System.out.println();

        // ---------------------------------------------------------------------------------
        // [PARTE 2] TESTE DO ABSTRACT FACTORY (PRODUTOS INICIAIS: SEDAN E HATCH)
        // ---------------------------------------------------------------------------------
        System.out.println("--- [PARTE 2] TESTE DO ABSTRACT FACTORY (FAMÍLIAS FIAT E VOLKSWAGEN) ---");

        // 1. Criando a Fábrica Concreta da Fiat
        MontadoraFactory fiatFactory = new FiatFactory();
        System.out.println("\n-> Fábrica Selecionada: " + fiatFactory.getClass().getSimpleName());
        
        // Fabricando modelos Fiat sem conhecer suas classes concretas diretamente no código consumidor
        Sedan sedanFiat = fiatFactory.criarSedan();
        Hatch hatchFiat = fiatFactory.criarHatch();
        
        System.out.print("   Sedan Fiat (" + sedanFiat.getClass().getSimpleName() + "): ");
        sedanFiat.exibirPortaMalas();
        System.out.print("   Hatch Fiat (" + hatchFiat.getClass().getSimpleName() + "): ");
        hatchFiat.exibirConsumo();

        // 2. Criando a Fábrica Concreta da Volkswagen
        MontadoraFactory volksFactory = new VolksFactory();
        System.out.println("\n-> Fábrica Selecionada: " + volksFactory.getClass().getSimpleName());
        
        // Fabricando modelos Volks
        Sedan sedanVolks = volksFactory.criarSedan();
        Hatch hatchVolks = volksFactory.criarHatch();

        System.out.print("   Sedan Volks (" + sedanVolks.getClass().getSimpleName() + "): ");
        sedanVolks.exibirPortaMalas();
        System.out.print("   Hatch Volks (" + hatchVolks.getClass().getSimpleName() + "): ");
        hatchVolks.exibirConsumo();

        System.out.println();

        // ---------------------------------------------------------------------------------
        // [PARTE 3] O DESAFIO: ADIÇÃO DO NOVO PRODUTO SUV ÀS FÁBRICAS
        // ---------------------------------------------------------------------------------
        System.out.println("--- [PARTE 3] TESTE DO NOVO PRODUTO SUV (EVOLUÇÃO DAS MONTADORAS) ---");
        System.out.println("Mercado alterado: adicionando o método criarSUV() na MontadoraFactory.");

        // Fabricando SUV Fiat (Fiat Pulse)
        SUV suvFiat = fiatFactory.criarSUV();
        System.out.print("-> SUV Fiat (" + suvFiat.getClass().getSimpleName() + "): ");
        suvFiat.exibirTracao();

        // Fabricando SUV Volkswagen (Volks T-Cross)
        SUV suvVolks = volksFactory.criarSUV();
        System.out.print("-> SUV Volks (" + suvVolks.getClass().getSimpleName() + "): ");
        suvVolks.exibirTracao();

        System.out.println("\n===============================================================================");
        System.out.println("   TESTE NO CONSOLE CONCLUÍDO COM SUCESSO!");
        System.out.println("===============================================================================\n");

        // ---------------------------------------------------------------------------------
        // LAUNCHE DA INTERFACE GRÁFICA SWING (SE SUPORTADO PELO AMBIENTE)
        // ---------------------------------------------------------------------------------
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
