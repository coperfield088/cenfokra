import java.util.Scanner;
import java.text.DecimalFormat;

/**
 * Sistema de Revision Tecnica Vehicular (RTV)
 *
 * Este programa implementa un sistema de evaluacion de vehiculos basado en
 * algoritmos condicionales y operaciones matematicas para determinar si un
 * vehiculo cumple con los estandares de seguridad y emisiones.
 *
 * COMPONENTES MATEMATICOS PRINCIPALES:
 * - Comparaciones numericas (>, <, >=, <=, ==)
 * - Operaciones aritmeticas (+, -, *, /)
 * - Calculos porcentuales
 * - Acumulacion de puntajes
 *
 * COMPONENTES LOGICOS PRINCIPALES:
 * - Estructuras condicionales (if-else, switch)
 * - Operadores booleanos (AND &&, NOT !, OR ||)
 * - Variables logicas (boolean)
 * - Expresiones logicas compuestas
 *
 * @author Estudiante CENFOTEC
 * @version 1.0
 */
public class Cenfokra {

    // ========================================================================
    // CONSTANTES - Componentes Matematicos: Valores numericos fijos para comparaciones
    // ========================================================================

    /**
     * Limites de emisiones CO2 (gramos por kilometro) segun tipo de vehiculo
     * COMPONENTE MATEMATICO: Valores de referencia para comparaciones numericas
     */
    private static final double LIMITE_CO2_LIVIANO = 120.0;
    private static final double LIMITE_CO2_PESADO = 200.0;
    private static final double LIMITE_CO2_MOTO = 80.0;

    /**
     * Limites de emisiones CO (partes por millon) segun tipo de vehiculo
     * COMPONENTE MATEMATICO: Valores de referencia para comparaciones numericas
     */
    private static final double LIMITE_CO_LIVIANO = 450.0;
    private static final double LIMITE_CO_PESADO = 650.0;
    private static final double LIMITE_CO_MOTO = 350.0;

    /**
     * COMPONENTE MATEMATICO: Nivel minimo aceptable de aceite en litros
     * Usado en comparacion numerica (nivelAceite < NIVEL_MIN_ACEITE)
     */
    private static final double NIVEL_MIN_ACEITE = 1.5;

    /**
     * COMPONENTE MATEMATICO: Año actual para calcular antiguedad del vehiculo
     * Se usa en la operacion: antiguedad = ANIO_ACTUAL - anioVehiculo
     */
    private static final int ANIO_ACTUAL = 2025;

    // ========================================================================
    // VARIABLES GLOBALES - Almacenamiento de resultados de evaluaciones
    // ========================================================================

    /**
     * Variables para almacenar reportes de cada componente evaluado
     * COMPONENTE LOGICO: Cadenas que almacenan el estado de cada verificacion
     */
    private static String reporteFrenos = "";
    private static String reporteCO2 = "";
    private static String reporteCO = "";
    private static String reporteLlantas = "";
    private static String reporteSuspension = "";
    private static String reporteLuces = "";
    private static String reporteAceite = "";

    /**
     * Metodo principal que ejecuta el sistema de revision tecnica vehicular
     *
     * ALGORITMOS IMPLEMENTADOS:
     * 1. Seleccion de limites segun tipo de vehiculo (SWITCH)
     * 2. Clasificacion de vehiculo clasico (IF-ELSE)
     * 3. Evaluacion de componentes con condicionales anidados
     * 4. Calculo de puntaje y determinacion de resultado final
     *
     * @param args Argumentos de linea de comandos (no utilizados)
     */
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        DecimalFormat df = new DecimalFormat("#.##");

        // ====================================================================
        // VARIABLES DE CONTROL - Componentes Matematicos y Logicos
        // ====================================================================

        /**
         * COMPONENTE MATEMATICO: Variables para acumulacion de puntajes
         * Operacion: Suma acumulativa (puntaje += valor)
         */
        int puntaje = 0;      // Acumulador de puntos totales
        int grave = 0;        // Contador de faltas graves
        int moderado = 0;     // Contador de faltas moderadas
        int leve = 0;         // Contador de faltas leves

