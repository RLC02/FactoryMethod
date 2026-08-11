package abstractfactory;

/**
 * ============================================================================
 * [PARTE 2] PATTERN: ABSTRACT FACTORY - PRODUTO CONCRETO (Concrete Product)
 * ============================================================================
 * Representa o veículo Sedan da família Fiat.
 * Implementa a interface Sedan.
 */
public class FiatCronos implements Sedan {

    @Override
    public void exibirPortaMalas() {
        System.out.println("[Fiat Cronos] Porta-malas: Generosos 525 litros de capacidade.");
    }

    @Override
    public String toString() {
        return "Fiat Cronos (Sedan - Porta-malas: 525L)";
    }
}
