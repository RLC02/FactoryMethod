package abstractfactory;

/**
 * ============================================================================
 * [PARTE 3] PATTERN: ABSTRACT FACTORY - NOVO PRODUTO CONCRETO (Concrete Product)
 * ============================================================================
 * Representa o veículo SUV da família Volkswagen, introduzido na Parte 3.
 * Implementa a interface SUV.
 */
public class VolksTCross implements SUV {

    @Override
    public void exibirTracao() {
        System.out.println("[Volkswagen T-Cross] Tração: Dianteira com assistente de partida em rampa e suspensão elevada.");
    }

    @Override
    public String toString() {
        return "Volks T-Cross (SUV - Tração Dianteira Elevada)";
    }
}