        /**
         * COMPONENTE MATEMATICO: Variables para almacenar limites dinamicos
         * Estos valores cambian segun el tipo de vehiculo seleccionado
         */
        double limiteCO2, limiteCO;

        // Imprimir encabezado del sistema
        imprimirEncabezado();

        // ====================================================================
        // SECCION 1: ENTRADA DE DATOS
        // ====================================================================

        System.out.println("INGRESO DE DATOS DEL VEHICULO");
        System.out.println("===============================");

        System.out.print("Año del vehículo: ");
        int anioVehiculo = scanner.nextInt();
        scanner.nextLine();

        System.out.println("Seleccione el tipo de vehículo:");
        System.out.println("1. Liviano");
        System.out.println("2. Pesado");
        System.out.println("3. Motocicleta");
        System.out.print("Ingrese su opción (1-3): ");
        int opcionTipo = scanner.nextInt();
        scanner.nextLine();

        String tipoVehiculo;

        // ====================================================================
        // ALGORITMO 1: SELECCION DE LIMITES SEGUN TIPO DE VEHICULO
        // ESTRUCTURA CONDICIONAL: SWITCH
        // ====================================================================

        System.out.println("\nESTABLECIENDO LÍMITES SEGÚN TIPO DE VEHÍCULO...");

        /**
         * COMPONENTE LOGICO: Estructura SWITCH
         * Evalua la variable 'opcionTipo' y ejecuta el bloque correspondiente
         *
         * COMPONENTE MATEMATICO: Asignacion de valores numericos
         * Segun el caso, se asignan diferentes limites de emisiones
         *
         * Casos posibles:
         * - case 1: Vehiculo LIVIANO
         * - case 2: Vehiculo PESADO
         * - case 3: MOTOCICLETA
         * - default: Opcion invalida (control de errores)
         */
        switch (opcionTipo) {
            case 1:
                // COMPONENTE MATEMATICO: Asignacion de limites para vehiculo liviano
                limiteCO2 = LIMITE_CO2_LIVIANO;  // 120.0 g/km
                limiteCO = LIMITE_CO_LIVIANO;    // 450.0 ppm
                tipoVehiculo = "LIVIANO";
                System.out.println("Tipo seleccionado: LIVIANO");
                break;
            case 2:
                // COMPONENTE MATEMATICO: Asignacion de limites para vehiculo pesado
                limiteCO2 = LIMITE_CO2_PESADO;   // 200.0 g/km
                limiteCO = LIMITE_CO_PESADO;     // 650.0 ppm
                tipoVehiculo = "PESADO";
                System.out.println("Tipo seleccionado: PESADO");
                break;
            case 3:
                // COMPONENTE MATEMATICO: Asignacion de limites para motocicleta
                limiteCO2 = LIMITE_CO2_MOTO;     // 80.0 g/km
                limiteCO = LIMITE_CO_MOTO;       // 350.0 ppm
                tipoVehiculo = "MOTOCICLETA";
                System.out.println("Tipo seleccionado: MOTOCICLETA");
                break;
            default:
                // COMPONENTE LOGICO: Control de error para opcion invalida
                System.out.println("ERROR: Opción no válida. Debe ser 1, 2 o 3");
                scanner.close();
                return;
        }

        System.out.println("Límites establecidos:");
        System.out.println("• CO2: <= " + limiteCO2 + " g/km");
        System.out.println("• CO: <= " + limiteCO + " ppm");

        // ====================================================================
        // ALGORITMO 2: CLASIFICACION DE VEHICULO CLASICO
        // COMPONENTES MATEMATICOS Y LOGICOS
        // ====================================================================

        /**
         * COMPONENTE MATEMATICO: Calculo de antiguedad
         * Operacion aritmetica: resta (ANIO_ACTUAL - anioVehiculo)
         * Ejemplo: 2025 - 1990 = 35 años
         */
        int antiguedad = ANIO_ACTUAL - anioVehiculo;

