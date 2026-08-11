package abstractfactory;

/**
 * ============================================================================
 * [PARTE 3] PATTERN: ABSTRACT FACTORY - NOVO PRODUTO ABSTRATO (Abstract Product)
 * ============================================================================
 * Interface introduzida na PARTE 3 da atividade para simular a mudança de mercado.
 * Agora todas as montadoras precisam suportar a fabricação de um veículo SUV.
 */
public interface SUV {

    /**
     * Exibe informações sobre o sistema de tração e modo Off-Road do SUV.
     */
    void exibirTracao();
}
