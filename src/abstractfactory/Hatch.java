package abstractfactory;

/**
 * ============================================================================
 * [PARTE 2] PATTERN: ABSTRACT FACTORY - PRODUTO ABSTRATO (Abstract Product)
 * ============================================================================
 * Interface que representa a família de produtos do tipo Hatch.
 * Toda montadora (Fiat, Volkswagen, etc.) que fabricar um modelo Hatch 
 * implementará esta interface.
 */
public interface Hatch {

    /**
     * Exibe informações sobre o consumo de combustível do veículo Hatch.
     */
    void exibirConsumo();
}
