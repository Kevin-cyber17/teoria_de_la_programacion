#include <stdio.h>
#include <math.h>

void main (){
    //Datos de entrada
    int bytes;
    float kb;
    float resultado;

    printf("Ingrese el tamano en bytes \n");
    scanf("%d" , &bytes);
    //Proceso
    if(bytes>=0){
        kb = bytes/1024.0;
        resultado= round(kb*100)/100;
        printf("El numero es valido \n");
    }
    else{
         kb = 0.0;
        resultado= 0.0;
        printf("El numero es invalido \n");
    }
    //Datos de salida
    printf("%d bytes equivalen a %f KB \n",bytes , kb);
    printf("El numero redondeado es de %f \n" , resultado);
}