package atividade4;

import java.util.Scanner;

public class Q4 {
	

	public static void main(String[] args) {
		Scanner input = new Scanner(System.in);
		
		System.out.print("Qual o seu número: ");
	    int numero = input.nextInt();
	    
	    System.out.print("Quantas horas você trabalha: ");
	    int horas = input.nextInt();
		
		System.out.print("Quanto você ganha por hora trabalhada: ");
	    double Htr = input.nextDouble();
	    
	    
	    double salario;
	    salario = Htr * horas;
	    String result = String.format("%.2f", salario);
	    
	    
	    System.out.println("Seu número: "+ numero);
	    System.out.println("Seu salario: "+ result);
	    
	    input.close();
	    
	    
	}

}
