package abstractfactory;

/**
 * ============================================================================
 * [PARTE 2] PATTERN: ABSTRACT FACTORY - PRODUTO ABSTRATO (Abstract Product)
 * ============================================================================
 * Interface que representa a família de produtos do tipo Sedan.
 * Toda montadora (Fiat, Volkswagen, etc.) que fabricar um modelo Sedan 
 * implementará esta interface.
 */
public interface Sedan {

    /**
     * Exibe informações sobre o porta-malas do veículo Sedan.
     */
    void exibirPortaMalas();
}
