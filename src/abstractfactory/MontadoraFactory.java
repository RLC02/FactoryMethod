package abstractfactory;

/**
 * Interface Abstract Factory (MontadoraFactory).
 * Define a família de métodos de criação de veículos (Sedan, Hatch e SUV).
 * 
 * NOTA REFLEXIVA (PARTE 3):
 * Para adicionar o novo produto SUV, foi necessário alterar esta interface central,
 * adicionando o método `criarSUV()`. Isso reflete o compromisso (trade-off) do padrão
 * Abstract Factory em relação ao Princípio do Aberto/Fechado (OCP):
 * - É FÁCIL adicionar uma nova fábrica/família inteira (ex: ChevroletFactory).
 * - É DIFÍCIL adicionar um novo tipo de produto a todas as famílias existentes,
 *   pois exige alterar a interface da fábrica abstrata e TODAS as fábricas concretas.
 */
public interface MontadoraFactory {
    
    /**
     * Fabrica um modelo Sedan da montadora correspondente.
     */
    Sedan criarSedan();

    /**
     * Fabrica um modelo Hatch da montadora correspondente.
     */
    Hatch criarHatch();

    /**
     * Fabrica um modelo SUV da montadora correspondente (Adicionado na PARTE 3).
     */
    SUV criarSUV();
}
