package org.example;

public class CalculadoraSimples {
 
    public int somar(int a, int b) {
        return a + b;
    }

    public int subtrair(int a, int b) {
        return a - b;
    }

    public int multiplicar(int a, int b) {
        return a * b;
    }

    public int dividir(int a, int b) {
        if (b == 0) {
            throw new IllegalArgumentException("Divisão por zero não é permitida.");
        }
        return a / b;
    }

 
    public static void main(String[] args) {
        System.out.println("Calculadora Simples");
        CalculadoraSimples calc = new CalculadoraSimples();
        while(true) {
            System.out.println("Escolha a operação: 1 - Somar, 2 - Subtrair, 3 - Multiplicar, 4 - Dividir, 0 - Sair");
            int operacao = new java.util.Scanner(System.in).nextInt();
            if (operacao == 0) {
                System.out.println("Encerrando a calculadora. Até mais!");
                break;
            }
            System.out.println("Digite o primeiro número:");
            int num1 = new java.util.Scanner(System.in).nextInt();
            System.out.println("Digite o segundo número:");
            int num2 = new java.util.Scanner(System.in).nextInt();

            try {
                switch (operacao) {
                    case 1:
                        System.out.println("Resultado: " + calc.somar(num1, num2));
                        break;
                    case 2:
                        System.out.println("Resultado: " + calc.subtrair(num1, num2));
                        break;
                    case 3:
                        System.out.println("Resultado: " + calc.multiplicar(num1, num2));
                        break;
                    case 4:
                        System.out.println("Resultado: " + calc.dividir(num1, num2));
                        break;
                    default:
                        System.out.println("Operação inválida. Tente novamente.");
                }
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }
 
    }
}