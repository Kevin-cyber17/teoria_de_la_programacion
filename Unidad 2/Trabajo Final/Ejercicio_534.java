import java.util.Scanner;

public class Ejercicio_534 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int opcion, c, r, resultados = 0, validos = 0, rechazados = 0, rechazadosGrupo;
        int grupo_mayor = 1, grupo_menor = 1, grupos = 0, Mejor_grupo = 1, Peor_grupo = 1, grupos_rechazados = 1;
        int max_rechazo = 0, baja_prioridad = 0, critica = 0, c_baja = 0, c_medio = 0, c_alto = 0, c_premium = 0;
        int totalprocesado;
        float prioridad, total_grupo, mayor_grupo = 0, menor_grupo = 0, promedio_grupo, promedio_anterior;
        float suma = 0, mayor = 1, menor = 100;
        float mejor_prom = 0, peor_prom = 0, promedio, porcentajeRechazado;
        String ClasificacionGrupo = "", estado = "", nivel = "", situacion = "", aviso = "";
        String Clasificacio_final;
        // Proceso//
        do {
            System.out.println("1. Procesar Registros ");
            System.out.println("2. Consultar resultados ");
            System.out.println("3. Salir ");
            System.out.println("Opcion: Sin saltar ");
            opcion = sc.nextInt();
            if (opcion == 1) {
                grupos = 0;
                while (grupos <= 0) {
                    System.out.println("Cantidad de grupos: ");
                    grupos = sc.nextInt();
                    if (grupos <= 0) {
                        System.out.println("Error: debe ser mayor que 0 ");
                    }
                }
                validos = 0;
                rechazados = 0;
                suma = 0;
                mayor = 1;
                grupo_mayor = 1;
                menor = 100;
                menor_grupo = 1;
                baja_prioridad = 0;
                critica = 0;
                c_baja = 0;
                c_medio = 0;
                c_alto = 0;
                c_premium = 0;
                // Ciclos para los grupos//
                for (c = 1; c <= grupos; c++) { // c numero de grupos
                    System.out.println(" \n --Grupo " + c + "---");
                    // acumladores de este grupo en cero
                    total_grupo = 0;
                    mayor_grupo = 0;
                    menor_grupo = 100;
                    rechazadosGrupo = 0;
                    // Ciclo de registro
                    for (r = 1; r <= 10; r++) {
                        System.out.println(" Prioridad" + r + "(1-100 puntos): ");
                        prioridad = sc.nextFloat();
                        while (prioridad < 1 || prioridad > 100) {
                            rechazadosGrupo++;
                            System.out.println("Error: la prioridad debe ser entre (1-100)");
                            System.out.println(" Prioridad " + r + "(1-100 puntos): ");
                            prioridad = sc.nextFloat();
                        }
                        // acumular
                        validos++;
                        suma += prioridad;
                        total_grupo = total_grupo + prioridad;
                        if (prioridad > mayor_grupo) {
                            mayor_grupo = prioridad;
                        }
                        if (prioridad < menor_grupo) {
                            menor_grupo = prioridad;
                        }
                        if (prioridad > mayor) {
                            mayor = prioridad;
                            grupo_mayor = c;
                        }
                        if (prioridad < menor) {
                            menor = prioridad;
                            grupo_menor = c;
                        }
                        // Clasificar : condiciones simples
                        aviso = "";
                        if (prioridad <= 10) {
                            baja_prioridad = baja_prioridad + 1;
                            aviso = " <- Prioridad minima";
                        }
                        if (prioridad >= 85) {
                            critica = critica + 1;
                            aviso = " <- Prioridad Alta ";
                        } // Clasificar condicion doble
                        if (prioridad >= 40) {
                            estado = "Estable ";
                        } else {
                            estado = "Bajo";
                        } // Clasificar condicion miltiple
                        switch ((int) (prioridad / 25)) {
                            case 0:
                                nivel = "Bajo";
                                c_baja = c_baja + 1;
                                break;
                            case 1:
                                nivel = "Medio ";
                                c_medio = c_medio + 1;
                                break;
                            case 2:
                                nivel = "Alto";
                                c_alto = c_alto + 1;
                                break;
                            default:
                                nivel = "Premium";
                                c_premium = c_premium + 1;
                                break;
                        }// Clasificar condiciones anidadas
                        if (r == 1) {
                            situacion = "Primer registro";
                        } else {
                            promedio_anterior = (total_grupo - prioridad) / (r - 1);
                            if (prioridad >= promedio_anterior) {
                                if (prioridad >= 70) {
                                    situacion = "Sobre el promedio y prioridad alto";
                                } else {
                                    situacion = "Sobre el promedio ";
                                }
                            } else {
                                if (prioridad < 20) {
                                    situacion = "Bajo el promedio y bajo minimo ";
                                } else {
                                    situacion = "Bajo el promedio ";
                                }
                            }
                        }
                        System.out.println(
                                r + " )" + prioridad + "->" + nivel + " | " + estado + " | " + situacion + aviso);
                    }
                    promedio_grupo = total_grupo / 10;
                    if (promedio_grupo < 25) {
                        ClasificacionGrupo = "Bajo";
                    } else {
                        if (promedio_grupo < 50) {
                            ClasificacionGrupo = "Medio";
                        } else {
                            if (promedio_grupo < 75) {
                                ClasificacionGrupo = "Alto";
                            } else {
                                ClasificacionGrupo = "Premium ";
                            }
                        }
                    }
                    System.out.println("informe parcial del grupo " + c + "---");
                    System.out.println("Total : " + total_grupo + " | Promedio : " + promedio_grupo);
                    System.out.println("Mayor : " + mayor_grupo + " | Menor : " + menor_grupo);
                    System.out.println(
                            "Rechazados : " + rechazadosGrupo + " | Clasificacion del grupo : " + ClasificacionGrupo);
                    // Guardar datos para comprar grupos
                    rechazados += rechazadosGrupo;
                    if (c == 1 || promedio_grupo > mejor_prom) {
                        mejor_prom = promedio_grupo;
                        Mejor_grupo = c;
                    }
                    if (c == 1 || promedio_grupo < peor_prom) {
                        peor_prom = promedio_grupo;
                        Peor_grupo = c;
                    }
                    if (c == 1 || rechazadosGrupo > max_rechazo) {
                        max_rechazo = rechazadosGrupo;
                        grupos_rechazados = c;
                    }
                }
                resultados = 1;
            }
            // Datos de salida
            if (opcion == 1 || opcion == 2) {
                if (resultados == 0) {
                    System.out.println("No hay resultados. Primero procese registros (opcion 1)");
                } else {
                    totalprocesado = validos + rechazados;
                    promedio = suma / validos;
                    porcentajeRechazado = (float) (rechazados * 100.0 / totalprocesado);
                    if (promedio < 25) {
                        Clasificacio_final = "Bajo ";
                    } else if (promedio < 50) {
                        Clasificacio_final = "Medio ";
                    } else if (promedio < 75) {
                        Clasificacio_final = "Alto";
                    } else {
                        Clasificacio_final = "Premium ";
                    }
                    System.out.println("Total procesado: " + totalprocesado);
                    System.out.println("Registros validos: " + validos);
                    System.out.println("Registros rechazados: " + rechazados + "( " + porcentajeRechazado + " %) ");
                    System.out.println("Suma total : " + suma);
                    System.out.println("Promedio: " + promedio);
                    System.out.println("Mayor valor: " + mayor + "(Grupo " + grupo_mayor + ") ");
                    System.out.println("Menor valor : " + menor + "(Grupo " + grupo_menor + ")");
                    System.out.println("Bajo: " + c_baja + "( " + c_baja * 100.0 / validos + " % ) | Medio: " + c_medio
                            + "( " + c_medio * 100.0 / validos + "% ) | Alto : " + c_alto + "( "
                            + c_alto * 100.0 / validos + "% ) | Premium: " +
                            c_premium + "( " + c_premium * 100.0 / validos + " % ) | ");
                    System.out.println("Prioridad minima : " + baja_prioridad + " | Prioridad critica "
                            + critica);
                    System.out.println("Clasificacion final: " + Clasificacio_final);
                    System.out.println("Comparacion entre grupos ");
                    if (grupos == 1) {
                        System.out.println("Solo hay un grupo : no hay comparacion ");
                    } else {
                        System.out.println("Mayor promedio: Grupo " + Mejor_grupo + "( " + mejor_prom + ")");
                        System.out.println("Menor promedio : Grupo" + Peor_grupo + "( " + peor_prom + ")");
                        if (max_rechazo == 0) {
                            System.out.println("Ningun grupo tuvo registros rechazados ");
                        } else {
                            System.out.println("Mas rechazados : Grupo " + grupos_rechazados + "(" + max_rechazo + ")");
                        }
                    }
                }
            } else if (opcion == 3) {
                System.out.println("Programa finalizado");
            } else {
                System.out.println("Opcion invalida (1-3)");
            }
        } while (opcion != 3);
        sc.close();
    }
}