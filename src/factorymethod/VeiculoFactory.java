package factorymethod;

/**
 * Factory Method (Criador Concreto).
 * Responsável por instanciar os veículos concretos sem expor a lógica de instanciação ao cliente.
 */
public class VeiculoFactory {

    /**
     * Método Fábrica para criação de objetos que implementam Veiculo.
     * 
     * @param tipo Nome do tipo de veículo desejado ("CARRO" ou "MOTO").
     * @return Instância de Veiculo correspondente ao tipo informado.
     * @throws IllegalArgumentException se o tipo for desconhecido ou nulo.
     */
    public static Veiculo criarVeiculo(String tipo) {
        if (tipo == null) {
            throw new IllegalArgumentException("O tipo de veículo não pode ser nulo.");
        }

        switch (tipo.trim().toUpperCase()) {
            case "CARRO":
                return new Carro();
            case "MOTO":
                return new Moto();
            default:
                throw new IllegalArgumentException("Tipo de veículo não suportado: " + tipo);
        }
    }
}
