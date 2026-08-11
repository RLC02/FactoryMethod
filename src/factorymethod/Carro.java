package factorymethod;

/**
 * ============================================================================
 * [PARTE 1] PATTERN: FACTORY METHOD - PRODUTO CONCRETO (Concrete Product)
 * ============================================================================
 * Esta classe representa um produto concreto 'Carro' que implementa a interface Veiculo.
 * 
 * Função no Padrão:
 * Fornece a implementação real do objeto Carro. O cliente NÃO instanciará
 * esta classe diretamente com 'new Carro()', mas sim solicitará à VeiculoFactory.
 */
public class Carro implements Veiculo {

    /**
     * Implementação específica do método exibirDetalhes para o Carro.
     */
    @Override
    public void exibirDetalhes() {
        System.out.println("[Carro] Detalhes: Automóvel de passeio, 4 rodas, capacidade para 5 passageiros.");
    }

    /**
     * Retorna uma representação legível do objeto Carro.
     */
    @Override
    public String toString() {
        return "Carro (4 rodas, 5 passageiros)";
    }
}
