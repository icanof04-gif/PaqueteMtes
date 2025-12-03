import java.util.Scanner;
public class paqueteria {
		static Scanner teclado = new Scanner(System.in);
		static Envio[] envios = new Envio[50];
		static Integer iEnvios = 0;
			public static void main(String[] args){

		Boolean repetirMenu = true;
		do{
		
		
		switch(verMenu()){
			case "1":
					registrarEnvio();
					break;
			case "2":
					break;
			case "X":
					break;
			case "X":
					break;
			default:
						System.out.println("Opcion desconocida");
					
		}
	
	}while(repetirMenu);
	teclado.close();
	System.out.println("Have a nice day, program finished");
}
	public static String verMenu(){
		System.out.println("APLICACION DE PAQUETEMETES");
		System.out.println("1. Registrar Envio");
		System.out.println("2. Ver Informe de Envio");
		System.out.println("X. Salir");
		System.out.print("Opcion: ");
		return teclado.nextLine();
	
	}
	public static void registrarEnvio(){
		
	while(true){
			try{
					System.out.println("Registro de Envio");
					System.out.print("\tNumero: ");
					String numero = teclado.nextLine();
		
					System.out.print("\tPrecio: ");
					Float precio = Float.valueOf(teclado.nextLine());
					Envio envio = new Envio();
					envio.numero = numero;
					envio.precio = precio;
					System.out.println("Registro OK");
		
		
		
		
		}	
		catch(Exception ex){
			System.out.println("Registro KO");
		}	
	}
  }
}