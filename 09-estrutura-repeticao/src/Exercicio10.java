import java.util.Scanner;

public class Exercicio10 {

    public static void main(String[] args) {

        //declaração de variaveis
        Scanner sc = new Scanner(System.in);
        int voto = 1 ;
        int candidato1 = 0, candidato2 = 0, candidado3 = 0;
        int invalido = 0, total = 0;
        double pc1, pc2, pc3;


        //entrada de dados

        while (voto != 0){

            System.out.println("[1] Candidato 1\n" +
                    "[2] Candidato 2\n" +
                    "[3] Candidato 3\n" +
                    "[0] Finalizar" ); // \n -> enter
            voto = sc.nextInt();

            if (voto == 0){
                break;
            }

            if (voto == 1){

            candidato1++;
            total++;
            }

            else if (voto == 2){

            candidato2++;
            total++;
            }

            else if (voto == 3){

                candidado3++;
                total++;
            }

            else{
                invalido++;
            }

        }

        System.out.println("[1] Candidato 1 --> "+ candidato1 +"\n"+
                "[2] Candidato 2 --> "+ candidato2 +"\n" +
                "[3] Candidato 3 --> "+ candidado3 + "\n" +
                "[0] Finalizar\n" +
                "Inválidos --> "+ invalido);
        
        //calcular o total de votos 
        pc1 = (double) candidato1 / total * 100;
        pc2 = (double) candidato2 / total * 100;
        pc3 = (double) candidado3 / total * 100;

        System.out.println();
        System.out.println("Total de votos --> "+ total);
        System.out.println("Porcentagem candidato 1 = "+ pc1 + "\n" +
                "Porcentagem candidato 2 = "+ pc2 + "\n" +
                "Porcentagem candidato 3 = "+ pc3 + "\n");
        
        if (candidato1 > candidato2 && candidato1 > candidado3){

            System.out.println("Vencedor --> Candidato 1");
        }
        
        else if(candidato2 > candidado3){
            System.out.println("Vencedor --> Candidato 2");
        }
        
        else {
            System.out.println("Vencedor --> Candidato 3");
        }
    }
}