        /**
         * COMPONENTE LOGICO: Expresion booleana con operador relacional
         * Operacion: Comparacion (antiguedad > 25)
         * Resultado: true si antiguedad es mayor a 25, false en caso contrario
         *
         * COMPONENTE MATEMATICO: Comparacion numerica (>)
         */
        boolean esClasico = antiguedad > 25;

        /**
         * COMPONENTE LOGICO: Estructura IF simple
         * Evalua la condicion 'esClasico' (boolean)
         * Si es true, ejecuta el bloque
         */
        if (esClasico) {
            System.out.println("VEHICULO CLASICO DETECTADO (Antigüedad: " + antiguedad + " años)");
            System.out.println("Se aplicarán tolerancias especiales");
        }

        // ====================================================================
        // ALGORITMO 3: EVALUACION DE FRENOS
        // COMPONENTE LOGICO: IF-ELSE simple con variable booleana
        // ====================================================================

        System.out.println("\n" + "=".repeat(50));
        System.out.println("CHECK 1: SISTEMA DE FRENOS");
        System.out.println("=".repeat(50));

        System.out.print("Los frenos están defectuosos? (true/false): ");
        boolean estadoFrenos = scanner.nextBoolean();

        /**
         * COMPONENTE LOGICO: Estructura IF-ELSE
         * Condicion: estadoFrenos (variable booleana)
         *
         * COMPONENTE MATEMATICO: Operacion de suma acumulativa
         * Si la condicion es true: puntaje += 8 (equivalente a puntaje = puntaje + 8)
         */
        if (estadoFrenos) {
            // COMPONENTE MATEMATICO: Incremento de puntaje y contador
            puntaje += 8;    // Suma acumulativa: puntaje = puntaje + 8
            grave++;         // Incremento: grave = grave + 1
            System.out.println("FALLA GRAVE: Frenos defectuosos (+8 puntos)");
            System.out.println("   Riesgo crítico de seguridad");
            reporteFrenos = "GRAVE: Frenos defectuosos";
        } else {
            // COMPONENTE LOGICO: Bloque ELSE (ejecuta cuando estadoFrenos es false)
            System.out.println("APTO: Sistema de frenos en buen estado");
            reporteFrenos = "APTO: Frenos funcionando correctamente";
        }

        // ====================================================================
        // ALGORITMO 4: EVALUACION DE EMISIONES CO2
        // COMPONENTES: IF-ELSE anidados, comparaciones numericas, calculos porcentuales
        // ====================================================================

        System.out.println("\n" + "=".repeat(50));
        System.out.println("CHECK 2: EMISIONES DE CO2");
        System.out.println("=".repeat(50));

        System.out.print("Nivel de emisiones CO2 (g/km): ");
        double emisionesCO2 = scanner.nextDouble();

        System.out.println("Medición: " + df.format(emisionesCO2) + " g/km | Límite estándar: " + limiteCO2 + " g/km");

