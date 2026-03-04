// Importamos Scanner: herramienta para leer lo que el usuario escribe por teclado
import java.util.Scanner;

// Importamos Locale: para configurar que los decimales usen punto (.) y no coma (,)
import java.util.Locale;

// Esta clase "Vector" es como una CAJA que guarda temperaturas
// y tiene métodos (acciones) para agregar, buscar, borrar, etc.
public class Vector {

    // =============================================
    // ATRIBUTOS (las variables que pertenecen a esta clase)
    // Son como las "propiedades" de nuestra caja de temperaturas
    // =============================================

    // "private" significa que SOLO esta clase puede usar estas variables directamente
    // Nadie de afuera puede tocarlas (es una protección, se llama "encapsulamiento")

    // Un arreglo (array) de números decimales (float)
    // Es como una FILA DE CASILLEROS donde cada casillero guarda una temperatura
    // Ejemplo: datos[0]=36.5, datos[1]=37.2, datos[2]=35.8
    private float[] datos;

    // "n" lleva la cuenta de cuántas temperaturas REALMENTE hemos guardado
    // El arreglo puede tener 10 casilleros, pero si solo llenamos 3, entonces n = 3
    private int n;

    // Nuestro propio Scanner para leer datos del teclado dentro de esta clase
    private Scanner sc;

    // =============================================
    // CONSTRUCTOR: se ejecuta automáticamente cuando hacemos "new Vector()"
    // Es como el "encendido" de nuestra caja de temperaturas
    // =============================================
    public Vector() {
        // Creamos el Scanner y lo configuramos para usar punto decimal (estilo USA)
        // Así podemos escribir 36.5 en vez de 36,5
        sc = new Scanner(System.in).useLocale(Locale.US);
    }

    // =============================================
    // MÉTODO ingresarN(): Define cuántos casilleros tendrá nuestro arreglo
    // Se llama desde Principal.java cuando el usuario elige la opción 1
    // =============================================
    public void ingresarN() {
        // Pedimos al usuario que escriba un número
        System.out.print("¿Cuántos registros de temperatura tiene?: ");

        // Leemos ese número y lo guardamos en "total"
        int total = sc.nextInt();

        // --- VALIDACIÓN: ¿el número es válido? ---
        // No tiene sentido crear un arreglo de 0 o de tamaño negativo
        // Ejemplo: si escribe -3 o 0, no podemos hacer casilleros con eso
        if (total <= 0) {
            System.out.println("El tamaño debe ser mayor que 0.");
            return; // Salimos sin crear nada
        }

        // Creamos el arreglo con ese tamaño
        // "new float[total]" reserva "total" casilleros en memoria
        // Ejemplo: si total=5, se crean casilleros: [0], [1], [2], [3], [4]
        datos = new float[total];

        // Ponemos el contador en 0 porque aún no hemos llenado ningún casillero
        n = 0;

        System.out.println("Arreglo creado con " + total + " casilleros.");
    }

