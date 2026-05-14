public class CorridaPop extends Corrida{
    public CorridaPop() {
        super(2, false);
    }



    @Override
    public double calcularPreco(double distancia, double valor) {
        return super.calcularPreco(distancia, valor) * 0.9;
    }
}
