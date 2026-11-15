#include <stdio.h>
int main (){
    //Definicion de constantes
    const float Nota_min = 60; 
    const float NT = 0.7;
    const float NL = 0.3;
//Datos de entrada
    float c1 , c2 , nl;
    float dato_val , nc, c3;

printf("Ingrese el primer certamen \n");
scanf("%f" , &c1);
printf("Ingrese el segundo certamen \n");
scanf("%f" , &c2);
printf("Ingrese la nota del laboratorio \n");
scanf("%f" , &nl);
//Proceso
dato_val=((c1>= 0 && c1 <= 100)&&(c2 >=0 && c2<= 100)&&(nl >= 0 && nl <= 100));
if(dato_val){
    nc = (Nota_min - nl * NL)/NT;
    c3 = 3 * nc - c1 - c2;
    printf("La nota calculada es  %f \n" , c3); //Datos de salida

if (c3 < 0 ){
    printf("Aprueba con las notas actuales \n");//Datos de salida
}
else if (c3 > 100 ){
    printf("No alcanza a aprobar \n");//Datos de salida
}
else {
    printf("Debe tener al menos  %f  en c3 para aprobar \n" , c3);//Datos de salida
}
}
else{
    printf("Los numeros son invalidos deben estar entre 0 a 100");//Datos de salida
}
return 0;
}
