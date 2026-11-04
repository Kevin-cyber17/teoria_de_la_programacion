#include <stdio.h>

void main(){
    //Datos de entrada
    int z; //entero
    int valor_referencia = 0; //entero
    bool en_rango;  //booleano
    float porcentaje; //real

    printf("Ingrese un numero\n" );
    scanf("%d" , &z);
    printf("Ingrese un valor de referencia \n");
    scanf("%d" , &valor_referencia);
    //Proceso
    en_rango= (z>=1 && z<=100);
    if(en_rango){
        printf("El numero esta dentro del rango \n");
    }
    else{
        printf("El numero esta fuera del rango \n");
    }
    porcentaje = (z*valor_referencia/100.0);
    //Datos de salida
    printf("El numero elegido es %d \n", z );
    printf("El porcentaje es %f \n" , porcentaje);
}