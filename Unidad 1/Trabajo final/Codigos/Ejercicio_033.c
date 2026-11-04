#include <stdio.h>
#include <math.h>

int main(){
    //Datos de entrada
    float z , w ; //reales
    float suma, resta , producto, cociente , Resto ; //reales
    bool W ; //boleano

    printf ("Ingrese un numero \n "); 
    scanf ("%f" , &z);
    printf ("Ingrese otro numero \n");
    scanf ("%f" , &w );
    //Proceso
    suma = z + w ; 
    resta = z - w ;
    producto = z * w ;
    //Si (w es diferente de 0 se puede divir y sacar el resuido sino es invalido)
    if ( W = (w !=0) ){     
        cociente = z/w ;
        Resto = fmodf (z,w) ;
        }else{
        cociente = 0;
        Resto = 0;
        }
     //Datos de salida
     printf ("La suma es %f \n" , suma );
     printf ("La resta es %f \n" , resta );
     printf ("El producto  es %f \n" , producto );
     printf ("El cociente es  %f \n" , cociente );
     printf ("El resto es %f \n" , Resto );
     printf ("Cumple w !=0  %s \n" , W ? "Si" : "No" );
     printf ("La operacion fue correctamente realizad");
    return 0;
}