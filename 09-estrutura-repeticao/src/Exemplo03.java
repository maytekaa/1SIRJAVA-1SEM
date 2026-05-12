import java.util.Scanner;

public class Exemplo03 {

    public static void main(String[] args) {

        // programa p imprimir apenas os numeros impares dentro de um intervalo, informado pelo usuario

        //declaração de variáveis
        Scanner sc = new Scanner(System.in);
        int inicio, fim, contador;

        //entrada de dados
        System.out.println("Início: ");
        inicio = sc.nextInt();

        System.out.println("Fim: ");
        fim = sc.nextInt();

        //processamento de dados

        if (inicio % 2 == 0) {

            contador = inicio = 1;
        }
        else {
            contador = inicio;
        }

        while (contador <= fim) {

            System.out.println(contador);
            contador = contador + 2;
        }
    }
}
