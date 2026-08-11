package factorymethod;

/**
 * ============================================================================
 * [PARTE 1] PATTERN: FACTORY METHOD - PRODUTO CONCRETO (Concrete Product)
 * ============================================================================
 * Esta classe representa um produto concreto 'Moto' que implementa a interface Veiculo.
 * 
 * Função no Padrão:
 * Fornece a implementação real do objeto Moto. O cliente NÃO instanciará
 * esta classe diretamente com 'new Moto()', mas sim solicitará à VeiculoFactory.
 */
public class Moto implements Veiculo {

    /**
     * Implementação específica do método exibirDetalhes para a Moto.
     */
    @Override
    public void exibirDetalhes() {
        System.out.println("[Moto] Detalhes: Motocicleta ágil, 2 rodas, capacete obrigatório.");
    }

    /**
     * Retorna uma representação legível do objeto Moto.
     */
    @Override
    public String toString() {
        return "Moto (2 rodas, ágil)";
    }
}
