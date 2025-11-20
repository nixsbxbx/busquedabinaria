package BUSQUEDABINARIA;

import java.io.*;
import java.util.*;

public class BusquedaBinaria {

    private BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

    // Leer archivo y regresar lista de enteros
    public List<Integer> fileToList(String fileName) {
        List<Integer> datos = new ArrayList<>();
        File file;
        FileReader reader;
        BufferedReader buffer;
        String linea;

        try {
            file = new File("C:\\archivos\\" + fileName);
            reader = new FileReader(file);
            buffer = new BufferedReader(reader);

            // PRIMERA LÍNEA → números ordenados
            if ((linea = buffer.readLine()) != null) {
                String[] partes = linea.trim().split("\\s+");
                for (String p : partes) {
                    datos.add(Integer.parseInt(p));
                }
            }

            reader.close();

        } catch (Exception e) {
            System.out.println("Error al leer archivo: " + e.toString());
        }

        return datos;
    }

    // Leer el valor a buscar
    public int fileToSearchValue(String fileName) {
        File file;
        FileReader reader;
        BufferedReader buffer;
        String linea;
        int valor = 0;

        try {
            file = new File("C:\\archivos\\" + fileName);
            reader = new FileReader(file);
            buffer = new BufferedReader(reader);

            buffer.readLine();  // ignorar la primera línea

            // SEGUNDA LÍNEA → valor a buscar
            if ((linea = buffer.readLine()) != null) {
                valor = Integer.parseInt(linea.trim());
            }

            reader.close();

        } catch (Exception e) {
            System.out.println("Error al leer valor a buscar: " + e.toString());
        }

        return valor;
    }

    // Guardar resultado
    public void writeResultToFile(String fileName, int posicion, int valor) {
        FileWriter file;
        PrintWriter writer;

        try {
            file = new FileWriter("C:\\archivos\\" + fileName);
            writer = new PrintWriter(file);

            if (posicion == -1) {
                writer.println("El valor " + valor + " NO se encuentra en la lista.");
            } else {
                writer.println("El valor " + valor + " se encuentra en la posición: " + posicion);
            }

            writer.close();
        } catch (Exception e) {
            System.out.println("Error al crear archivo: " + e.toString());
        }
    }

    // Búsqueda Binaria
    public int busquedaBinaria(int[] arr, int valor) {
        int inicio = 0, fin = arr.length - 1;

        while (inicio <= fin) {
            int medio = (inicio + fin) / 2;

            if (arr[medio] == valor) {
                return medio;
            }
            if (arr[medio] < valor) {
                inicio = medio + 1;
            } else {
                fin = medio - 1;
            }
        }

        return -1;
    }

    // Proceso principal
    public void procesarArchivo() {
        try {
            System.out.print("Nombre del archivo de entrada: ");
            String entrada = br.readLine();

            System.out.print("Nombre del archivo de salida: ");
            String salida = br.readLine();

            // Leer lista de números ordenados
            List<Integer> lista = fileToList(entrada);
            int[] arreglo = lista.stream().mapToInt(i -> i).toArray();

            // Leer valor a buscar
            int valorBuscado = fileToSearchValue(entrada);

            // Ejecutar búsqueda
            int resultado = busquedaBinaria(arreglo, valorBuscado);

            // Guardar salida
            writeResultToFile(salida, resultado, valorBuscado);

            System.out.println("Búsqueda completada. Archivo guardado como: " + salida);

        } catch (IOException e) {
            System.out.println("Error al leer datos del usuario: " + e.toString());
        }
    }

    public static void main(String[] args) {
        BusquedaBinaria app = new BusquedaBinaria();
        app.procesarArchivo();
    }
}
