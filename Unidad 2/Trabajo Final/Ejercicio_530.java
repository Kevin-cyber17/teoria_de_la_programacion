import java.util.Scanner;

public class Ejercicio_530 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int opcion, c, r, resultados = 0, validos = 0, rechazados = 0, rechazadosGrupo;
        int grupo_mayor = 1, grupo_menor = 1, grupos = 0, Mejor_grupo = 1, Peor_grupo = 1, grupos_rechazados = 1;
        int max_rechazo = 0, minima = 0, destacada = 0, c_baja = 0, c_medio = 0, c_alto = 0, c_premium = 0;
        int totalprocesado;
        float produccion, total_grupo, mayor_grupo = 0, menor_grupo = 0, promedio_grupo, promedio_anterior;
        float suma = 0, mayor = 10, menor = 2000;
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
                mayor = 10;
                grupo_mayor = 1;
                menor = 2000;
                menor_grupo = 1;
                minima = 0;
                destacada = 0;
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
                    menor_grupo = 2000;
                    rechazadosGrupo = 0;
                    // Ciclo de registro
                    for (r = 1; r <= 10; r++) {
                        System.out.println("Produccion " + r + "(unidadeas): ");
                        produccion = sc.nextFloat();
                        while (produccion < 10 || produccion > 2000) {
                            rechazadosGrupo++;
                            System.out.println("Error: la produccion debe ser entre (10-2000)");
                            System.out.println("Produccion" + r + "(unidades): ");
                            produccion = sc.nextFloat();
                        }
                        // acumular
                        validos++;
                        suma += produccion;
                        total_grupo = total_grupo + produccion;
                        if (produccion > mayor_grupo) {
                            mayor_grupo = produccion;
                        }
                        if (produccion < menor_grupo) {
                            menor_grupo = produccion;
                        }
                        if (produccion > mayor) {
                            mayor = produccion;
                            grupo_mayor = c;
                        }
                        if (produccion < menor) {
                            menor = produccion;
                            grupo_menor = c;
                        }
                        // Clasificar : condiciones simples
                        aviso = "";
                        if (produccion == 10) {
                            minima = minima + 1;
                            aviso = " <- Produccion minima";
                        }
                        if (produccion >= 1800) {
                            destacada = destacada + 1;
                            aviso = " <- Produccion destacada";
                        } // Clasificar condicion doble
                        if (produccion >= 500) {
                            estado = "Estable ";
                        } else {
                            estado = "Bajo";
                        } // Clasificar condicion miltiple
                        switch ((int) (produccion / 500)) {
                            case 0:
                                nivel = "Bajo";
                                c_baja = c_baja + 1;
                                break;
                            case 1, 2, 3, 4:
                                nivel = "Medio ";
                                c_medio = c_medio + 1;
                                break;
                            case 5, 6, 7:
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
                            promedio_anterior = (total_grupo - produccion) / (r - 1);
                            if (produccion >= promedio_anterior) {
                                if (produccion >= 1000) {
                                    situacion = "Sobre el promedio y produccion alta ";
                                } else {
                                    situacion = "Sobre el promedio ";
                                }
                            } else {
                                if (produccion < 100) {
                                    situacion = "Bajo el promedio y produccion muy baja ";
                                } else {
                                    situacion = "Bajo el promedio ";
                                }
                            }
                        }
                        System.out
                                .println(r + " )" + produccion + "->" + nivel + " | " + estado + " | " + situacion
                                        + aviso);
                    }
                    promedio_grupo = total_grupo / 10;
                    if (promedio_grupo < 200) {
                        ClasificacionGrupo = "Bajo";
                    } else {
                        if (promedio_grupo < 1000) {
                            ClasificacionGrupo = "Medio";
                        } else {
                            if (promedio_grupo < 1600) {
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
                    if (promedio < 200) {
                        Clasificacio_final = "Bajo ";
                    } else if (promedio < 1000) {
                        Clasificacio_final = "Medio ";
                    } else if (promedio < 1600) {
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
                    System.out.println("Produccion minima (10): " + minima + " | Produccion destacada: " + destacada);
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