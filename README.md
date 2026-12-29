# Teoría de la programación

Mi repositorio de la asignatura de Teoría de la Programación contiene todos los APE (actividades de aprendizaje práctico-experimental) trabajados en las unidades 1 y 2 además del trabajo final de la unidad 1.

Cada carpeta APE incluye además su informe en PDF con el enunciado y el análisis.

- Autor: Kevin Díaz
- Carrera: Computación
- Ingeniero: José Guamán
- Ciclo: 1er ciclo

## Estructura del repositorio

```
teoría_de_la_programación/
├── Unidad 1/
│   ├── APE 1/
│   ├── APE 2 , 3/
│   ├── APE 4/
│   ├── APE 5/
│   └── Trabajo final/
├── Unidad 2/
│   ├── APE 06/
│   ├── APE 07/
│   ├── APE 08/
│   ├── APE 09/
│   └── APE 10/
├── .gitignore
├── LICENCIA
└── README.md
```

## Contenido

### Unidad 1

| Carpeta | Descripción | Lenguaje de programación |
|---|---|---|
| APE 1 | Comprender la lógica de estructuras secuenciales mediante la lógica de algoritmos | Ninguno / aplicación (Blockly Games) |
| APE 2, 3 | Creación de algoritmos en diagramas de flujo y pseudocódigo y la ejecución del algoritmo en el programa | C |
| APE 4 | Elementos para la instalación de un lenguaje y verificación del funcionamiento con la ejecución del programa "Hola mundo" | Node.js / Java / Python |
| APE 5 | Resolver un problema de calificación de notas y verificar la lógica del programa mediante las pruebas de escritorio | C |
| Trabajo final | Desarrollo de algoritmos mediante diagramas de flujo, pseudocódigo y ejecutar cada programa además de verificar la lógica del programa con pruebas de escritorio | C |

### Unidad 2

| Carpeta | Descripción | Lenguaje de programación |
|---|---|---|
| APE 06 | Pasar un algoritmo del lenguaje de C a Java donde el algoritmo sea de analizar y clasificar información | Java |
| APE 07 | Resolver el algoritmo sobre cálculo de la nota final | Java |
| APE 08 | Pseudocódigo de un sistema de coordenadas mediante estructuras repetitivas | Ninguno |
| APE 09 | Ejecución del programa del sistema de coordenadas | Java |
| APE 10 | Resolución del algoritmo de una cafetería usando diagrama de flujo y ejecutar el programa usando estructuras repetitivas | Java |

## Requisitos

- Java: JDK 17 o superior (`java -version` para comprobarlo).
- C: compilador GCC (`gcc --version`).
- Python: versión 3 o superior (`python --version` para comprobarlo).
- Node.js: versión reciente (`node --version` para comprobarlo).
- Editor recomendado: Visual Studio Code.

## Ejecución de programas

### Programas en C

```bash
cd "Unidad 1/APE 5"
gcc Notas.c -o notas
notas.exe
```

### Programas en Java

```bash
cd "Unidad 2/APE 07"
javac Nota_final.java
java Nota_final
```

En los demás APE se hace igual, cambiando la carpeta y el nombre del archivo.

El APE 4 encontrarás las pruebas de Hola mundo en Node.js, Java y Python.