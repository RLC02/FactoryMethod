package abstractfactory;

/**
 * Fábrica Concreta para a família de veículos Fiat.
 * Implementa MontadoraFactory produzindo FiatCronos, FiatArgo e FiatPulse.
 */
public class FiatFactory implements MontadoraFactory {

    @Override
    public Sedan criarSedan() {
        return new FiatCronos();
    }

    @Override
    public Hatch criarHatch() {
        return new FiatArgo();
    }

    @Override
    public SUV criarSUV() {
        return new FiatPulse();
    }
}
