#include <stdio.h>
//Definicion de constantes
#define PORCENTAJE 100
#define MIN_APROBADO 7.0
void main (){
    //Datos de entrada
    float n1 , n2 , n3 ,n4 ,n5 , p1 , p2 , p3 ,p4 ,p5 ;
    float suma_p ,  promedio_pon , minimo;
    int contador_operaciones= 0;
    printf("Igrese la primera nota \n"); scanf("%f" , &n1);
    printf("Igrese la segunda nota \n"); scanf("%f" , &n2);
    printf("Igrese la tercera nota \n"); scanf("%f" , &n3);
    printf("Igrese la cuarta nota \n");  scanf("%f" , &n4);
    printf("Igrese la quinta nota \n"); scanf("%f" , &n5);
    printf("Igrese el primer porcentaje \n");  scanf("%f" , &p1);
    printf("Igrese el segundo porcentaje \n"); scanf("%f" , &p2);
    printf("Igrese el tercer porcentaje \n");  scanf("%f" , &p3);
    printf("Igrese el cuarto porcentaje \n"); scanf("%f" , &p4);
    printf("Igrese el quinto porcentaje \n");  scanf("%f" , &p5);
    //Proceso
    suma_p = p1 + p2 + p3 + p4 + p5; // Agregue esta variable para que los porcentajes den en total 100 y el promedio de un resultado correcto
    contador_operaciones++;
    //Las notas solo pueden ser min de 0 hasta max 10
    if (n1 >= 0 && n1 <=10 && n2 >= 0 && n2 <=10 && n3 >= 0 && n3 <=10 && n4 >= 0 && n4 <=10 && n5 >= 10 && suma_p == PORCENTAJE){
    promedio_pon = ((n1 * p1 + n2 * p2 + n3 * p3 + n4 * p4 + n5 * p5)/ PORCENTAJE);
    contador_operaciones++;
    if (n1 >= MIN_APROBADO && n2 >= MIN_APROBADO && n3 >= MIN_APROBADO && n4 >= MIN_APROBADO && n5 >= MIN_APROBADO){
        printf("Aprueba en todas las notas\n");
    }
    else{
        printf("No aprueba en todas la notas\n");
    }
    minimo = n1;//Cacular el minimo de todas las variables
    if(n2 < minimo) minimo = n2;
    if(n3 < minimo) minimo = n3;
    if(n4 < minimo) minimo = n4;
    if(n5 < minimo) minimo = n5;
    if(p1 < minimo) minimo = p1;
    if(p2 < minimo) minimo = p2;
    if(p3 < minimo) minimo = p3;
    if(p4 < minimo) minimo = p4;
    if(p5 < minimo) minimo = p5;
    if(suma_p < minimo) minimo = suma_p;
    if(promedio_pon < minimo) minimo = promedio_pon;
    contador_operaciones++;
    //Datos de salida
    printf("El promedio ponderado es de %f \n" , promedio_pon);
    printf("El valor minimo es %f \n" , minimo);
    printf("Operaciones realizadas: %d \n" , contador_operaciones);
}
else{
    printf("Error los numeros deben ser mayores o igual a 0 y menores o igual a 10 \n");
    printf("El porcentaje no suma 100 \n");
}
}