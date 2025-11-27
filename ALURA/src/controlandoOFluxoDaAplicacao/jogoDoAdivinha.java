package controlandoOFluxoDaAplicacao;

import java.util.Random;
import java.util.Scanner;

public class jogoDoAdivinha {
    public static void main(String[] args) {
        int numAleatorio = new Random().nextInt(100);
        Scanner leitura = new Scanner(System.in);
        int escolha = 0;
        int tentativa = 1;

        while (tentativa < 5){
            System.out.println("Tente adivinhar o numero de 0 a 100");
            System.out.println("Coloque aqui o valor que vc acha: ");
            escolha = leitura.nextInt();

            if (escolha == numAleatorio) {
                System.out.println("Parabens, vc acertou o numero! O numero é: "+ numAleatorio);
                break;
            }else if(escolha < numAleatorio){
                System.out.println("Que pena, vc errou! O número digitado é MAIOR que o número gerado");
            }else{
                System.out.println("Que pena, vc errou! O número digitado é MENOR que o número gerado");
            }
            tentativa++;
        }
        System.out.println("Vc perdeu!, o número era = " + numAleatorio);
    }
}
