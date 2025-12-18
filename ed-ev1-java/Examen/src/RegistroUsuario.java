import java.util.Scanner;

public class RegistroUsuario {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Scanner readFromConsole = new Scanner(System.in);
		
		String nombreCompleto,login,contraseña,comprobador;
		
		System.out.print("Introduce tu nombre completo: ");
		nombreCompleto = readFromConsole.nextLine();
		
		System.out.print("Introduce tu nombre de usuario: ");
		login = readFromConsole.nextLine();
		
		System.out.print("Introduce tu contraseña: ");
		contraseña = readFromConsole.nextLine();
		
		System.out.print("Repite la contraseña: ");
		comprobador = readFromConsole.nextLine();
		
		if (!contraseña.equals(comprobador)){
			System.out.println("Error, la primera contraseña no es igual a la segunda...");
		}else {
			System.out.println("Las contraseñas coinciden, Verificando validez...");
			
			System.out.print(nombreCompleto.toUpperCase() + ": ");
			if (contraseña.length()< 8) {
				System.out.print("La contraseña es demasiado corta (Mínimo 8 carácteres ). ");
			}
			
			if (contraseña.toLowerCase().contains(login.toLowerCase())) {
				System.out.print("La contraseña no puede contener el nombre de usuario. ");
			}
			
			if (contraseña.length()>= 8 && !contraseña.toLowerCase().contains(login.toLowerCase())) {
				System.out.print("Contraseña válida. Registro completado con éxito.");
			}
		}
		
		
	}

}
