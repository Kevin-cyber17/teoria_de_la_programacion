#include <stdio.h>
void main(){
    //Datos de esntrada
    int anio ; //entero
    int A4 , A100 , A400, es_bisiesto, minimo;
    
    printf("Ingrese un numero de anio \n");
    scanf("%d" , &anio);
    //Proceso
    if (anio > 0 ){
        A4 = anio % 4 ;
        A100 = anio % 100;
        A400 = anio % 400;
        es_bisiesto = (A4 == 0)&&(A100 !=0 || A400 == 400);
        minimo = anio;
        if(A4 < minimo) minimo = A4;
        if(A100 < minimo) minimo = A100;
        if (A400 < minimo) minimo = A400;
        //Datos de salida
        printf("El anio %d %s es bisiesto \n" , anio , es_bisiesto ? "Si" : "No" );
        printf("El valor minimo de las variables es %d \n" , minimo);
    }
    else{
        printf("Los numero de anio son invalidos \n");
    }
}