        /**
         * COMPONENTE LOGICO: Estructura IF-ELSE anidada (condicionales dentro de condicionales)
         * Primer nivel: Compara si emisionesCO2 excede el limite
         * Segundo nivel: Si es vehiculo clasico, aplica tolerancia especial
         *
         * COMPONENTE MATEMATICO: Comparacion numerica (emisionesCO2 > limiteCO2)
         */
        if (emisionesCO2 > limiteCO2) {
            // COMPONENTE LOGICO: IF anidado - evalua si es vehiculo clasico
            if (esClasico) {
                /**
                 * COMPONENTE MATEMATICO: Calculo de tolerancia porcentual
                 * Formula: limiteCO2Clasico = limiteCO2 + (limiteCO2 * 0.5)
                 * Explicacion: Aumenta el limite en 50% para vehiculos clasicos
                 * Ejemplo: 120 + (120 * 0.5) = 120 + 60 = 180 g/km
                 *
                 * Operaciones matematicas involucradas:
                 * - Multiplicacion: limiteCO2 * 0.5
                 * - Suma: resultado de multiplicacion + limiteCO2
                 */
                double limiteCO2Clasico = limiteCO2 + (limiteCO2 * 0.5);
                System.out.println("Aplicando tolerancia clásica (+50%): " + df.format(limiteCO2Clasico) + " g/km");

                /**
                 * COMPONENTE LOGICO: IF anidado de tercer nivel
                 * COMPONENTE MATEMATICO: Comparacion numerica (emisionesCO2 > limiteCO2Clasico)
                 * Verifica si incluso con la tolerancia especial, se excede el limite
                 */
                if (emisionesCO2 > limiteCO2Clasico) {
                    // COMPONENTE MATEMATICO: Suma acumulativa
                    puntaje += 8;
                    grave++;
                    System.out.println("FALLA GRAVE: CO2 excede límite aún con tolerancia clásica (+8 puntos)");
                    reporteCO2 = "GRAVE: CO2 " + df.format(emisionesCO2) + " g/km (excede tolerancia clásica)";
                } else {
                    // COMPONENTE LOGICO: ELSE - esta dentro de tolerancia clasica
                    System.out.println("APTO: CO2 dentro de tolerancia para vehículo clásico");
                    reporteCO2 = "APTO: CO2 " + df.format(emisionesCO2) + " g/km (tolerancia clásica aplicada)";
                }
            } else {
                // COMPONENTE LOGICO: ELSE - no es vehiculo clasico, aplica penalizacion
                // COMPONENTE MATEMATICO: Suma acumulativa
                puntaje += 8;
                grave++;
                System.out.println("FALLA GRAVE: CO2 excede límite permitido (+8 puntos)");
                reporteCO2 = "GRAVE: CO2 " + df.format(emisionesCO2) + " g/km (límite: " + limiteCO2 + ")";
            }
        } else {
            // COMPONENTE LOGICO: ELSE del primer IF - emisiones dentro del limite
            System.out.println("APTO: Emisiones CO2 dentro del límite");
            reporteCO2 = "APTO: CO2 " + df.format(emisionesCO2) + " g/km";
        }

        // ====================================================================
        // ALGORITMO 5: EVALUACION DE EMISIONES CO
        // COMPONENTES: IF-ELSE anidados, comparaciones numericas, calculos porcentuales
        // Estructura similar al algoritmo de CO2
        // ====================================================================

        System.out.println("\n" + "=".repeat(50));
        System.out.println("CHECK 3: EMISIONES DE CO");
        System.out.println("=".repeat(50));

        System.out.print("Nivel de emisiones CO (ppm): ");
        double emisionesCO = scanner.nextDouble();

        System.out.println("Medición: " + df.format(emisionesCO) + " ppm | Límite estándar: " + limiteCO + " ppm");

