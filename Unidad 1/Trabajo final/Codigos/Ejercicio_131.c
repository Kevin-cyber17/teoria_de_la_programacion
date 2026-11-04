#include <stdio.h>
#include <math.h>
int main (){
    const int C =  2;
    const int Exponente =  4;
    //Datos de entrada
    float x , v , r ;
    float media_armonica , P ;
     
    printf ("Ingrese un numero \n");
    scanf("%f" , &x);
    printf ("Ingrese otro numero \n");
    scanf("%f" , &v);
    //Proceso
    if (r = (x > 0 ) && (v > 0)){
        media_armonica = (C/(1/x + 1/v));
        P = pow(media_armonica,Exponente);
    }
    else{
        media_armonica = 0;
        P = 0;
        printf("x y v son numeros invalidos \n");
    }
    printf("La media armonica es %f \n" , media_armonica);
    printf("El resultado de la potencia es %f \n" , P);
    return 0;
}