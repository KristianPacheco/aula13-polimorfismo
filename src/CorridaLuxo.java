public class CorridaLuxo extends Corrida{


    public CorridaLuxo() {
        super(4, true);
    }

    @Override
    public double calcularPreco(double distancia, double valor) {
        return super.calcularPreco(distancia, valor) * 1.3;
    }

    @Override
    public String toString() {
        return super.toString() + " - Veículos de categoria superior";
    }
}