        /**
         * COMPONENTE LOGICO: Estructura IF-ELSE anidada (mismo patron que CO2)
         * COMPONENTE MATEMATICO: Comparacion numerica (emisionesCO > limiteCO)
         */
        if (emisionesCO > limiteCO) {
            // COMPONENTE LOGICO: IF anidado - verifica si es vehiculo clasico
            if (esClasico) {
                /**
                 * COMPONENTE MATEMATICO: Calculo de tolerancia porcentual
                 * Formula: limiteCOClasico = limiteCO + (limiteCO * 0.3)
                 * Explicacion: Aumenta el limite en 30% para vehiculos clasicos
                 * Ejemplo: 450 + (450 * 0.3) = 450 + 135 = 585 ppm
                 *
                 * Nota: La tolerancia para CO (30%) es menor que para CO2 (50%)
                 */
                double limiteCOClasico = limiteCO + (limiteCO * 0.3);
                System.out.println("Aplicando tolerancia clásica (+30%): " + df.format(limiteCOClasico) + " ppm");

                /**
                 * COMPONENTE LOGICO: IF anidado de tercer nivel
                 * COMPONENTE MATEMATICO: Comparacion numerica (emisionesCO > limiteCOClasico)
                 */
                if (emisionesCO > limiteCOClasico) {
                    // COMPONENTE MATEMATICO: Suma acumulativa
                    puntaje += 8;
                    grave++;
                    System.out.println("FALLA GRAVE: CO excede límite aún con tolerancia clásica (+8 puntos)");
                    reporteCO = "GRAVE: CO " + df.format(emisionesCO) + " ppm (excede tolerancia clásica)";
                } else {
                    System.out.println("APTO: CO dentro de tolerancia para vehículo clásico");
                    reporteCO = "APTO: CO " + df.format(emisionesCO) + " ppm (tolerancia clásica aplicada)";
                }
            } else {
                // COMPONENTE LOGICO: ELSE - no es vehiculo clasico
                // COMPONENTE MATEMATICO: Suma acumulativa
                puntaje += 8;
                grave++;
                System.out.println("FALLA GRAVE: CO excede límite permitido (+8 puntos)");
                reporteCO = "GRAVE: CO " + df.format(emisionesCO) + " ppm (límite: " + limiteCO + ")";
            }
        } else {
            // COMPONENTE LOGICO: ELSE - emisiones dentro del limite
            System.out.println("APTO: Emisiones CO dentro del límite");
            reporteCO = "APTO: CO " + df.format(emisionesCO) + " ppm";
        }

        // ====================================================================
        // ALGORITMO 6: EVALUACION DE LLANTAS
        // COMPONENTES LOGICOS: Expresion booleana compuesta (AND)
        // COMPONENTES MATEMATICOS: Comparaciones, conversion porcentual
        // ====================================================================

        System.out.println("\n" + "=".repeat(50));
        System.out.println("CHECK 4: ESTADO DE LLANTAS");
        System.out.println("=".repeat(50));

        System.out.print("Vida útil de llantas (0.0 a 1.0, ej: 0.75 = 75%): ");
        double vidaLlantas = scanner.nextDouble();

        System.out.print("La suspensión está defectuosa? (true/false): ");
        boolean estadoSuspension = scanner.nextBoolean();

        /**
         * COMPONENTE MATEMATICO: Conversion a porcentaje
         * Formula: porcentajeVida = vidaLlantas * 100
         * Ejemplo: 0.75 * 100 = 75%
         * Operacion: Multiplicacion
         */
        double porcentajeVida = vidaLlantas * 100;
        System.out.println("Vida útil de llantas: " + df.format(porcentajeVida) + "%");

        /**
         * COMPONENTE LOGICO: Expresion booleana compuesta con AND (&&) y NOT (!)
         * Condicion: (vidaLlantas <= 0.7 && !estadoSuspension)
         *
         * Desglose logico:
         * - vidaLlantas <= 0.7 : COMPARACION NUMERICA (vida util menor o igual a 70%)
         * - !estadoSuspension  : NEGACION LOGICA (NOT) - suspension NO defectuosa
         * - &&                 : OPERADOR AND - ambas condiciones deben ser true
         *
         * Tabla de verdad para AND (&&):
         * true  && true  = true
         * true  && false = false
         * false && true  = false
         * false && false = false
         *
         * COMPONENTE MATEMATICO: Comparacion numerica (vidaLlantas <= 0.7)
         *
         * Logica del negocio: Es GRAVE cuando:
         * - Las llantas estan desgastadas (<=70%) Y
         * - La suspension esta bien (!defectuosa)
         * Razon: Si suspension esta bien pero llantas mal, es responsabilidad del dueño
         */
        if (vidaLlantas <= 0.7 && !estadoSuspension) {
            // COMPONENTE MATEMATICO: Suma acumulativa
            puntaje += 8;
            grave++;
            System.out.println("FALLA GRAVE: Llantas con vida útil crítica y suspensión apta (+8 puntos)");
            System.out.println("   Combinación peligrosa para la seguridad");
            reporteLlantas = "GRAVE: Llantas " + df.format(porcentajeVida) + "% vida útil (crítico)";
        } else {
            /**
             * COMPONENTE LOGICO: ELSE con IF anidado
             * COMPONENTE MATEMATICO: Comparacion numerica (vidaLlantas < 0.85)
             * Verifica si vida util es menor a 85% pero mayor a 70%
             */
            if (vidaLlantas < 0.85) {
                // COMPONENTE MATEMATICO: Suma acumulativa (falta moderada = 4 puntos)
                puntaje += 4;
                moderado++;
                System.out.println("FALLA MODERADA: Llantas con desgaste considerable (+4 puntos)");
                System.out.println("   Vida útil: " + df.format(porcentajeVida) + "% (recomendado > 85%)");
                reporteLlantas = "MODERADA: Llantas " + df.format(porcentajeVida) + "% vida útil";
            } else {
                // COMPONENTE LOGICO: ELSE - llantas en buen estado (>= 85%)
                System.out.println("APTO: Llantas en buen estado");
                reporteLlantas = "APTO: Llantas " + df.format(porcentajeVida) + "% vida útil";
            }
        }

