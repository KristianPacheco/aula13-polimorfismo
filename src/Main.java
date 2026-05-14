import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        double distancia;
        int opcao;

        System.out.print("Informe a distância: ");
        distancia = teclado.nextDouble();

        System.out.print("Selecione o tipo de corrida: \n1 - Pop\n2 - Normal\n3 - Luxo\n4 - Cancelar");
        opcao = teclado.nextInt();
        Corrida corrida;
        double valorBase = 5;
        
        switch (opcao){
            case 1:
                //faça alguma coisa;
                corrida = new CorridaPop();
                selecionarCorrida(corrida, distancia, valorBase, teclado);
                break;
            case 2:
                corrida = new CorridaNormal();
                selecionarCorrida(corrida, distancia, valorBase, teclado);
                break;
            case 3:
                corrida = new CorridaLuxo();
                selecionarCorrida(corrida, distancia, valorBase, teclado);
                break;
            case 4:
                //ainda outra coisa;
                break;
            default:
                System.out.println("Opção inválida!");
                break;
        }
    }

    private static boolean selecionarCorrida(Corrida corrida, double distancia, double valorBase, Scanner teclado) {
        int confirmacao;
        System.out.println("Informações da corrida selecionada: ");
        System.out.println(corrida);
        System.out.println("Preço final: " + corrida.calcularPreco(distancia, valorBase));
        System.out.println("Deseja confirmar? \n1 - Sim\n2 - Não");
        confirmacao = teclado.nextInt();
        if(confirmacao == 1){
            return true;
        }
        return false;
    }
}