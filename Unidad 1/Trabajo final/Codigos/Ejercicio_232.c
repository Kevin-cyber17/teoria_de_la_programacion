#include <stdio.h>
#include <math.h>
void main (){
    //Definicio de constante
    const float PI= 3.14159;
    const float FACTOR = 1.0/3.0;
    const float Exponente = 3;
    //Datos de entrada
    float radio , altura ; //real
    float volumen, cubo ; 
    
    printf("Ingrese un numero en radio \n");
    scanf("%f" , &radio);
    printf("Ingrese la altura \n ");
    scanf("%f" , &altura);
    //Proceso
    if (radio > 0 && altura > 0 ){
        volumen= (FACTOR * PI * radio * radio * altura);
        cubo= pow(volumen , Exponente);
        printf("El resultado elevado al cubo es %f \n" , cubo);
    }
    else  {
        printf("Los numero son invalidos \n");
    }
    //Datos de salida
    printf("El volumen del cono es %f \n" ,volumen);
}
