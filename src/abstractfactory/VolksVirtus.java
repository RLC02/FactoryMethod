package abstractfactory;

/**
 * ============================================================================
 * [PARTE 2] PATTERN: ABSTRACT FACTORY - PRODUTO CONCRETO (Concrete Product)
 * ============================================================================
 * Representa o veículo Sedan da família Volkswagen.
 * Implementa a interface Sedan.
 */
public class VolksVirtus implements Sedan {

    @Override
    public void exibirPortaMalas() {
        System.out.println("[Volkswagen Virtus] Porta-malas: 521 litros de capacidade com iluminação.");
    }

    @Override
    public String toString() {
        return "Volks Virtus (Sedan - Porta-malas: 521L)";
    }
}
