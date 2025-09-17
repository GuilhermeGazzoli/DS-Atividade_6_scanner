package atividade3;

import java.util.Scanner;

public class Q3 {

	public static void main(String[] args) {
		Scanner input = new Scanner(System.in);
	    
	    System.out.print("Digite o valor A:");
	    int A = input.nextInt();
	    
	    System.out.print("Digite o valor B:");
	    int B = input.nextInt();
	    
	    System.out.print("Digite o valor C:");
	    int C = input.nextInt();
	    
	    System.out.print("Digite o valor D:");
	    int D = input.nextInt();
	    
	    int diferenca = (A * B) - (C * D);
	    System.out.println("A diferença é: " +diferenca);
	    
	    input.close();
	    
	    

	}

}
