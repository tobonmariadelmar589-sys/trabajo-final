# Predios Catastro – Antioquia
Aplicación de escritorio Java (Swing) para buscar y ordenar grandes listados de predios catastrales.

## Arquitectura MVC
```
src/main/java/com/catastro/
├── Main.java                    ← Punto de entrada
├── model/
│   ├── Predio.java              ← Entidad de dominio
│   └── ListaPredios.java        ← Modelo: Quicksort Hoare + Búsqueda Binaria
├── view/
│   └── VentanaPrincipal.java    ← Interfaz gráfica Swing
├── controller/
│   └── PredioController.java    ← Controlador (une Modelo y Vista)
└── util/
    └── CsvReader.java           ← Lector de archivos CSV
```

## Requisitos
- **Java JDK 11** o superior
- **Visual Studio Code** con la extensión **Extension Pack for Java** instalada

## Cómo compilar y ejecutar en VS Code

### Opción A – Teclas de tarea
1. Abrir la carpeta `predios-mvc` en VS Code (`Archivo > Abrir carpeta`).
2. Presionar `Ctrl + Shift + B` → seleccionar **Compilar**.
3. Presionar `Ctrl + Shift + P` → `Tasks: Run Test Task` → **Ejecutar**.

### Opción B – Terminal
```bash
# Desde la raíz del proyecto
mkdir -p out
javac -encoding UTF-8 -d out -sourcepath src/main/java src/main/java/com/catastro/Main.java src/main/java/com/catastro/model/Predio.java src/main/java/com/catastro/model/ListaPredios.java src/main/java/com/catastro/util/CsvReader.java src/main/java/com/catastro/controller/PredioController.java src/main/java/com/catastro/view/VentanaPrincipal.java
java -cp out com.catastro.Main
```

## Uso de la aplicación
1. **Cargar CSV** – Abre el archivo `predios.csv` (formato: `npn,municipio,direccion,ficha`).
2. **Ordenar** – Selecciona la columna en el combo y presiona *Ordenar* (usa **Quicksort Hoare**).
3. **Buscar** – Escribe un prefijo en el campo de búsqueda y presiona *Buscar* o **Enter**.  
   La búsqueda usa **algoritmo Binario** y soporta coincidencias parciales desde el inicio del texto.  
   Si la lista aún no está ordenada por esa columna, el sistema la ordena automáticamente antes de buscar.
4. La barra inferior muestra el **tiempo de ejecución** de cada operación.

## Algoritmos implementados
| Operación       | Algoritmo            | Característica principal                         |
|-----------------|----------------------|--------------------------------------------------|
| Ordenamiento    | Quicksort – Hoare    | Inmune a duplicados; O(n log n) promedio         |
| Búsqueda        | Búsqueda Binaria     | O(log n); expande el resultado para múltiples coincidencias |

## Formato del CSV de ejemplo
```
npn,municipio,direccion,ficha
05088010011060001003190101000112,BELLO,CR 43 N 25-35 PA 138,400118387
05079000100000000010037000000000,BARBOSA,S.N.,3007450
```
