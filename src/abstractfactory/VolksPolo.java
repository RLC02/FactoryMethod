package abstractfactory;

/**
 * Produto Concreto Hatch da família Volkswagen.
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
