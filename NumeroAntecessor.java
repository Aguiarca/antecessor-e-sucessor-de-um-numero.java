package numero.antecessor;

import java.util.Scanner;   
public class NumeroAntecessor{
    public static void main(String[] args) {
    try (Scanner leia = new Scanner(System.in)) {
        int v1,a,s;
        System.out.print("Digite um numero: ");
        v1 = leia.nextInt();
        a = v1 - 1;
        System.out.println("O antecessor do numero é: " + a);
        s = v1 + 1;
        System.out.println("O sucessor do numero é: " + s);
    }
    }
}