#include <stdio.h>
#include <math.h>

void main () {
    int Exponete = 3; //Definicion de constante
    //Datos de entrada
    float arista ; //real
    float volumen; //real
    bool resultado; //boleano
    char *signo; //cadena de caracter

    printf ("Ingrese un numero : \n");
    scanf ("%f" , &arista );
    //Proceso 
    resultado = arista > 0 ;
    volumen = pow(arista ,Exponete);
    signo = (volumen > 0) ? "Positivo" :(volumen < 0 )? "Negativo": "Cero" ; 
    //Salida
    printf ("El volumen es %f \n " , volumen );
    printf ("El resultado es %s \n " , signo);
    printf (" La arista es valida (arista > 0 : %s\n " , resultado ? "Si" : "No" );   
}