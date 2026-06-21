import java.util.Scanner;

class Calculadora {
    public static void main(String[] args) {
        System.out.println("Calculadora");

        // Declarando o Scanner
        Scanner leitor = new Scanner(System.in);

        // Extraindo os números
        System.out.println("digite um número: ");
        int numero1 = leitor.nextInt();

        System.out.println("digite outro número: ");
        int numero2 = leitor.nextInt();

        // Limpando o "Enter"
        leitor.nextLine();

        // Extraindo a operação
        System.out.println("Escolha uma operação (+, -, * ou /):");
        String operaçao = leitor.nextLine();

        // Calculando
        if (operaçao.equals("+")) {
            System.out.println("Resultado: " + (numero1 + numero2));
        } else if (operaçao.equals("-")) {
            System.out.println("Resultado: " + (numero1 - numero2));
        } else if (operaçao.equals("*")) {
            System.out.println("Resultado: " + (numero1 * numero2));
        } else if (operaçao.equals("/")) {
            if (numero2 != 0) {
                System.out.println("Resultado: " + (numero1 / numero2));
            } else {
                System.out.println("Erro: Não é possível dividir por zero!");
            }
        } else {
            System.out.println("Operação inválida!");
        }

        leitor.close();
    }
}
