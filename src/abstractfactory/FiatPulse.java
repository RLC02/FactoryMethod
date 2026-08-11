package abstractfactory;

/**
 * Produto Concreto SUV da família Fiat (Adicionado na PARTE 3).
 */
public class FiatPulse implements SUV {

    @Override
    public void exibirTracao() {
        System.out.println("[Fiat Pulse] Tração: Dianteira com controle de tração TC+ (Modo Off-Road).");
    }

    @Override
    public String toString() {
        return "Fiat Pulse (SUV - Tração Dianteira c/ TC+)";
    }
}
