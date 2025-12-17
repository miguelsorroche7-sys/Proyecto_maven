package pruebas;

import java.util.Scanner;

public class ConvertidorMoneda {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		  Scanner scanner = new Scanner(System.in);

	        System.out.print("Introduce la cantidad en euros: ");
	        double euros = scanner.nextDouble();

	        System.out.print("Introduce la moneda (d para dólar, p para libra, y para yen): ");
	        char moneda = scanner.next().charAt(0);

	        double convertido = 0;
	        switch (moneda) {
	            case 'd':
	                convertido = euros * 1.1; // Ejemplo de tipo de cambio
	                System.out.println("Cantidad en dólares: " + convertido);
	                break;
	            case 'p':
	                convertido = euros * 0.9; // Ejemplo de tipo de cambio
	                System.out.println("Cantidad en libras: " + convertido);
	                break;
	            case 'y':
	                convertido = euros * 120; // Ejemplo de tipo de cambio
	                System.out.println("Cantidad en yenes: " + convertido);
	                break;
	            default:
	                System.out.println("Moneda inválida");
	        }

	        scanner.close();
	    }
	

	}

