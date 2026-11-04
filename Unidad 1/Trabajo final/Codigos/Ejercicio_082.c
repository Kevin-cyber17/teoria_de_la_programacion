#include <stdio.h>
#include <string.h>
#include <ctype.h>
#include <stdbool.h>
//Decalara las variables
#define MAX_LONGITUD 50
//Asegura que el formato este limpio y seguro luego convertir a minusculas y finalmente si es diferente de al caracter que se escribe y transforma 
#define DIFIERE(a, b) (tolower((unsigned char)(a)) != tolower((unsigned char)(b)))
int main() {
    //Datos de entrada
    char texto[100] = "";
    int longitud = 0, mitad = 0, diferencias = 0, minimo = 0;
    bool es_palindromo = true;
    bool datos_validos = false;

    printf("Ingrese una palabra (maximo %d caracteres, sin espacios): ", MAX_LONGITUD);
    scanf("%99s", texto);
    longitud = strlen(texto);
    //Proceso
    datos_validos = (longitud > 0) && (longitud <= MAX_LONGITUD);
    if (datos_validos) {
        mitad = longitud / 2;
        // Comparacion de cada par (caracter[i] != caracter[longitud - 1 - i])
        if (longitud > 1  && DIFIERE(texto[0],  texto[longitud - 1]))  { es_palindromo = false; diferencias++; }
        if (longitud > 3  && DIFIERE(texto[1],  texto[longitud - 2]))  { es_palindromo = false; diferencias++; }
        if (longitud > 5  && DIFIERE(texto[2],  texto[longitud - 3]))  { es_palindromo = false; diferencias++; }
        if (longitud > 7  && DIFIERE(texto[3],  texto[longitud - 4]))  { es_palindromo = false; diferencias++; }
        if (longitud > 9  && DIFIERE(texto[4],  texto[longitud - 5]))  { es_palindromo = false; diferencias++; }
        if (longitud > 11 && DIFIERE(texto[5],  texto[longitud - 6]))  { es_palindromo = false; diferencias++; }
        if (longitud > 13 && DIFIERE(texto[6],  texto[longitud - 7]))  { es_palindromo = false; diferencias++; }
        if (longitud > 15 && DIFIERE(texto[7],  texto[longitud - 8]))  { es_palindromo = false; diferencias++; }
        if (longitud > 17 && DIFIERE(texto[8],  texto[longitud - 9]))  { es_palindromo = false; diferencias++; }
        if (longitud > 19 && DIFIERE(texto[9],  texto[longitud - 10])) { es_palindromo = false; diferencias++; }
        if (longitud > 21 && DIFIERE(texto[10], texto[longitud - 11])) { es_palindromo = false; diferencias++; }
        if (longitud > 23 && DIFIERE(texto[11], texto[longitud - 12])) { es_palindromo = false; diferencias++; }
        if (longitud > 25 && DIFIERE(texto[12], texto[longitud - 13])) { es_palindromo = false; diferencias++; }
        if (longitud > 27 && DIFIERE(texto[13], texto[longitud - 14])) { es_palindromo = false; diferencias++; }
        if (longitud > 29 && DIFIERE(texto[14], texto[longitud - 15])) { es_palindromo = false; diferencias++; }
        if (longitud > 31 && DIFIERE(texto[15], texto[longitud - 16])) { es_palindromo = false; diferencias++; }
        if (longitud > 33 && DIFIERE(texto[16], texto[longitud - 17])) { es_palindromo = false; diferencias++; }
        if (longitud > 35 && DIFIERE(texto[17], texto[longitud - 18])) { es_palindromo = false; diferencias++; }
        if (longitud > 37 && DIFIERE(texto[18], texto[longitud - 19])) { es_palindromo = false; diferencias++; }
        if (longitud > 39 && DIFIERE(texto[19], texto[longitud - 20])) { es_palindromo = false; diferencias++; }
        if (longitud > 41 && DIFIERE(texto[20], texto[longitud - 21])) { es_palindromo = false; diferencias++; }
        if (longitud > 43 && DIFIERE(texto[21], texto[longitud - 22])) { es_palindromo = false; diferencias++; }
        if (longitud > 45 && DIFIERE(texto[22], texto[longitud - 23])) { es_palindromo = false; diferencias++; }
        if (longitud > 47 && DIFIERE(texto[23], texto[longitud - 24])) { es_palindromo = false; diferencias++; }
        if (longitud > 49 && DIFIERE(texto[24], texto[longitud - 25])) { es_palindromo = false; diferencias++; }
        minimo = longitud;
        if (mitad < minimo) minimo = mitad;
        if (diferencias < minimo) minimo = diferencias;
        //Datos de salida
        printf("La cadena %s es palindromo\n", es_palindromo ? "SI" : "NO");
        printf("Valor minimo de las variables: %d\n", minimo);
    } else {
        printf("Error: el texto no puede estar vacio ni superar %d caracteres\n", MAX_LONGITUD);
    }
    printf("Operacion finalizada correctamente\n");
    return 0;
}