    // =============================================
    // MÉTODO llenar(): Pide temperaturas al usuario y las guarda en el arreglo
    // Se llama desde Principal.java cuando el usuario elige la opción 2
    // =============================================
    public void llenar() {
        // --- VALIDACIÓN: ¿ya se definió el tamaño del arreglo? ---
        // Si "datos" es null, significa que el usuario NUNCA eligió la opción 1
        // (ingresarN), entonces el arreglo NO existe todavía y no podemos llenar nada.
        // "null" en Java significa "no apunta a nada", es como un casillero vacío.
        if (datos == null) {
            System.out.println("Primero debe definir el tamaño (opción 1).");
            return; // Salimos del método sin hacer nada más
        }

        // Preguntamos cuántas temperaturas quiere ingresar AHORA
        // (no tiene que llenar todo el arreglo de una vez)
        System.out.print("¿Cuántas temperaturas va a ingresar ahora?: ");
        int cantidad = sc.nextInt();

        // --- VALIDACIÓN: ¿caben todas las temperaturas que quiere ingresar? ---
        // "datos.length" es el tamaño TOTAL del arreglo (los casilleros que se crearon)
        // "n" es cuántos casilleros YA están ocupados
        // "datos.length - n" es cuántos casilleros QUEDAN LIBRES
        //
        // Ejemplo: si el arreglo tiene 5 casilleros y ya hay 3 ocupados (n=3),
        //          quedan libres 5-3 = 2 casilleros.
        //          Si el usuario quiere meter 4, NO caben → avisamos y salimos.
        int espacioLibre = datos.length - n;

        // Si la cantidad que quiere meter es MAYOR que el espacio libre...
        if (cantidad > espacioLibre) {
            // Avisamos cuánto espacio queda disponible
            System.out.println("¡No caben! Solo hay espacio para " + espacioLibre
                    + " temperatura(s) más.");
            System.out.println("(Capacidad total: " + datos.length
                    + " | Ocupados: " + n + " | Libres: " + espacioLibre + ")");
            return; // "return" termina el método aquí, NO sigue al for
        }

        // Si SÍ caben, procedemos a llenar normalmente:

        // "for" es un ciclo que se repite "cantidad" veces
        // i empieza en 0, y sube de 1 en 1 hasta llegar a "cantidad"
        for (int i = 0; i < cantidad; i++) {

            // Mostramos en qué posición (casillero) se va a guardar
            // "n" es la siguiente posición disponible
            System.out.print("Ingrese temperatura [" + n + "]: ");

            // Leemos el decimal que escribió el usuario y lo guardamos en datos[n]
            datos[n] = sc.nextFloat();

            // Aumentamos "n" en 1 porque ya hay un dato más guardado
            // "n++" es lo mismo que escribir "n = n + 1"
            n++;
        }
    }

    // =============================================
    // MÉTODO listar(): Muestra en pantalla TODAS las temperaturas guardadas
    // Se llama desde Principal.java cuando el usuario elige la opción 3
    // =============================================
    public void listar() {
        // --- VALIDACIÓN: ¿existe el arreglo? ---
        if (datos == null) {
            System.out.println("Primero debe definir el tamaño (opción 1).");
            return;
        }

        // --- VALIDACIÓN: ¿hay datos guardados? ---
        // Si n es 0, el arreglo existe pero está vacío (no se ha llenado nada)
        if (n == 0) {
            System.out.println("No hay temperaturas registradas aún. Use la opción 2 para ingresar.");
            return;
        }

        // Imprimimos un título ("\n" agrega una línea en blanco arriba)
        System.out.println("\n--- LISTADO DE TEMPERATURAS ---");

        // Recorremos el arreglo desde la posición 0 hasta n-1
        // (solo las posiciones que tienen datos reales, no las vacías)
        for (int i = 0; i < n; i++) {
            // Imprimimos cada registro: su posición y su valor con "°C"
            // Ejemplo de salida: "Registro 0: 36.5°C"
            System.out.println("Registro " + i + ": " + datos[i] + "°C");
        }
    }

    // =============================================
    // MÉTODO buscar(): Busca una temperatura y devuelve su posición
    // Devuelve un "int" (la posición donde la encontró, o -1 si no existe)
    // Se llama desde Principal.java cuando el usuario elige la opción 4
    // =============================================
    public int buscar(float valor) {
        // --- VALIDACIÓN: ¿existe el arreglo y tiene datos? ---
        if (datos == null || n == 0) {
            return -1; // No hay nada donde buscar, devolvemos "no encontrado"
        }

        // Recorremos todo el arreglo comparando cada dato con el valor buscado
        for (int i = 0; i < n; i++) {

            // Si encontramos una temperatura igual al valor buscado...
            if (datos[i] == valor)
                return i; // ...devolvemos la posición "i" y el método TERMINA aquí
        }

        // Si el for terminó sin encontrar nada, devolvemos -1
        // -1 es una señal que significa "no encontrado" (porque no existe posición -1)
        return -1;
    }

