package Correcto;
import java.util.Scanner;
import java.util.ArrayList;
public class Examen {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		ArrayList<Producto> ListaProductos = Persitencia.cargar();
		int opcion = 0;
		
		do {
			System.out.println("1. Lista Productos");
			System.out.println("2. Añadir Productos");
			System.out.println("3. Actualizar Stock");
			System.out.println("4. Guardar y Salir");
			System.out.println("Elige una opcion: ");
			
			opcion = sc.nextInt();
			sc.nextLine();
			
			switch(opcion) {
			case 1: 
				for(Producto p: ListaProductos) {
					System.out.println(p.toString());
				}
			break;
			
			case 2:
				System.out.print("Ingresa el ID: ");
				int id = sc.nextInt();
				sc.nextLine();
				
				System.out.print("Ingresa el nombre: ");
				String nombre = sc.nextLine();
				
				System.out.print("Ingresa el precio: ");
				double precio = sc.nextDouble();
				
				System.out.print("Ingresa el stock: ");
				int stock = sc.nextInt();
				sc.nextLine();
				
				ListaProductos.add(new Producto(id, nombre, precio, stock));
				System.out.println("Producto añadido con exito.");
				break;
		
			case 3: System.out.print("ID del producto: ");
			int idBusca = sc.nextInt();
			System.out.print("Cantidad");
			int cantidad = sc.nextInt();
			sc.nextLine();
			
			for(Producto p : ListaProductos) {
				if(p.getID() == idBusca) {
					p.setStock(p.getStock() + cantidad);
					System.out.println("Stock actualizado");
				}
			}
			break;
			
			case 4: Persitencia.guardar(ListaProductos);
			System.out.println("Datos guardados. Adios");
			break;
			
			default:
				System.out.println("opcion no valida");
				break;

			}
		} while (opcion != 4);
		
		sc.close();
	}

}
