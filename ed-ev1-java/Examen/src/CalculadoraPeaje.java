import java.util.Scanner;

public class CalculadoraPeaje {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Scanner readFromConsole = new Scanner(System.in);

		
		String vehiculo,ejesString,abono;
		double peajeBase = 0,ejesNumero = 0;
		
		System.out.print("El tipo de Vehiculo (Moto-Coche-Camión): ");
		vehiculo = readFromConsole.nextLine();
		
		if (vehiculo.toLowerCase().equals("camión")) {
		System.out.print("Numero de Ejes: ");
		ejesString = readFromConsole.nextLine();
		ejesNumero = Double.parseDouble(ejesString);
		}
		
		System.out.print("Tiene abono de autopista (Sí/No)");
		abono = readFromConsole.nextLine();
		
		
		switch(vehiculo.toUpperCase()) {
		case "COCHE":
			peajeBase = 3;
			break;
		case "MOTO":
			peajeBase = 2;			
			break;
		case "CAMION":
			peajeBase = 5*ejesNumero;			
			break;
		}
		
		if (abono.toUpperCase().equals("SÍ")) {
			peajeBase = peajeBase/2;
		}
		
		System.out.println("El precio final del peaje es: " + peajeBase);

		
		
	}

}
