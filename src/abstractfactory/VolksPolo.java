package abstractfactory;

/**
 * ============================================================================
 * [PARTE 2] PATTERN: ABSTRACT FACTORY - PRODUTO CONCRETO (Concrete Product)
 * ============================================================================
 * Representa o veículo Hatch da família Volkswagen.
 * Implementa a interface Hatch.
 */
public class VolksPolo implements Hatch {

    @Override
    public void exibirConsumo() {
        System.out.println("[Volkswagen Polo] Consumo médio: 13.8 km/l na gasolina (motor TSI).");
    }

    @Override
    public String toString() {
        return "Volks Polo (Hatch - Consumo: 13.8 km/l TSI)";
    }
}
