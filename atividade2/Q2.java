package atividade2;

import java.util.Scanner;


public class Q2 {

	public static void main(String[] args) {
		Scanner input = new Scanner(System.in);
		
		 final double pi = 3.14159;
		 
		    System.out.print("Digite o raio do circulo com virgula:");
		    double raiocirculo = input.nextDouble();
		    
		    double area = pi * (raiocirculo * raiocirculo);
		    
		    System.out.printf("%.4f%n", area);
		    
		    input.close();

	}

}
