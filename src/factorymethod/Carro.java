package factorymethod;

/**
 * Produto Concreto do padrão Factory Method.
 * Implementa a interface Veiculo representando um Carro.
 */
public class Carro implements Veiculo {

    @Override
    public void exibirDetalhes() {
        System.out.println("[Carro] Detalhes: Automóvel de passeio, 4 rodas, capacidade para 5 passageiros.");
    }

    @Override
    public String toString() {
        return "Carro (4 rodas, 5 passageiros)";
    }
}
