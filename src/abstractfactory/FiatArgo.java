package abstractfactory;

/**
 * Produto Concreto Hatch da família Fiat.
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
