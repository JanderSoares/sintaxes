import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Digite o seu nome: ");
        String nome = sc.nextLine();
        System.out.println("Meu nome é "+nome);

        System.out.print("Digite o valor da nota 1: ");
        double n1=sc.nextDouble();
        System.out.print("Digite o valor da nota 2: ");
        double n2=sc.nextDouble();
        System.out.print("Digite o valor da nota 3: ");
        double n3=sc.nextDouble();
        System.out.print("Digite o valor da nota 4: ");
        double n4=sc.nextDouble();
        double media = (n1+n2+n3+n4)/4.0;
        System.out.println("Minha média é "+media);
        if(media>=6.0){
            System.out.println("Aprovado");
        } else if(media>5.0){
            System.out.println("Recuperação");
        } else{
            System.out.println("Reprovado");
        }
    }
}
