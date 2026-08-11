package abstractfactory;

/**
 * Produto Concreto SUV da família Volkswagen (Adicionado na PARTE 3).
 */
public class VolksTCross implements SUV {

    @Override
    public void exibirTracao() {
        System.out.println("[Volkswagen T-Cross] Tração: Dianteira com assistente de partida em rampa e suspensão elevada.");
    }

    @Override
    public String toString() {
        return "Volks T-Cross (SUV - Tração Dianteira Elevada)";
    }
}
