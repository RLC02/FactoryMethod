package factorymethod;

/**
 * ============================================================================
 * [PARTE 1] PATTERN: FACTORY METHOD - INTERFACE PRODUTO (Abstract Product)
 * ============================================================================
 * Esta interface representa a abstração comum de Produto no padrão Factory Method.
 * 
 * Função no Padrão:
 * Define o contrato genérico que todos os veículos produzidos pela fábrica 
 * (como Carro ou Moto) devem seguir. O código cliente interagirá com objetos 
 * através desta interface, desacoplando-se de implementações concretas.
 */
public interface Veiculo {

    /**
     * Exibe no console/tela os detalhes técnicos específicos do veículo instanciado.
     * Cada classe concreta (Carro, Moto) implementará este método com seu comportamento.
     */
    void exibirDetalhes();
}
