package factorymethod;

/**
 * ============================================================================
 * [PARTE 1] PATTERN: FACTORY METHOD - CRIADOR CONCRETO (Concrete Creator / Factory)
 * ============================================================================
 * Classe responsável por centralizar a lógica de criação e instanciação 
 * de objetos do tipo Veiculo.
 * 
 * Objetivo Principal:
 * Encapsular a decisão de qual classe concreta instanciar (Carro ou Moto) 
 * com base nos parâmetros recebidos, liberando a classe Main (Cliente) da 
 * responsabilidade de conhecer ou utilizar o operador 'new' diretamente nas 
 * classes concretas.
 */
public class VeiculoFactory {

    /**
     * Método Fábrica (Factory Method).
     * 
     * @param tipo String indicando o tipo de veículo desejado ("CARRO" ou "MOTO").
     * @return Objeto que implementa a interface Veiculo (Carro ou Moto).
     * @throws IllegalArgumentException Caso o tipo informado seja nulo ou inválido.
     */
    public static Veiculo criarVeiculo(String tipo) {
        // Validação preventiva contra valores nulos
        if (tipo == null) {
            throw new IllegalArgumentException("Erro: O tipo de veículo não pode ser nulo.");
        }

        // Tratamento da String (remove espaços e converte para maiúsculo para evitar erros de digitação)
        String tipoFormatado = tipo.trim().toUpperCase();

        // Lógica condicional de criação dos produtos concretos
        switch (tipoFormatado) {
            case "CARRO":
                // Retorna uma nova instância da classe Carro
                return new Carro();

            case "MOTO":
                // Retorna uma nova instância da classe Moto
                return new Moto();

            default:
                // Lança exceção amigável caso seja informado um tipo não mapeado
                throw new IllegalArgumentException("Erro: Tipo de veículo desconhecido '" + tipo + "'. Use 'CARRO' ou 'MOTO'.");
        }
    }
}
