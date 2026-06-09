package com.catastro.model;

import java.util.ArrayList;
import java.util.List;


public class ListaPredios {

    private List<Predio> predios;

    public ListaPredios() {
        this.predios = new ArrayList<>();
    }


    public void agregar(Predio p) {
        predios.add(p);
    }

    public List<Predio> getPredios() {
        return predios;
    }

    public int getTamano() {
        return predios.size();
    }

    public void limpiar() {
        predios.clear();
    }

    public long ordenar(int columna) {
        long inicio = System.currentTimeMillis();
        quicksortHoare(0, predios.size() - 1, columna);
        return System.currentTimeMillis() - inicio;
    }

    private void quicksortHoare(int low, int high, int col) {
        if (low < high) {
            int pivotIndex = particionHoare(low, high, col);
            quicksortHoare(low, pivotIndex, col);
            quicksortHoare(pivotIndex + 1, high, col);
        }
    }

   
    private int particionHoare(int low, int high, int col) {
        // Pivote: elemento del centro para mayor robustez
        String pivot = predios.get(low + (high - low) / 2).getCampo(col);
        int i = low - 1;
        int j = high + 1;

        while (true) {
            do { i++; } while (predios.get(i).getCampo(col).compareTo(pivot) < 0);
            do { j--; } while (predios.get(j).getCampo(col).compareTo(pivot) > 0);
            if (i >= j) return j;
            intercambiar(i, j);
        }
    }

    private void intercambiar(int a, int b) {
        Predio tmp = predios.get(a);
        predios.set(a, predios.get(b));
        predios.set(b, tmp);
    }

    public ResultadoBusqueda buscarBinario(String texto, int columna) {
        long inicio = System.currentTimeMillis();

        String textoBuscar = texto.trim().toLowerCase();
        List<Predio> encontrados = new ArrayList<>();

        if (predios.isEmpty() || textoBuscar.isEmpty()) {
            return new ResultadoBusqueda(encontrados, 0);
        }

        int pos = binSearchPrimera(textoBuscar, columna);

        if (pos >= 0) {
            int izq = pos;
            while (izq > 0 && predios.get(izq - 1).getCampo(columna)
                    .toLowerCase().startsWith(textoBuscar)) {
                izq--;
            }
            int der = pos;
            while (der < predios.size() - 1 && predios.get(der + 1).getCampo(columna)
                    .toLowerCase().startsWith(textoBuscar)) {
                der++;
            }
            for (int k = izq; k <= der; k++) {
                encontrados.add(predios.get(k));
            }
        }

        long tiempo = System.currentTimeMillis() - inicio;
        return new ResultadoBusqueda(encontrados, tiempo);
    }

 
    private int binSearchPrimera(String prefijo, int col) {
        int lo = 0, hi = predios.size() - 1;
        while (lo <= hi) {
            int mid = lo + (hi - lo) / 2;
            String val = predios.get(mid).getCampo(col).toLowerCase();
            if (val.startsWith(prefijo)) {
                return mid;
            } else if (val.compareTo(prefijo) < 0) {
                lo = mid + 1;
            } else {
                hi = mid - 1;
            }
        }
        return -1;
    }


    public static class ResultadoBusqueda {
        private final List<Predio> predios;
        private final long tiempoMs;

        public ResultadoBusqueda(List<Predio> predios, long tiempoMs) {
            this.predios = predios;
            this.tiempoMs = tiempoMs;
        }

        public List<Predio> getPredios() { return predios; }
        public long getTiempoMs()        { return tiempoMs; }
    }
}
