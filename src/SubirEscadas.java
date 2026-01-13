public class SubirEscadas {

    public static int calcularFormas(int n){

        //validação
        if (n < 0){
            return 0;
        }

        //caso base
        if (n == 0 || n == 1){
            return 1;
        }



        //chamada recursiva
        return calcularFormas(n - 1) + calcularFormas(n - 2);
    }
}
