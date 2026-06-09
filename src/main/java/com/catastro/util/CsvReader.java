package com.catastro.util;

import com.catastro.model.ListaPredios;
import com.catastro.model.Predio;

import java.io.*;
import java.nio.charset.StandardCharsets;


public class CsvReader {

    private CsvReader() { /* utilidad estática */ }


    public static long cargar(String ruta, ListaPredios lista) throws IOException {
        long inicio = System.currentTimeMillis();
        lista.limpiar();

        try (BufferedReader br = new BufferedReader(
                new InputStreamReader(new FileInputStream(ruta), StandardCharsets.UTF_8))) {

            String linea = br.readLine(); // saltar cabecera
            if (linea == null) return 0;

            while ((linea = br.readLine()) != null) {
                linea = linea.trim();
                if (linea.isEmpty()) continue;

               
                String[] partes = linea.split(",", 4);
                if (partes.length < 4) continue;

                lista.agregar(new Predio(
                        partes[0].trim(),
                        partes[1].trim(),
                        partes[2].trim(),
                        partes[3].trim()
                ));
            }
        }

        return System.currentTimeMillis() - inicio;
    }
}
