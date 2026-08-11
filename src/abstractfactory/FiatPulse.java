package abstractfactory;

/**
 * ============================================================================
 * [PARTE 3] PATTERN: ABSTRACT FACTORY - NOVO PRODUTO CONCRETO (Concrete Product)
 * ============================================================================
 * Representa o veículo SUV da família Fiat, introduzido na Parte 3.
 * Implementa a interface SUV.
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
