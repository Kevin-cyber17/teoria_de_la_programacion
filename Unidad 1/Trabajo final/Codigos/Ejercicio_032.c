#include <stdio.h>
#include <math.h>
 
void main(){

const float  LIBRAS_KG = 0.453595 ; //Definicion de Constante
//Datos de entrada
float libras = 0.0; 
float Kg;
bool resultado;
float logkg = 0.0;

printf("Ingrese el peso " );
scanf("%f" , &libras);
//Proceso
Kg = (libras * LIBRAS_KG);
resultado = (Kg>0);
if (resultado > 0 ){
    logkg  = log10(Kg);
}
//Datos de Salida
printf (" Esta cantidad de libras es igual a %f \n " , Kg );
printf ("El peso en Kg es mayor (Kg>0:  %s \n " , resultado ? "Si" : "No" );
printf ("El resulatdo del logaritmo es %f \n " , logkg );
}