        // ====================================================================
        // ALGORITMO 7: EVALUACION DE SISTEMAS ADICIONALES
        // COMPONENTES: Suspension, Luces, Aceite
        // ====================================================================

        System.out.println("\n" + "=".repeat(50));
        System.out.println("CHECK 5: SISTEMAS ADICIONALES");
        System.out.println("=".repeat(50));

        /**
         * EVALUACION DE SUSPENSION
         * COMPONENTE LOGICO: IF simple con variable booleana
         */
        if (estadoSuspension) {
            // COMPONENTE MATEMATICO: Suma acumulativa (falta moderada)
            puntaje += 4;
            moderado++;
            System.out.println("FALLA MODERADA: Suspensión defectuosa (+4 puntos)");
            System.out.println("   Afecta la estabilidad del vehículo");
            reporteSuspension = "MODERADA: Suspensión defectuosa";
        } else {
            System.out.println("APTO: Sistema de suspensión en buen estado");
            reporteSuspension = "APTO: Suspensión funcionando correctamente";
        }

        /**
         * EVALUACION DE LUCES
         * COMPONENTE LOGICO: IF-ELSE simple con variable booleana
         */
        System.out.print("Las luces están defectuosas? (true/false): ");
        boolean estadoLuces = scanner.nextBoolean();

        if (estadoLuces) {
            // COMPONENTE MATEMATICO: Suma acumulativa (falta moderada)
            puntaje += 4;
            moderado++;
            System.out.println("FALLA MODERADA: Sistema de luces defectuoso (+4 puntos)");
            System.out.println("   Riesgo para la seguridad vial");
            reporteLuces = "MODERADA: Luces defectuosas";
        } else {
            System.out.println("APTO: Sistema de luces funcionando correctamente");
            reporteLuces = "APTO: Luces funcionando correctamente";
        }

        /**
         * EVALUACION DE NIVEL DE ACEITE
         * COMPONENTE LOGICO: IF-ELSE simple
         * COMPONENTE MATEMATICO: Comparacion numerica
         */
        System.out.print("Nivel de aceite actual (litros): ");
        double nivelAceite = scanner.nextDouble();

        System.out.println("Nivel actual: " + df.format(nivelAceite) + "L | Mínimo requerido: " + NIVEL_MIN_ACEITE + "L");

        /**
         * COMPONENTE MATEMATICO: Comparacion numerica (nivelAceite < NIVEL_MIN_ACEITE)
         * Operador relacional: < (menor que)
         * Ejemplo: 1.2 < 1.5 = true
         */
        if (nivelAceite < NIVEL_MIN_ACEITE) {
            // COMPONENTE MATEMATICO: Suma acumulativa (falta leve = 2 puntos)
            puntaje += 2;
            leve++;
            System.out.println("FALLA LEVE: Nivel de aceite bajo (+2 puntos)");
            System.out.println("   Requiere mantenimiento preventivo");
            reporteAceite = "LEVE: Aceite bajo (" + df.format(nivelAceite) + "L)";
        } else {
            System.out.println("APTO: Nivel de aceite adecuado");
            reporteAceite = "APTO: Aceite " + df.format(nivelAceite) + "L";
        }

