import java.util.Scanner;

public class ContaTerminal {

    public static void main(String[] args) throws Exception {
        String NomeCliente, Agencia;
        int Numero;
        double Saldo = 0.0;

        Scanner sc = new Scanner(System.in);
        while (true) {
            System.out.println("Por favor, digite o número da conta!");
            System.out.print("Número da Conta: ");
            if (sc.hasNextInt()) {
                Numero = sc.nextInt();
                break;
            }
            System.out.println("Valor inválido. Utilize somente *Números*");
            sc.next();
        }
        System.out.println("Por favor, digite o número da agência!");
        System.out.print("Agência: ");
        Agencia = sc.next();
        System.out.println("Por favor, digite o nome do cliente!");
        System.out.print("Nome do Cliente: ");
        sc.nextLine();
        NomeCliente = sc.nextLine();
        while (true) {
            System.out.println("Por favor, digite o saldo!");
            System.out.print("Saldo: ");
            if (sc.hasNextDouble()) {
                Saldo = sc.nextDouble();
                break;
            }
            System.out.println("Valor inválido. Tente novamente.");
            sc.next();
        }

        sc.close();
        
        System.out.println("Olá " + NomeCliente + ", obrigado por criar uma conta em nosso banco, sua agência é "+ Agencia + ", conta " + Numero + " e seu saldo " + Saldo + " já está disponível para saque");
    }
    
}
