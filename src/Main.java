import java.util.Scanner;


public class Main {

    static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Digite o numero de degraus: ");
        int n = sc.nextInt();

        if (n <= 0){
            System.out.println("Numero de degraus deve ser maior que zero.");
            return ;
        }else {

            int resultado = SubirEscadas.calcularFormas(n);

            System.out.println("Numero de maneiras de subir a escada: " + resultado);
        }
        sc.close();

    }


}
