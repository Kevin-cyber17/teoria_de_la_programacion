#include <stdio.h>
#include <math.h>

int main(){
    const int C = 100;
    //Datos de entrada
    float cuenta , propina ;
    float monto_propina , total_pagar;
    bool resultado;

    printf ("Ingrese la cuenta ");
    scanf ("%f" , &cuenta);
    printf ("Ingrese la propina ");
    scanf ("%f" , &propina);
    //Proceso
    if (resultado =  (propina >= 0)&& (propina <= 30)){
        monto_propina = (cuenta * propina) / C;
         total_pagar = cuenta + monto_propina ;
        printf ("El resultado es  %s \n " , fmod(total_pagar, 1) != 0 ? "No aplica" : (int)total_pagar % 2 == 0 ? "Par" : "Impar");
    }
    else{
        monto_propina= 0;
        total_pagar =0;
      printf("La propina es invalida \n");
      printf("El resultado es invalido \n");
    }
    //Datos de salida
    printf ("El monto es %f \n " , monto_propina ) ;
    printf ("El total a pagar es %f \n " , total_pagar);
    printf("La propina es valida %s \n " , resultado ? "Si" : "No" );
    return 0;
 
}