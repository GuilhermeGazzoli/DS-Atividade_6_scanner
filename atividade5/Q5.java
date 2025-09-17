package atividade5;

import java.util.Scanner;

public class Q5 {

	public static void main(String[] args) {
		Scanner input = new Scanner(System.in);
		
		System.out.print("Qual o codigo da peça?: ");
	    int codigop1 = input.nextInt();
	    System.out.print("Há quantas dessas peças?: ");
	    int qntp1 = input.nextInt();
	    System.out.print("Qual o valor da unidade dessa mesma peça?: ");
	    double vup1 = input.nextDouble();
		System.out.print("Qual o codigo da peça?: ");
	    int codigop2 = input.nextInt();
	    System.out.print("Há quantas dessas peças?: ");
	    int qntp2 = input.nextInt();
	    System.out.print("Qual o valor da unidade dessa mesma peça?: ");
	    double vup2 = input.nextDouble();
	    
	   double valoritem1; 
	   valoritem1 = vup1 * qntp1;
	   double valoritem2;
	   valoritem2 = vup2 * qntp2;
	   double total;
	   total = valoritem1 + valoritem2;
	   
	   System.out.println("Valor item 1: "+ valoritem1);
	   System.out.println("Valor item 2: "+ valoritem2);
	   System.out.println("Valor total: "+ total);
	   
	   input.close();

	}

}
