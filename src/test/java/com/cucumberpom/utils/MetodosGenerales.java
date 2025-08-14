package com.cucumberpom.utils;

import java.io.*;
import java.util.*;

import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.interactions.Actions;

public class MetodosGenerales {

	// Método estático que recibe la ruta de un archivo Excel, busca la primera fila con estado "Disponible" y la marca como usada.
	public static Map<String, String> obtenerRegistroDisponibleYMarcarUsado(String rutaArchivo) {

	    // Mapa donde se almacenará la información de la fila encontrada (clave = nombre de columna, valor = valor de la celda).
	    Map<String, String> filaLeida = new HashMap<>();

	    try (
	        // Abre el archivo Excel indicado en 'rutaArchivo'.
	        FileInputStream fis = new FileInputStream(rutaArchivo);
	        // Crea un objeto Workbook para leer archivos Excel (.xlsx).
	        Workbook workbook = new XSSFWorkbook(fis)
	    ) {

	        // Obtiene la primera hoja del archivo Excel.
	        Sheet sheet = workbook.getSheetAt(0);

	        // Lee la primera fila, que corresponde al encabezado con los nombres de las columnas.
	        Row encabezado = sheet.getRow(0);

	        // Busca el índice de la columna llamada "Estado".
	        int colEstado = obtenerIndiceColumna(encabezado, "Estado");

	        // Si no encuentra la columna "Estado", muestra error y retorna el mapa vacío.
	        if (colEstado == -1) {
	            System.err.println("No se encontró la columna 'Estado'");
	            return filaLeida;
	        }

	        // Recorre todas las filas empezando desde la segunda (índice 1), porque la primera es el encabezado.
	        for (int i = 1; i <= sheet.getLastRowNum(); i++) {
	            Row fila = sheet.getRow(i);
	            if (fila == null) continue; // Si la fila es nula (vacía), pasa a la siguiente.  //si hay dato no sigue como es el caso.

	            // Obtiene la celda correspondiente a la columna "Estado".
	            Cell estadoCell = fila.getCell(colEstado);
	            if (estadoCell == null) continue; // Si la celda es nula, sigue con la siguiente fila. //si hay dato se queda aqui

	            // Se asegura de que el valor de la celda se lea como texto.
	            estadoCell.setCellType(CellType.STRING);
	            String estado = estadoCell.getStringCellValue().trim(); // Obtiene el estado limpio de espacios.

	            // Si el estado es "Disponible" (ignorando mayúsculas o minúsculas):
	            if ("Disponible".equalsIgnoreCase(estado)) {

	                // Lee todos los valores de la fila y los guarda en el mapa junto con su nombre de columna.
	                for (int j = 0; j < encabezado.getLastCellNum(); j++) {
	                    String clave = encabezado.getCell(j).getStringCellValue().trim();
	                    Cell valorCell = fila.getCell(j);
	                    if (valorCell == null) continue; // Si la celda está vacía, la omite.

	                    valorCell.setCellType(CellType.STRING);
	                    String valor = valorCell.getStringCellValue().trim();
	                    filaLeida.put(clave, valor);
	                }

	                // Aquí se podría marcar la fila como "Usado" si se modificara la celda "Estado" y se guardara el archivo.
	                // Ejemplo: estadoCell.setCellValue("Usado");
	                
	                break; // Sale del ciclo porque ya encontró la primera fila disponible.
	            }
	        }

	    } catch (Exception e) {
	        e.printStackTrace(); // Muestra cualquier error que ocurra al leer el archivo.
	    }

	    // Retorna el mapa con los datos de la fila encontrada, o vacío si no se encontró ninguna fila disponible.
	    return filaLeida;
	}


	    private static int obtenerIndiceColumna(Row encabezado, String nombreColumna) {
	        for (int i = 0; i < encabezado.getLastCellNum(); i++) {
	            Cell cell = encabezado.getCell(i);
	            if (cell != null && cell.getStringCellValue().trim().equalsIgnoreCase(nombreColumna)) {
	                return i;
	            }
	        }
	        return -1;
	    }
    
    //ESTE METODO BUSCA EL PRIMERO REGISTRO CON ESTADO DISPONIBLE EN EXCEL Y LO PONE EN ESTADO USADO (ESCRIBE)
    
    public static void marcarPrimerDisponibleComoUsado(String rutaArchivo) {
        try (FileInputStream fis = new FileInputStream(new File(rutaArchivo));
             Workbook workbook = new XSSFWorkbook(fis)) {

            Sheet sheet = workbook.getSheetAt(0);
            Row encabezado = sheet.getRow(0);
            int colEstado = -1;

            // Buscar la columna Estado
            for (int i = 0; i < encabezado.getLastCellNum(); i++) {
                Cell cell = encabezado.getCell(i);
                if (cell != null && cell.getStringCellValue().trim().equalsIgnoreCase("Estado")) {
                    colEstado = i;
                    break;
                }
            }

            if (colEstado == -1) return;

            // Buscar la primera fila con Estado = Disponible
            for (int i = 1; i <= sheet.getLastRowNum(); i++) {
                Row fila = sheet.getRow(i);
                if (fila == null) continue;

                Cell estadoCell = fila.getCell(colEstado);
                if (estadoCell == null) continue;

                estadoCell.setCellType(CellType.STRING);
                String estado = estadoCell.getStringCellValue().trim();

                if ("Disponible".equalsIgnoreCase(estado)) {
                    estadoCell.setCellValue("Usado");

                    try (FileOutputStream fos = new FileOutputStream(new File(rutaArchivo))) {
                        workbook.write(fos);
                    }
                    break;
                }
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    
    public static void recorrerComos(WebDriver driver, int numeroUbicacion)
    {
    	 Actions actions = new Actions(driver);
	        for (int i = 0; i < numeroUbicacion; i++) {
	            actions.sendKeys(Keys.ARROW_DOWN).perform();
	            //Thread.sleep(300); // breve pausa para que la animación visual se complete
	        }
	        actions.sendKeys(Keys.ENTER).perform();
    }

}
