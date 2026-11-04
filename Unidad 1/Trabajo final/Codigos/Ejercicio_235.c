#include <stdio.h>
#include <math.h>
void main (){
    //Definicion de constantes
    const float UMBRAL_MAYOREO = 10;
    const float DESCUENTO = 0.10;
    //Datos de entrada
    float cantidad , precio , T ;
    float descuento_aplicado , total_pagar, subtotal , diferencia_abs ;
    printf("Ingrese la cantida \n");
    scanf("%f" , &cantidad);
    printf("Ingrese el precio \n");
    scanf("%f" , &precio);
    //Proceso
    if (T =(cantidad > 0) && (precio > 0)){
        subtotal = cantidad * precio;
    }
    else{
        printf("Los numeros son invalidos\n");
    }
    if (cantidad >= UMBRAL_MAYOREO){
        descuento_aplicado = (cantidad * precio * DESCUENTO);
        total_pagar = (subtotal - descuento_aplicado );
    }
    else{
        total_pagar = subtotal;
        printf("No se aplica descuento \n");
    }
    diferencia_abs= fabs(subtotal-total_pagar);
    //Datos de salida
    printf("El subtotal es de %f \n" , subtotal);
    printf("El total a pagar es de %f \n" , total_pagar);
    printf("La diferencia absoluta es %f \n" , diferencia_abs);
}
