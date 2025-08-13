import java.util.Scanner;
public class ContaTerminal {
    public static void main(String[] args) {
        Scanner scanner=new Scanner(System.in);
        System.out.println("Digite seu nome: ");
        String nome=scanner.nextLine();

        System.out.println("Digite sua agencia: ");
        String agencia=scanner.nextLine();

        System.out.println("Digite sua conta: ");
        int numero=scanner.nextInt();

        System.out.println("Digite seu saldo: ");
        float saldo=scanner.nextFloat();

        System.out.println("Olá "+nome+" , obrigado por criar uma conta em nosso banco, sua agência é: "+agencia+" , conta: "+numero+" e seu saldo: "+saldo+" já está disponível para saque");


    }
}