    // =============================================
    // MÉTODO borrar(): Elimina una temperatura en la posición indicada
    // Se llama desde Principal.java cuando el usuario elige la opción 6
    // =============================================
    public void borrar(int pos) {
        // --- VALIDACIÓN: ¿existe el arreglo? ---
        if (datos == null) {
            System.out.println("Primero debe definir el tamaño (opción 1).");
            return;
        }

        // --- VALIDACIÓN: ¿hay datos para borrar? ---
        if (n == 0) {
            System.out.println("No hay temperaturas registradas para borrar.");
            return;
        }

        // Verificamos que la posición sea válida:
        // - pos >= 0: no puede ser negativa
        // - pos < n: no puede ser mayor o igual al número de datos que tenemos
        if (pos >= 0 && pos < n) {

            // Para "borrar", movemos todos los datos UNA posición hacia la IZQUIERDA
            // desde la posición a borrar hasta el final
            // Ejemplo: si datos = [10, 20, 30, 40] y queremos borrar pos=1 (el 20):
            //   i=1: datos[1] = datos[2] → [10, 30, 30, 40]
            //   i=2: datos[2] = datos[3] → [10, 30, 40, 40]
            // Luego n-- hace que el último "40" repetido ya no se considere
            for (int i = pos; i < n - 1; i++) {
                datos[i] = datos[i + 1]; // Cada casillero copia el valor del siguiente
            }

            // Reducimos el contador porque ahora hay un dato menos
            n--;

            System.out.println("Registro eliminado.");
        } else {
            // Si la posición no es válida, avisamos al usuario
            System.out.println("Esa posición no existe.");
        }
    }

    // =============================================
    // MÉTODO actualizar(): Reemplaza una temperatura por un nuevo valor
    // Se llama desde Principal.java cuando el usuario elige la opción 5
    // =============================================
    public void actualizar(int pos, float nuevoValor) {
        // --- VALIDACIÓN: ¿existe el arreglo? ---
        if (datos == null) {
            System.out.println("Primero debe definir el tamaño (opción 1).");
            return;
        }

        // --- VALIDACIÓN: ¿hay datos para actualizar? ---
        if (n == 0) {
            System.out.println("No hay temperaturas registradas para corregir.");
            return;
        }

        // Verificamos que la posición sea válida (que exista un dato ahí)
        if (pos >= 0 && pos < n) {

            // Simplemente reemplazamos el valor viejo por el nuevo
            // Ejemplo: si datos[2] era 37.5 y nuevoValor es 36.8,
            // ahora datos[2] = 36.8
            datos[pos] = nuevoValor;

            System.out.println("Temperatura corregida.");
        } else {
            // Si la posición no es válida, avisamos al usuario
            System.out.println("Esa posición no existe. Use un número entre 0 y " + (n - 1) + ".");
        }
    }

    // =============================================
    // MÉTODO insertar(): Agrega una temperatura en medio del arreglo
    // Se llama desde Principal.java cuando el usuario elige la opción 7
    // =============================================
    public void insertar(int pos, float valor) {
        // --- VALIDACIÓN: ¿existe el arreglo? ---
        if (datos == null) {
            System.out.println("Primero debe definir el tamaño (opción 1).");
            return;
        }

        // Verificamos 3 cosas:
        // 1. n < datos.length → que aún haya espacio libre en el arreglo
        //    (datos.length es el tamaño TOTAL del arreglo)
        // 2. pos >= 0 → que la posición no sea negativa
        // 3. pos <= n → que la posición esté dentro del rango válido
        if (n < datos.length && pos >= 0 && pos <= n) {

            // Para hacer espacio, movemos todos los datos UNA posición hacia la DERECHA
            // EMPEZAMOS DESDE EL FINAL para no pisar datos
            // Ejemplo: si datos = [10, 20, 30, _] y queremos insertar en pos=1:
            //   i=3: datos[3] = datos[2] → [10, 20, 30, 30]
            //   i=2: datos[2] = datos[1] → [10, 20, 20, 30]
            //   i=1: datos[1] = datos[0] → (para, porque i > pos es falso)
            // Ahora el casillero en pos=1 está libre para el nuevo valor
            for (int i = n; i > pos; i--) {
                datos[i] = datos[i - 1]; // Cada casillero copia el valor del anterior
            }

            // Colocamos el nuevo valor en la posición que quedó libre
            datos[pos] = valor;

            // Aumentamos el contador porque ahora hay un dato más
            n++;

            System.out.println("Nueva temperatura insertada.");
        } else {
            // Si no hay espacio o la posición es inválida, avisamos
            System.out.println("No hay espacio o posición inválida.");
        }
    }

} // Aquí termina la clase Vector