package Correcto;
import java.util.ArrayList;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.io.File;
import java.io.FileReader;
public class Persitencia {

private static final String CARPETADATOS= "productos.csv";
	
	
	public static void guardar(ArrayList<Producto> ListaProductos){
		
		try(BufferedWriter  bw = new BufferedWriter(new FileWriter(CARPETADATOS))){
			for(Producto p: ListaProductos) {
				bw.write(p.toCSV());
				bw.newLine();
			}
			System.out.println("Datos guardados correctamente");
		} catch (IOException e) {
			System.out.println("Error al guardar datos" + e.getMessage());
		}
	}
			
				
	public static ArrayList<Producto> cargar(){
		
		ArrayList<Producto> lista = new ArrayList<>();
		File archivo= new File(CARPETADATOS);
		
		if(!archivo.exists()) {
			System.out.println("No existen datos previos. Creando nuevos datos");
			return lista;
		}
		
		try(BufferedReader br = new BufferedReader(new FileReader(CARPETADATOS))){
			String linea;
			while((linea = br.readLine()) != null) {
				if (linea.trim().isEmpty()) continue;
				String [] partes = linea.split(";");
				
				int id = Integer.parseInt(partes[0]);
				String nombre = partes[1];
				double precio = Double.parseDouble(partes[2]);
				int stock = Integer.parseInt(partes[3]);
				
				lista.add(new Producto (id, nombre, precio, stock));
			}
		}catch(IOException | NumberFormatException e) {
			System.out.println("Error a cargar los datos." + e.getMessage());
		}
			
		return lista;
			
	}
}
