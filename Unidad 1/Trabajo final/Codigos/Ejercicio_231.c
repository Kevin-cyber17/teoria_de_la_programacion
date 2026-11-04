#include <stdio.h>
void main (){
    //Datos de entrada
    int c , contador_operaciones = 0;
    bool es_negativo_par;
    float bono;
    printf("Ingrese un numero \n");
    scanf("%d" , &c);
    //Proceso
    es_negativo_par = (c < 0) && (c % 2 == 0);
    contador_operaciones++;
    bono = es_negativo_par * 1.5;
    contador_operaciones++;
    //Datos de salida
    printf("El numero %d %s  es negativo y par \n" , c , es_negativo_par ? "Si" : "No");
    printf("El bono es %f \n" , bono);
    printf("Operaciones realizadas %d \n", contador_operaciones);
}