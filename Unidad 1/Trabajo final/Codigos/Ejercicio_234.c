#include <stdio.h>
void main (){
    const float tiempo = 3600;  //Definicion de constante
    //Datos de entrada
    float horas ; //real
    float segundos;//real
    float resultado; //real

    printf("Ingrese el tiempo de horas \n");
    scanf("%f" , &horas);
    //Proceso
    if(horas >= 0){
        segundos= horas * tiempo;
        resultado = segundos * segundos;
        printf("El resultado al cuadrado es %f \n" , resultado);
    }
    else{
        printf("El tiempo ingresado es invalido \n");
    }
    //Datos de salida
    printf("%f horas equivalen a %2f segundos \n" , horas , segundos);
    
}