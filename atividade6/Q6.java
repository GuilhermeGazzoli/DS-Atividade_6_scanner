package atividade6;
import java.util.Scanner;

public class Q6 {

	public static void main(String[] args) {
	Scanner input = new Scanner(System.in);
	System.out.print("Digite um número: ");
	float A = input.nextFloat();
	System.out.print("Digite um número: ");
	float B = input.nextFloat();
	System.out.print("Digite um número: ");
	float C = input.nextFloat();
	
	double triangulo = (A * C) / 2;
	System.out.println("Triangulo: "+ triangulo);
	
	final double pi = 3.14159;
	double circulo = (C * C) * pi;
	System.out.println("Círculo: "+ circulo);
	
	double trapezio = ((A + B) * C)/2;
	System.out.println("Trapézio: "+ trapezio);
	
	double quadrado = B * B;
	System.out.println("Quadrado: "+ quadrado);
	
	double retangulo = A * B;
	System.out.println("Retangulo: "+ retangulo);
	
	input.close();
	
	
	
	
	}

}
