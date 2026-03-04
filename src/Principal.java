// Importamos Scanner: es la herramienta que nos permite LEER lo que el usuario escribe en el teclado
import java.util.Scanner;

// Importamos Locale: sirve para configurar el formato de números (usar punto decimal en vez de coma)
import java.util.Locale;

// "public class Principal" = esta es la clase principal, el punto de arranque de nuestro programa
// En Java, todo el código vive dentro de una clase
public class Principal {

    // "public static void main(String[] args)" = este es el método MAIN
    // Es lo PRIMERO que Java ejecuta cuando corremos el programa. Es obligatorio.
    public static void main(String[] args) {

        // --- PASO 1: PREPARACIÓN (creamos las herramientas que vamos a usar) ---

        // Creamos un objeto Scanner llamado "entrada" para leer datos del teclado
        // ".useLocale(Locale.US)" hace que acepte punto (.) como separador decimal (ej: 36.5)
        Scanner entrada = new Scanner(System.in).useLocale(Locale.US);

        // Creamos un objeto de nuestra clase "Vector" y lo llamamos "miTermometro"
        // Este objeto es quien guarda y maneja todas las temperaturas
        Vector miTermometro = new Vector();

        // Declaramos la variable "opcion" de tipo entero (int)
        // Aquí se guardará el número que el usuario elija del menú (1, 2, 3... o 0)
        int opcion;

        // --- PASO 2: EL MENÚ (se repite una y otra vez hasta que el usuario elija salir) ---

        // "do { ... } while (condición)" = ejecuta el bloque AL MENOS UNA VEZ,
        // y luego lo repite mientras la condición sea verdadera
        do {
            // Mostramos el menú en pantalla con System.out.println (imprime texto + salto de línea)
            // "\n" al inicio agrega una línea en blanco para separar visualmente
            System.out.println("\n********** SISTEMA DE MONITOREO TÉRMICO **********");
            System.out.println("1. Definir cuántos registros de temperatura tendrá el sistema");
            System.out.println("2. Ingresar nuevas temperaturas");
            System.out.println("3. Listar todas las temperaturas");
            System.out.println("4. Buscar una temperatura específica");
            System.out.println("5. Corregir (Actualizar) una temperatura");
            System.out.println("6. Eliminar (Borrar) una temperatura");
            System.out.println("7. Insertar temperatura en medio");
            System.out.println("0. Salir del programa");

            // System.out.print (sin "ln") imprime texto SIN saltar de línea,
            // así el cursor queda al lado esperando que el usuario escriba
            System.out.print("Seleccione una opción: ");

            // Leemos el número entero que el usuario escribe y lo guardamos en "opcion"
            opcion = entrada.nextInt();

            // --- PASO 3: EJECUTAR LA ACCIÓN SEGÚN LO QUE ELIGIÓ EL USUARIO ---

            // "switch" evalúa el valor de "opcion" y ejecuta el bloque correspondiente
            // Es como un "si eligió 1 haz esto, si eligió 2 haz esto otro, etc."
            switch (opcion) {

                // Si el usuario eligió 1: definir el tamaño del arreglo de temperaturas
                case 1:
                    // Llamamos al método ingresarN() de miTermometro
                    // Este método le pregunta al usuario cuántas temperaturas quiere guardar
                    miTermometro.ingresarN();
                    break; // "break" sale del switch para no ejecutar los demás casos

                // Si el usuario eligió 2: ingresar las temperaturas una por una
                case 2:
                    // Llamamos al método llenar() que pide al usuario cada temperatura
                    miTermometro.llenar();
                    break;

                // Si el usuario eligió 3: mostrar todas las temperaturas guardadas
                case 3:
                    // Llamamos al método listar() que imprime todas las temperaturas en pantalla
                    miTermometro.listar();
                    break;

                // Si el usuario eligió 4: buscar una temperatura específica
                case 4:
                    // Pedimos al usuario que escriba la temperatura que quiere buscar
                    System.out.print("¿Qué temperatura busca? (ej: 25.4): ");

                    // Leemos el número decimal (float) que escribió y lo guardamos en "buscar"
                    float buscar = entrada.nextFloat();

                    // Llamamos al método buscar() que nos devuelve la POSICIÓN donde está
                    // Si no la encuentra, devuelve -1
                    int pos = miTermometro.buscar(buscar);

                    // Revisamos el resultado: si pos NO es -1, significa que sí la encontró
                    if (pos != -1) {
                        System.out.println("¡Encontrada! Está en la posición " + pos);
                    } else {
                        // Si pos es -1, la temperatura no existe en el arreglo
                        System.out.println("Esa temperatura no está registrada.");
                    }
                    break;

                // Si el usuario eligió 5: corregir/actualizar una temperatura existente
                case 5:
                    // Pedimos la posición del dato que quiere corregir
                    System.out.print("Posición a corregir: ");
                    int pAct = entrada.nextInt(); // Leemos un entero (la posición)

                    // Pedimos el nuevo valor que reemplazará al anterior
                    System.out.print("Nuevo valor de temperatura: ");
                    float vAct = entrada.nextFloat(); // Leemos un decimal (la nueva temperatura)

                    // Llamamos al método actualizar() pasándole la posición y el nuevo valor
                    miTermometro.actualizar(pAct, vAct);
                    break;

                // Si el usuario eligió 6: eliminar una temperatura
                case 6:
                    // Pedimos la posición del dato a eliminar
                    System.out.print("Posición del dato a eliminar: ");

                    // Leemos la posición y directamente la pasamos al método borrar()
                    miTermometro.borrar(entrada.nextInt());
                    break;

                // Si el usuario eligió 7: insertar una temperatura en una posición específica
                case 7:
                    // Pedimos en qué posición quiere insertar el nuevo dato
                    System.out.print("¿En qué posición desea insertar?: ");
                    int pIns = entrada.nextInt(); // Leemos la posición

                    // Pedimos el valor de la temperatura a insertar
                    System.out.print("Valor de la temperatura: ");
                    float vIns = entrada.nextFloat(); // Leemos el valor decimal

                    // Llamamos al método insertar() con la posición y el valor
                    miTermometro.insertar(pIns, vIns);
                    break;

                // Si el usuario eligió 0: salir del programa
                case 0:
                    // Mostramos un mensaje de despedida
                    System.out.println("Cerrando el sistema... ¡Hasta pronto!");
                    break;

                // "default" se ejecuta si el usuario escribió un número que no está en el menú
                // Por ejemplo: 8, 9, -1, etc.
                default:
                    System.out.println("Opción no válida. Intente de nuevo.");

            } // Aquí termina el switch

            // ---------------------------------------------------------------
            // PAUSA: "Presione ENTER para continuar..."
            // ---------------------------------------------------------------
            // ¿POR QUÉ? Sin esta pausa, el menú aparecería INMEDIATAMENTE
            // después de cada operación y el usuario no alcanzaría a leer
            // el resultado (por ejemplo "Registro eliminado").
            //
            // ¿POR QUÉ "if (opcion != 0)"?
            // Si el usuario eligió salir (0), no tiene sentido pausar
            // porque el programa ya va a terminar.
            //
            // ¿POR QUÉ HAY DOS entrada.nextLine()?
            // Esto es un truco importante en Java:
            //
            //   Cuando el usuario escribe "3" y presiona Enter, en realidad
            //   envía DOS cosas: el número "3" y un salto de línea "\n".
            //
            //   entrada.nextInt() solo lee el "3" y deja el "\n" flotando
            //   en el buffer (la memoria del teclado).
            //
            //   Si solo pusiéramos UN nextLine(), ese nextLine() se comería
            //   el "\n" sobrante y NO esperaría al usuario. ¡Pasaría de largo!
            //
            //   Por eso necesitamos DOS:
            //   - El PRIMERO: "limpia" el "\n" sobrante que dejó nextInt()
            //   - El SEGUNDO: este SÍ espera a que el usuario presione ENTER
            // ---------------------------------------------------------------
            if (opcion != 0) {
                System.out.println("\nPresione ENTER para continuar...");
                entrada.nextLine(); // 1° → Limpia el "\n" sobrante del nextInt/nextFloat anterior
                entrada.nextLine(); // 2° → ESTE es el que realmente espera que el usuario presione ENTER
            }

        // El "while" revisa: ¿opcion es diferente de 0?
        // Si SÍ es diferente de 0 → vuelve a mostrar el menú (repite el do)
        // Si opcion ES 0 → el programa termina
        } while (opcion != 0);

    } // Aquí termina el método main
} // Aquí termina la clase Principal
