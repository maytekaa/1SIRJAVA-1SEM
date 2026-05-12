import java.util.Scanner;

public class Exemplo2 {

    public static void main(String[] args) {

        //programa p imprimir no vídeo os números dentro de um intervalo, fornecido pelo usuário

        //declaração de variáveis
        Scanner sc = new Scanner(System.in);
        int inicio, fim;


        //entrada de dados
        System.out.println("Início do intervalo:");
        inicio = sc.nextInt();

        System.out.println("Fim do intervalo:");
        fim = sc.nextInt();

        //processamento e saída de dados

        while (inicio <= fim) {
            System.out.println( inicio + " " );

            inicio = inicio + 1;
        }
    }
}
