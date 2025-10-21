import java.util.Scanner;
import java.util.Locale;

public class ControleDeFluxo {

    public static void main(String[] args){
        double nota1;
        double nota2;
        double nota3;
        double nota4;

        Scanner scan = new Scanner(System.in);
        scan.useLocale(Locale.US);

        System.out.println("Digite a primeira nota ");
        nota1 = scan.nextDouble();
        System.out.println("Digite a segunda nota ");
        nota2 = scan.nextDouble();
        System.out.println("Digite a terceira nota ");
        nota3 = scan.nextDouble();
        System.out.println("Digite a quarta nota ");
        nota4 = scan.nextDouble();

        double media = (nota1+nota2+nota3+nota4)/4.0;

        if (media >= 7.0){
            System.out.println("Aprovado com a média: "+media);
            }else if(media>=5.0){
            System.out.println("Recuperação com a média: "+media);
            }else{
            System.out.println("Reprovado com a média: "+media);
        }
        scan.close();
    }
}