        // ====================================================================
        // ALGORITMO 8: DETERMINACION DEL RESULTADO FINAL
        // COMPONENTE LOGICO: IF-ELSE para decision final
        // COMPONENTE MATEMATICO: Comparacion numerica del puntaje acumulado
        // ====================================================================

        System.out.println("\n" + "=".repeat(60));
        System.out.println("CALCULO FINAL Y RESULTADO");
        System.out.println("=".repeat(60));

        System.out.println("Puntaje total acumulado: " + puntaje + " puntos");
        System.out.println("Distribución de faltas:");
        System.out.println("• Faltas graves: " + grave);
        System.out.println("• Faltas moderadas: " + moderado);
        System.out.println("• Faltas leves: " + leve);

        String resultado;

        /**
         * COMPONENTE LOGICO: Estructura IF-ELSE para decision final
         * COMPONENTE MATEMATICO: Comparacion numerica (puntaje >= 8)
         *
         * Regla de negocio: Si el puntaje es mayor o igual a 8, el vehiculo REPRUEBA
         * Esto puede suceder por:
         * - 1 falta grave (8 puntos)
         * - 2 faltas moderadas (4+4=8 puntos)
         * - 1 moderada + 2 leves (4+2+2=8 puntos)
         * - 4 faltas leves (2+2+2+2=8 puntos)
         */
        if (puntaje >= 8) {
            resultado = "REPROBADO";
            System.out.println("\nRESULTADO: REPROBADO");
            System.out.println("   El vehículo NO puede circular");
            System.out.println("   Debe reparar todas las fallas identificadas");
        } else {
            // COMPONENTE LOGICO: ELSE - puntaje menor a 8 puntos
            resultado = "APROBADO";
            System.out.println("\nRESULTADO: APROBADO");
            System.out.println("   El vehículo puede circular");
            System.out.println("   Certificado válido por 12 meses");
        }

        // Generar reporte final completo
        imprimirReporteFinal(anioVehiculo, tipoVehiculo, antiguedad, puntaje, grave, moderado, leve, resultado, esClasico);

