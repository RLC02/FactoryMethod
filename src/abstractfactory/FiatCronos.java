package abstractfactory;

/**
 * Produto Concreto Sedan da família Fiat.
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
