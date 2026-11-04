#include <stdio.h>
void main (){
    //Definicion de constantes
    const int SEG_MIN = 60;
    const int SEG_HORA = 3600;
    const int SEG_DIA = 86400;
    //Datos de entrada
    int horas, minutos , segundos ;
    int seg_trascurridos , minimo ;
    printf("Ingrese las horas \n");
    scanf("%d" ,  &horas);
    printf("Ingresa los minutos \n");
    scanf("%d" , &minutos);
    printf("Ingrese los segundos \n");
    scanf("%d" , &segundos);
    //Proceso
    if(horas >= 0 && horas < 24 && minutos >= 0 && minutos < 60 && segundos >= 0 && segundos < 60){
        seg_trascurridos = (horas * SEG_HORA + minutos * SEG_MIN + segundos );
        minimo = horas;
        if (minutos < minimo) minimo = minutos;
        if (segundos < minimo) minimo = segundos;
        if (seg_trascurridos < minimo) minimo = seg_trascurridos;
        //Datos de salida
        printf("La hora es %d:%d:%d \n" , horas, minutos, segundos);
        printf("Los segundos trascurridos son %d \n" , seg_trascurridos);
        printf("El valor minimo es %d \n" , minimo);
    }
    else{
        printf("Error los numero son invalidos \n");
    }
}