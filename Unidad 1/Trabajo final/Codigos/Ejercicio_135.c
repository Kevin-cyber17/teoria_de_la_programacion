#include <stdio.h>

void main (){
    //Definicion de constantes
    const float PI = 3.14159;
    const float C = 2;  //EScogi este numero de constante para dividir con el resultado y demostrar que un giro a media velocidad
    //Datos de entrada
    int rev; //entero
    float seg;//real
    float vel_ang; 
    float resultado; 

    printf("Ingrese el numero de revoluciones \n" , rev);
    scanf("%d" , &rev);
    printf("Ingrese el numero de tiempo \n" , seg);
    scanf("%f" , &seg);
    //Proceso
    if (seg > 0 ){
        vel_ang= ((rev * 2 * PI)/seg);
        resultado = (vel_ang/C);
        printf("El numero de tiempo es valido \n");
    }
    else{
        vel_ang=0;
        resultado=0;
        printf("El numero de tiempo es invalido \n");
    }
    //Datos de salida
    printf("La velocidad angular es %f rand/s \n" , vel_ang);
    printf("El resultado dividido es %f \n" , resultado);
}