package view;

import java.util.Scanner;
import controller.MaximoDivisorComumController;

public class Principal {

	public static void main(String[] args) {
		MaximoDivisorComumController mdc = new MaximoDivisorComumController();
		Scanner leia = new Scanner(System.in);
		
		int a = validaInteiro(leia, "A");
		int b = validaInteiro(leia, "B");
		
		int res = mdc.maximoDivisorComum(a, b);
		
		System.out.println("O máximo divisor comum de "+a+" e "+b+" é: "+res);
		
		leia.close();

	}
	
	public static int validaInteiro(Scanner leia, String nomeVar) {
		
		int numero;
        
        while (true) {
            System.out.println("Digite um valor inteiro e positivo para " + nomeVar + ": ");
            
            if (leia.hasNextInt()) {
                numero = leia.nextInt();
                
                if (numero > 0) {
                    return numero;
                } else {
                    System.out.println("O número deve ser maior que zero.");
                }
            } else {
                System.out.println("'" + leia.next() + "' não é inteiro.");
            }
        }
    }

}
