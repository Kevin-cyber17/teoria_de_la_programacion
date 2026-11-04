#include <stdio.h>
#include <math.h>
void main (){
    //Definicion de constantes
    const int PORCENTAJE = 100;
    const int FRECUENCIA = 12;
    //Datos de entrada
    float capital , tasa ;
    int anios;
    float monto_final , interes , minimo;
    printf("Ingrese el capital \n");
    scanf("%f" , &capital);
    printf("Ingrese la tasa de interes \n");
    scanf("%f" , &tasa);
    printf("Ingrese los anios \n");
    scanf("%d" , &anios);
    //Proceso
    if (capital > 0 && tasa > 0 && anios > 0){
        monto_final = capital * pow((1 + tasa / PORCENTAJE / FRECUENCIA) , (anios * FRECUENCIA));
        interes = (monto_final - capital);
        minimo = capital;
        if (tasa < minimo)minimo = tasa;
        if (anios < minimo)minimo = anios;
        if (monto_final < minimo) minimo = monto_final;
        if (interes < minimo) minimo = interes;
        //Datos de salida
        printf("El monto final : %f \n" , monto_final);
        printf("El interes es %f \n" , interes);
        printf("El valor minimo es %f \n" , minimo);
    }
    else{
        printf("Los valores son invalidos \n");
    }
}