#include <stdio.h>
 int main () {
    const float PI =3.14159; //Definicion de constante
    const float FACTOR =180.0; //Definicion de constante
    //datos de entrada
    float grados , radianes , promedio , d = 0.0; //datos reales
    
    printf("Ingrese un numero \n");
    scanf("%f" , &grados);
    //Proceso
    radianes = (grados * PI/FACTOR);
    if (radianes >=0){
        promedio = (grados + radianes)/2;
        d = radianes - promedio;
        printf("El resultado de radianes es positivo \n ");
    }
    else {
       promedio = (grados + radianes)/2;
        d = radianes - promedio;
        printf ("El resultado de radianes es negativo \n");
    }
    //Datos de salida
    printf("La cantidad de grados equivalen a %f radianes \n" , radianes);
    printf ("El promedio es %f \n" , promedio);
    printf("La diferencia es de %f \n" , d);
    return 0;
}