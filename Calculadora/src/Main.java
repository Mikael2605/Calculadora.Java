import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
               Scanner sc = new Scanner(System.in);
               System.out.println("Digite o primeiro numero: ");
               int num1 = sc.nextInt();
               System.out.println("Digite o segundo numero: ");
               int num2 = sc.nextInt();
               System.out.println("Digite uma operação(+, -, *, /): ");
               char op = sc.next().charAt(0);
               sc.close();
               int result = 0;

               switch (op) {
                   case '+': result = num1 + num2; break;
                   case '-': result = num1 - num2; break;
                   case '*': result = num1 * num2; break;
                   case '/': result = num1 / num2; break;
                   default:
                       System.out.println("Operação Inválida!");
               }
        System.out.println(num1+" "+op+" "+num2+": "+result);
    }
}