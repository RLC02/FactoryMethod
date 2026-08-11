package abstractfactory;

/**
 * ============================================================================
 * [PARTE 2 & 3] PATTERN: ABSTRACT FACTORY - FÁBRICA CONCRETA (Concrete Factory)
 * ============================================================================
 * Implementa a interface MontadoraFactory garantindo que todos os veículos 
 * produzidos pertençam exclusivamente à família da marca FIAT.
 * 
 * Garantia de Consistência do Padrão:
 * O cliente que utilizar a FiatFactory nunca correrá o risco de receber misturado 
 * um produto da Volkswagen ou de outra marca.
 */
public class FiatFactory implements MontadoraFactory {

    /**
     * Instancia e retorna o Sedan da Fiat (Fiat Cronos).
     */
    @Override
    public Sedan criarSedan() {
        return new FiatCronos();
    }

    /**
     * Instancia e retorna o Hatch da Fiat (Fiat Argo).
     */
    @Override
    public Hatch criarHatch() {
        return new FiatArgo();
    }

    /**
     * Instancia e retorna o SUV da Fiat (Fiat Pulse - Adicionado na Parte 3).
     */
    @Override
    public SUV criarSUV() {
        return new FiatPulse();
    }
}
