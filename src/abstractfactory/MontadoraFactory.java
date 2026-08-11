package abstractfactory;

/**
 * ============================================================================
 * [PARTE 2 & 3] PATTERN: ABSTRACT FACTORY - FÁBRICA ABSTRATA (Abstract Factory)
 * ============================================================================
 * Interface que estabelece o contrato para a criação de uma família de produtos 
 * veículos relacionados (Sedan, Hatch e SUV).
 * 
 * ============================================================================
 * 🚨 REFLEXÃO ARQUITETURAL SOBRE A PARTE 3 (OPEN/CLOSED PRINCIPLE - OCP)
 * ============================================================================
 * Quando o mercado exigiu o lançamento do veículo SUV (Parte 3), fomos obrigados a:
 * 1. Alterar ESTA interface central para incluir o método 'SUV criarSUV()'.
 * 2. Atualizar TODAS as fábricas concretas que a implementam (FiatFactory e VolksFactory).
 * 
 * Lição de Design:
 * - O padrão Abstract Factory FACILITA a inclusão de NOVAS FÁBRICAS (ex: ChevroletFactory), 
 *   pois não exige alterar nenhuma interface existente (cumpre o OCP).
 * - O padrão DIFICULTA a inclusão de NOVOS TIPOS DE PRODUTOS (ex: SUV), pois exige alterar 
 *   a fábrica abstrata e todas as fábricas concretas (viola temporariamente o OCP).
 */
public interface MontadoraFactory {

    /**
     * Fabrica o produto Sedan correspondente à montadora concreta.
     * @return Objeto implementando a interface Sedan.
     */
    Sedan criarSedan();

    /**
     * Fabrica o produto Hatch correspondente à montadora concreta.
     * @return Objeto implementando a interface Hatch.
     */
    Hatch criarHatch();

    /**
     * Fabrica o produto SUV correspondente à montadora concreta (Adicionado na PARTE 3).
     * @return Objeto implementando a interface SUV.
     */
    SUV criarSUV();
}
