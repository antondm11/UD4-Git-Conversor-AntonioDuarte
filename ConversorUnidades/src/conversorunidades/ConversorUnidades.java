package conversorunidades;

import java.util.*;

//Función de Convertir Temperatura por Antonio Duarte

//Contribución de Juan Pérez: Módulo de Temperatura

public class ConversorUnidades {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner scan = new Scanner (System.in);
		boolean entradaValida = false;

		while (!entradaValida) {
			try {
				double celsius = 0;
				System.out.println("Introduce una temperatura en grados Celsius ");
				celsius=Double.parseDouble(scan.nextLine());
				double resultadoF = calcularTemperatura (celsius);
				System.out.println("La temperatura en grados Fahrenheit es " + resultadoF + "F ");
				entradaValida = true;
			} catch (NumberFormatException e) {
				System.out.println("Error: Ingrese un número ");
			}
		}
		scan.close();
	}

	public static double calcularTemperatura (double num){
		double fahrenheit = (num *(9/5) + 32);
		return fahrenheit;
	}

}

