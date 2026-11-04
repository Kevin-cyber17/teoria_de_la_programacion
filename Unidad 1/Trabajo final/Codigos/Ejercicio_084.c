#include <stdio.h>
#include <string.h>
// Definicion de constantes
#define METRO_KM 0.001
#define METRO_MILLA 0.000621371
#define METRO_PIE 3.28084
#define METRO_YARDA 1.09361
void main() {
    // Datos de entrada
    char origen[20] = "", destino[20] = "";
    float valor , factor_origen , factor_destino ;
    float valor_metros , resultado, minimo ;
    bool origen_valido = false, destino_valido = false, datos_validos = false;

    printf("Ingrese el valor: ");
    scanf("%f", &valor);
    printf("Ingrese la unidad de origen (metros, kilometros, millas, pies, yardas): ");
    scanf("%19s", origen);
    printf("Ingrese la unidad de destino (metros, kilometros, millas, pies, yardas): ");
    scanf("%19s", destino);
    //Proceso
    origen_valido = ((strcmp(origen, "metros") == 0) || (strcmp(origen, "kilometros") == 0) ||
                     (strcmp(origen, "millas") == 0) || (strcmp(origen, "pies") == 0) ||
                     (strcmp(origen, "yardas") == 0));
    destino_valido = ((strcmp(destino, "metros") == 0) || (strcmp(destino, "kilometros") == 0) ||
                      (strcmp(destino, "millas") == 0) || (strcmp(destino, "pies") == 0) ||
                      (strcmp(destino, "yardas") == 0));
    datos_validos = (origen_valido && destino_valido);

    if (datos_validos) {
        if (strcmp(origen, "metros") == 0)          factor_origen = 1.0;
        else if (strcmp(origen, "kilometros") == 0) factor_origen = METRO_KM;
        else if (strcmp(origen, "millas") == 0)     factor_origen = METRO_MILLA;
        else if (strcmp(origen, "pies") == 0)       factor_origen = METRO_PIE;
        else if (strcmp(origen, "yardas") == 0)     factor_origen = METRO_YARDA;

        if (strcmp(destino, "metros") == 0)          factor_destino = 1.0;
        else if (strcmp(destino, "kilometros") == 0) factor_destino = METRO_KM;
        else if (strcmp(destino, "millas") == 0)     factor_destino = METRO_MILLA;
        else if (strcmp(destino, "pies") == 0)       factor_destino = METRO_PIE;
        else if (strcmp(destino, "yardas") == 0)     factor_destino = METRO_YARDA;

        valor_metros = valor / factor_origen;
        resultado = valor_metros * factor_destino;

        minimo = valor;
        if (factor_origen < minimo) minimo = factor_origen;
        if (factor_destino < minimo) minimo = factor_destino;
        if (valor_metros < minimo) minimo = valor_metros;
        if (resultado < minimo) minimo = resultado;
        //Datos de salida
        printf("%.4f %s equivalen a %.4f %s\n", valor, origen, resultado, destino);
        printf("Valor minimo de las variables: %g\n", minimo);
    } else {
        printf("Error: unidad no valida (use metros, kilometros, millas, pies o yardas)\n");
    }
    printf("===== RESUMEN DE DATOS INGRESADOS =====\n");
    printf("Valor: %.4f\n", valor);
    printf("Unidad de origen: %s\n", origen);
    printf("Unidad de destino: %s\n", destino);
}