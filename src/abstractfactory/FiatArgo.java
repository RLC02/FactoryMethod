package abstractfactory;

/**
 * ============================================================================
 * [PARTE 2] PATTERN: ABSTRACT FACTORY - PRODUTO CONCRETO (Concrete Product)
 * ============================================================================
 * Representa o veículo Hatch da família Fiat.
 * Implementa a interface Hatch.
 */
public class FiatArgo implements Hatch {

    @Override
    public void exibirConsumo() {
        System.out.println("[Fiat Argo] Consumo médio: 13.5 km/l na gasolina (urbano/rodoviário).");
    }

    @Override
    public String toString() {
        return "Fiat Argo (Hatch - Consumo: 13.5 km/l)";
    }
}
