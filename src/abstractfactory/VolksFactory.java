package abstractfactory;

/**
 * ============================================================================
 * [PARTE 2 & 3] PATTERN: ABSTRACT FACTORY - FÁBRICA CONCRETA (Concrete Factory)
 * ============================================================================
 * Implementa a interface MontadoraFactory garantindo que todos os veículos 
 * produzidos pertençam exclusivamente à família da marca VOLKSWAGEN.
 * 
 * Garantia de Consistência do Padrão:
 * O cliente que utilizar a VolksFactory nunca correrá o risco de receber misturado 
 * um produto da Fiat ou de outra marca.
 */
public class VolksFactory implements MontadoraFactory {

    /**
     * Instancia e retorna o Sedan da Volkswagen (Volks Virtus).
     */
    @Override
    public Sedan criarSedan() {
        return new VolksVirtus();
    }

    /**
     * Instancia e retorna o Hatch da Volkswagen (Volks Polo).
     */
    @Override
    public Hatch criarHatch() {
        return new VolksPolo();
    }

    /**
     * Instancia e retorna o SUV da Volkswagen (Volks T-Cross - Adicionado na Parte 3).
     */
    @Override
    public SUV criarSUV() {
        return new VolksTCross();
    }
}
