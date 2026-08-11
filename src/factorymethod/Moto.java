package factorymethod;

/**
 * Produto Concreto do padrão Factory Method.
 * Implementa a interface Veiculo representando uma Moto.
 */
public class Moto implements Veiculo {

    @Override
    public void exibirDetalhes() {
        System.out.println("[Moto] Detalhes: Motocicleta agil, 2 rodas, capacete obrigatório.");
    }

    @Override
    public String toString() {
        return "Moto (2 rodas, ágil)";
    }
}
