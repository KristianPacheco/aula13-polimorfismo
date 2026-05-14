public class Corrida {
    private int qtdPassageiros;
    private boolean arCondicionado;

    public Corrida(int qtdPassageiros, boolean arCondicionado) {
        this.qtdPassageiros = qtdPassageiros;
        this.arCondicionado = arCondicionado;
    }

    public double calcularPreco(double distancia, double valor){
        return distancia * valor;
    }

    @Override
    public String toString() {
        if(arCondicionado) {
            return "Quantidade máxima de passageiros: " + qtdPassageiros + " - Com ar condicionado";
        }
        return "Quantidade máxima de passageiros: " + qtdPassageiros + " - Sem ar condicionado";
    }

    public int getQtdPassageiros() {
        return qtdPassageiros;
    }

    public void setQtdPassageiros(int qtdPassageiros) {
        this.qtdPassageiros = qtdPassageiros;
    }

    public boolean isArCondicionado() {
        return arCondicionado;
    }

    public void setArCondicionado(boolean arCondicionado) {
        this.arCondicionado = arCondicionado;
    }
}
