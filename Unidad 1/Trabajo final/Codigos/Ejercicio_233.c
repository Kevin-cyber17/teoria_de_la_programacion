#include <stdio.h>
void main (){
    //Definicion de constantes
    const float LIMITE_INF = 2.5;
    const float LIMITE_SUP = 25;
    const float PI = 3.14159;
    //Datos de entrada
    float x , en_rango , producto ;//real

    printf("Ingrese un numero \n");
    scanf("%f" , &x);
    //Proceso
    en_rango = (x >= LIMITE_INF && x <= LIMITE_SUP);
    if (en_rango){
        printf("El numero esta dentro del rango \n");
    }
    else{
        printf("El numero esta  fuera del rango \n");
    }
    producto = x * PI ;
    //Datos de salida
    printf("El numero escogido es %f \n" , x );
    printf("El producto es %f \n" , producto);
}