        scanner.close();
    }

    /**
     * Imprime el encabezado del sistema con informacion general
     *
     * COMPONENTE LOGICO: Procedimiento sin condicionales
     * Funcion: Mostrar informacion estatica al usuario
     */
    private static void imprimirEncabezado() {
        System.out.println("\n" + "=".repeat(70));
        System.out.println("SISTEMA DE REVISION TECNICA VEHICULAR");
        System.out.println("=".repeat(70));
        System.out.println("Sistema con clasificación por gravedad de faltas");
        System.out.println("• Faltas Graves: 8 puntos | Moderadas: 4 puntos | Leves: 2 puntos");
        System.out.println("• Límite para aprobar: < 8 puntos");
        System.out.println("• Tolerancias especiales para vehículos clásicos (>25 años)");
        System.out.println("=".repeat(70));
    }

    /**
     * Imprime el reporte final completo de la revision tecnica
     *
     * COMPONENTES LOGICOS:
     * - IF-ELSE para determinar acciones segun resultado
     * - IF para casos especiales (vehiculo clasico, faltas menores)
     *
     * @param anioVehiculo Año de fabricacion del vehiculo
     * @param tipoVehiculo Tipo de vehiculo (LIVIANO, PESADO, MOTOCICLETA)
     * @param antiguedad Años de antiguedad del vehiculo (COMPONENTE MATEMATICO)
     * @param puntaje Puntaje total acumulado (COMPONENTE MATEMATICO)
     * @param grave Cantidad de faltas graves (COMPONENTE MATEMATICO)
     * @param moderado Cantidad de faltas moderadas (COMPONENTE MATEMATICO)
     * @param leve Cantidad de faltas leves (COMPONENTE MATEMATICO)
     * @param resultado Resultado final (APROBADO/REPROBADO)
     * @param esClasico Indicador si es vehiculo clasico (COMPONENTE LOGICO)
     */
    private static void imprimirReporteFinal(int anioVehiculo, String tipoVehiculo, int antiguedad,
                                             int puntaje, int grave, int moderado, int leve,
                                             String resultado, boolean esClasico) {
        System.out.println("\n" + "=".repeat(70));
        System.out.println("CERTIFICADO DE REVISION TECNICA VEHICULAR");
        System.out.println("=".repeat(70));

        System.out.println("Año del vehículo: " + anioVehiculo);
        System.out.println("Tipo: " + tipoVehiculo);
        System.out.println("Antigüedad: " + antiguedad + " años" + (esClasico ? " (CLASICO)" : ""));
        System.out.println("Puntaje total: " + puntaje + " puntos");
        System.out.println("Distribución: " + grave + " graves | " + moderado + " moderadas | " + leve + " leves");
        System.out.println("RESULTADO FINAL: " + resultado);
        System.out.println("Fecha de revisión: " + java.time.LocalDate.now());

        System.out.println("\n" + "-".repeat(50));
        System.out.println("REPORTE DETALLADO DE COMPONENTES");
        System.out.println("-".repeat(50));

        System.out.println("Frenos: " + reporteFrenos);
        System.out.println("CO2: " + reporteCO2);
        System.out.println("CO: " + reporteCO);
        System.out.println("Llantas: " + reporteLlantas);
        System.out.println("Suspensión: " + reporteSuspension);
        System.out.println("Luces: " + reporteLuces);
        System.out.println("Aceite: " + reporteAceite);

        /**
         * COMPONENTE LOGICO: IF-ELSE para determinar acciones segun resultado
         * Compara cadenas usando .equals() (metodo de comparacion de objetos String)
         */
        if (resultado.equals("REPROBADO")) {
            System.out.println("\nACCIONES REQUERIDAS:");
            System.out.println("• Reparar TODAS las fallas identificadas");
            System.out.println("• NO puede circular hasta nueva inspección exitosa");
            System.out.println("• Certificado DENEGADO");
            System.out.println("• Nueva revisión obligatoria tras reparaciones");
        } else {
            System.out.println("\nCERTIFICADO APROBADO:");
            System.out.println("• Válido por 12 meses desde la fecha de emisión");
            System.out.println("• Mantener mantenimiento preventivo regular");

            /**
             * COMPONENTE LOGICO: Expresion booleana compuesta con OR (||)
             * Condicion: (moderado > 0 || leve > 0)
             *
             * Tabla de verdad para OR (||):
             * true  || true  = true
             * true  || false = true
             * false || true  = true
             * false || false = false
             *
             * COMPONENTE MATEMATICO: Comparaciones numericas (moderado > 0, leve > 0)
             * Evalua si hay al menos una falta moderada O al menos una leve
             */
            if (moderado > 0 || leve > 0) {
                System.out.println("• Atender fallas menores en próximo mantenimiento");
            }
        }

        /**
         * COMPONENTE LOGICO: IF simple para caso especial de vehiculo clasico
         * Muestra informacion adicional solo si esClasico es true
         */
        if (esClasico) {
            System.out.println("\nNOTA ESPECIAL - VEHICULO CLASICO:");
            System.out.println("• Se aplicaron tolerancias especiales (+50% CO2, +30% CO)");
            System.out.println("• Sujeto a regulaciones especiales para patrimonio automotor");
        }

        System.out.println("\n" + "=".repeat(70));
        System.out.println("Gracias por utilizar el Sistema de Revision Tecnica Vehicular");
        System.out.println("=".repeat(70));
    }
}