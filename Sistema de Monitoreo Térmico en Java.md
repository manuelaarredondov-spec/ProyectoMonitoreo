# Sistema de Monitoreo Térmico en Java

**Profesor:** Carlos Arturo Castro Castro
**Materia:** Estructuras de Datos 1

---

## 1. El Enunciado: "Sistema de Monitoreo Térmico"

**Contexto:** Un laboratorio de procesos químicos en Colombia necesita registrar las temperaturas de un reactor en diferentes momentos. Como las temperaturas no son exactas, el sistema debe aceptar decimales (ejemplo: 37.5°C, -2.4°C).

**El Problema:** Crear una aplicación de consola que permita al investigador definir cuántas muestras tomará, llenar esos datos, buscar una temperatura específica, corregir valores (actualizar), eliminar registros erróneos (borrar) e insertar nuevas mediciones en medio de la serie.

---

## 2. Herramientas y Conceptos Previos

### Herramientas (El "Taller")

- **JDK Eclipse Temurin:** El kit de desarrollo que traduce tu código a algo que el PC entienda.
- **VS Code:** Tu editor de texto profesional.
- **Git:** Un sistema que guarda "versiones" de tu código para que no pierdas nada.
- **GitHub:** Una caja fuerte en la nube para tus proyectos.

### Conceptos Clave

- **Vector (Arreglo):** Una lista de espacios en memoria para guardar datos del mismo tipo (en este caso, `float`).
- **Decimales (`float`):** En Java, los decimales usan el punto (`.`), no la coma.
- **Repositorio:** La carpeta donde Git vigila tus archivos.

---

## 3. Preparación del Entorno (Desde Cero)

### A. Cuenta de GitHub y Git

1. **Registro:** Ve a [github.com](https://github.com) y crea tu cuenta.
2. **Instalar Git:** Baja el instalador de [git-scm.com](https://git-scm.com). Dale a "Next" en todo.
3. **Instalar Java:** Baja el JDK de [adoptium.net](https://adoptium.net) (Temurin 17 o 21).

### B. Configurar VS Code

1. Abre VS Code.
2. Ve al icono de **Extensions** (los 4 cuadraditos a la izquierda).
3. Busca e instala: **"Extension Pack for Java"**.

---

## 4. Conceptos Básicos: ¿Qué estamos construyendo?

Antes de pegar el código, estas son las piezas de tu "rompecabezas":

### A. La Carpeta Raíz (`ProyectoMonitoreo`)

- **¿Qué es?** Es el contenedor principal de todo tu trabajo en el computador.
- **¿Para qué sirve?** Para que Git y VS Code sepan que todo lo que está ahí adentro pertenece al mismo programa. Si mueves un archivo fuera de aquí, el programa dejará de funcionar.

### B. La Carpeta `src` (Source)

- **¿Qué es?** Es la abreviatura de "Source" (Fuente).
- **¿Para qué sirve?** Es el lugar sagrado donde vive el Código Fuente. Separamos el código de otros archivos (como manuales o imágenes) para que el computador sepa exactamente qué debe compilar y ejecutar.

---

## 5. Los Archivos: ¿Quién hace qué?

En Java, dividimos el trabajo en dos archivos para que el código sea ordenado:

### `Vector.java` (El Cerebro)

- **¿Qué es?** Es una Clase Lógica.
- **¿Para qué sirve?** Contiene las instrucciones de "cómo" se manejan los datos. Aquí escribiremos cómo se suma una temperatura, cómo se busca o cómo se borra. Este archivo no "corre" por sí solo, es una herramienta que espera ser usada.

### `Principal.java` (El Control Remoto)

- **¿Qué es?** Es la Clase Principal (donde vive el método `main`).
- **¿Para qué sirve?** Es la cara visible del programa. Muestra el menú en pantalla y le pregunta al usuario: "¿Qué quieres hacer?". Cuando el usuario elige una opción, este archivo llama al "Cerebro" (`Vector.java`) para que haga el trabajo.

### El concepto de `float` (Decimales)

- **¿Qué es?** Es un tipo de dato numérico.
- **¿Para qué sirve?** A diferencia de los números enteros (`int`), el `float` nos permite guardar temperaturas precisas como `36.6` o `-12.4`.
- **Dato clave para novatos:** En programación, usamos el punto (`.`) para los decimales, nunca la coma.

---

## 6. Programando el "Cerebro" (`Vector.java`)

Este archivo es una **clase**. Piensa en una clase como el manual de instrucciones de una máquina que aún no hemos encendido.

> **Importante:** Todos los métodos incluyen **validaciones** para evitar que el programa se caiga si el usuario hace las cosas en desorden (por ejemplo, intentar llenar sin definir el tamaño primero).

```java
import java.util.Scanner;
import java.util.Locale;

public class Vector {
    // 1. ATRIBUTOS (Lo que la máquina tiene)
    private float[] datos; // El vector donde guardaremos los decimales
    private int n;         // El contador de cuántos datos hay realmente
    private Scanner sc;    // El objeto para leer desde el teclado

    // 2. CONSTRUCTOR (Cómo se prepara la máquina al nacer)
    public Vector() {
        // Usamos Locale.US para que los alumnos usen punto (.) y no coma (,)
        sc = new Scanner(System.in).useLocale(Locale.US);
    }

    // 3. MÉTODO PARA DEFINIR EL TAMAÑO
    public void ingresarN() {
        System.out.print("¿Cuántos registros de temperatura tiene?: ");
        int total = sc.nextInt();

        // VALIDACIÓN: no se puede crear un arreglo de tamaño 0 o negativo
        if (total <= 0) {
            System.out.println("El tamaño debe ser mayor que 0.");
            return;
        }

        datos = new float[total]; // Creamos el vector con ese tamaño
        n = 0; // Al principio no hay ninguna temperatura guardada
        System.out.println("Arreglo creado con " + total + " casilleros.");
    }

    // 4. MÉTODO PARA LLENAR EL VECTOR
    public void llenar() {
        // VALIDACIÓN: ¿ya se creó el arreglo?
        // Si "datos" es null, el usuario nunca eligió la opción 1
        if (datos == null) {
            System.out.println("Primero debe definir el tamaño (opción 1).");
            return;
        }

        System.out.print("¿Cuántas temperaturas va a ingresar ahora?: ");
        int cantidad = sc.nextInt();

        // VALIDACIÓN: ¿caben todas las que quiere meter?
        int espacioLibre = datos.length - n;
        if (cantidad > espacioLibre) {
            System.out.println("¡No caben! Solo hay espacio para " + espacioLibre
                    + " temperatura(s) más.");
            System.out.println("(Capacidad total: " + datos.length
                    + " | Ocupados: " + n + " | Libres: " + espacioLibre + ")");
            return;
        }

        for (int i = 0; i < cantidad; i++) {
            System.out.print("Ingrese temperatura [" + n + "]: ");
            datos[n] = sc.nextFloat();
            n++; // Aumentamos el contador de datos reales
        }
    }

    // 5. MÉTODO PARA LISTAR (MOSTRAR)
    public void listar() {
        // VALIDACIÓN: ¿existe el arreglo?
        if (datos == null) {
            System.out.println("Primero debe definir el tamaño (opción 1).");
            return;
        }
        // VALIDACIÓN: ¿hay datos guardados?
        if (n == 0) {
            System.out.println("No hay temperaturas registradas aún. Use la opción 2 para ingresar.");
            return;
        }

        System.out.println("\n--- LISTADO DE TEMPERATURAS ---");
        for (int i = 0; i < n; i++) {
            System.out.println("Registro " + i + ": " + datos[i] + "°C");
        }
    }

    // 6. MÉTODO DE BÚSQUEDA SECUENCIAL
    public int buscar(float valor) {
        // VALIDACIÓN: si no hay arreglo o no hay datos, devolvemos "no encontrado"
        if (datos == null || n == 0) {
            return -1;
        }

        for (int i = 0; i < n; i++) {
            if (datos[i] == valor) return i; // Si lo encuentra, devuelve la posición
        }
        return -1; // Si termina y no lo vio, devuelve -1 (no existe)
    }

    // 7. MÉTODO PARA BORRAR (Eliminar y mover los demás)
    public void borrar(int pos) {
        // VALIDACIÓN: ¿existe el arreglo?
        if (datos == null) {
            System.out.println("Primero debe definir el tamaño (opción 1).");
            return;
        }
        // VALIDACIÓN: ¿hay datos para borrar?
        if (n == 0) {
            System.out.println("No hay temperaturas registradas para borrar.");
            return;
        }

        if (pos >= 0 && pos < n) {
            for (int i = pos; i < n - 1; i++) {
                datos[i] = datos[i + 1]; // El de la derecha tapa al de la izquierda
            }
            n--; // Ahora tenemos un dato menos
            System.out.println("Registro eliminado.");
        } else {
            System.out.println("Esa posición no existe.");
        }
    }

    // 8. MÉTODO PARA ACTUALIZAR (Cambiar un dato)
    public void actualizar(int pos, float nuevoValor) {
        // VALIDACIÓN: ¿existe el arreglo?
        if (datos == null) {
            System.out.println("Primero debe definir el tamaño (opción 1).");
            return;
        }
        // VALIDACIÓN: ¿hay datos para actualizar?
        if (n == 0) {
            System.out.println("No hay temperaturas registradas para corregir.");
            return;
        }

        if (pos >= 0 && pos < n) {
            datos[pos] = nuevoValor;
            System.out.println("Temperatura corregida.");
        } else {
            System.out.println("Esa posición no existe. Use un número entre 0 y " + (n - 1) + ".");
        }
    }

    // 9. MÉTODO PARA INSERTAR (Meter un dato en medio)
    public void insertar(int pos, float valor) {
        // VALIDACIÓN: ¿existe el arreglo?
        if (datos == null) {
            System.out.println("Primero debe definir el tamaño (opción 1).");
            return;
        }

        if (n < datos.length && pos >= 0 && pos <= n) {
            for (int i = n; i > pos; i--) {
                datos[i] = datos[i - 1]; // Movemos los datos a la derecha para abrir espacio
            }
            datos[pos] = valor;
            n++;
            System.out.println("Nueva temperatura insertada.");
        } else {
            System.out.println("No hay espacio o posición inválida.");
        }
    }
}
```

### Resumen de Validaciones en `Vector.java`

| Método | ¿Qué se valida? | Mensaje si falla |
|--------|-----------------|------------------|
| `ingresarN()` | Tamaño > 0 | "El tamaño debe ser mayor que 0." |
| `llenar()` | Arreglo creado + espacio suficiente | "Primero debe definir el tamaño" / "¡No caben!" |
| `listar()` | Arreglo creado + tiene datos | "Primero debe definir..." / "No hay temperaturas aún" |
| `buscar()` | Arreglo creado + tiene datos | Devuelve -1 (no encontrado) |
| `borrar()` | Arreglo creado + tiene datos + posición válida | "Primero debe definir..." / "No hay temperaturas..." / "Esa posición no existe" |
| `actualizar()` | Arreglo creado + tiene datos + posición válida | "Primero debe definir..." / "No hay temperaturas..." / "Esa posición no existe" |
| `insertar()` | Arreglo creado + hay espacio + posición válida | "Primero debe definir..." / "No hay espacio o posición inválida" |

---

## 7. El Control Remoto (`Principal.java`)

Este archivo se encarga de mostrar el menú y conectar las órdenes del usuario con las funciones que escribimos en el otro archivo.

> **Novedad:** Al final del `switch` se agrega una **pausa** ("Presione ENTER para continuar...") para que el usuario pueda leer los resultados antes de que el menú vuelva a aparecer.

```java
import java.util.Scanner;
import java.util.Locale;

public class Principal {
    public static void main(String[] args) {
        // 1. PREPARACIÓN
        // Configuramos el teclado para usar puntos (.) en los decimales
        Scanner entrada = new Scanner(System.in).useLocale(Locale.US);

        // Creamos una instancia de nuestra clase Vector (la "encendemos")
        Vector miTermometro = new Vector();

        int opcion;

        // 2. EL MENÚ (Ciclo de vida del programa)
        do {
            System.out.println("\n********** SISTEMA DE MONITOREO TÉRMICO **********");
            System.out.println("1. Definir cuántos registros de temperatura tendrá el sistema");
            System.out.println("2. Ingresar nuevas temperaturas");
            System.out.println("3. Listar todas las temperaturas");
            System.out.println("4. Buscar una temperatura específica");
            System.out.println("5. Corregir (Actualizar) una temperatura");
            System.out.println("6. Eliminar (Borrar) una temperatura");
            System.out.println("7. Insertar temperatura en medio");
            System.out.println("0. Salir del programa");
            System.out.print("Seleccione una opción: ");

            opcion = entrada.nextInt();

            // 3. ACCIONES SEGÚN LA OPCIÓN
            switch (opcion) {
                case 1:
                    miTermometro.ingresarN();
                    break;
                case 2:
                    miTermometro.llenar();
                    break;
                case 3:
                    miTermometro.listar();
                    break;
                case 4:
                    System.out.print("¿Qué temperatura busca? (ej: 25.4): ");
                    float buscar = entrada.nextFloat();
                    int pos = miTermometro.buscar(buscar);
                    if (pos != -1) {
                        System.out.println("¡Encontrada! Está en la posición " + pos);
                    } else {
                        System.out.println("Esa temperatura no está registrada.");
                    }
                    break;
                case 5:
                    System.out.print("Posición a corregir: ");
                    int pAct = entrada.nextInt();
                    System.out.print("Nuevo valor de temperatura: ");
                    float vAct = entrada.nextFloat();
                    miTermometro.actualizar(pAct, vAct);
                    break;
                case 6:
                    System.out.print("Posición del dato a eliminar: ");
                    miTermometro.borrar(entrada.nextInt());
                    break;
                case 7:
                    System.out.print("¿En qué posición desea insertar?: ");
                    int pIns = entrada.nextInt();
                    System.out.print("Valor de la temperatura: ");
                    float vIns = entrada.nextFloat();
                    miTermometro.insertar(pIns, vIns);
                    break;
                case 0:
                    System.out.println("Cerrando el sistema... ¡Hasta pronto!");
                    break;
                default:
                    System.out.println("Opción no válida. Intente de nuevo.");
            }

            // 4. PAUSA: Esperamos a que el usuario presione ENTER
            // (Solo si NO eligió salir)
            //
            // ¿Por qué DOS nextLine()?
            //   - El 1° limpia el "\n" sobrante que dejó nextInt()
            //   - El 2° es el que realmente espera que el usuario presione ENTER
            if (opcion != 0) {
                System.out.println("\nPresione ENTER para continuar...");
                entrada.nextLine(); // Limpia el "\n" sobrante
                entrada.nextLine(); // Espera que el usuario presione ENTER
            }

        } while (opcion != 0); // El programa se repite hasta que el usuario marque 0
    }
}
```

---

## 8. Guardar el Proyecto en la Nube (Git y GitHub)

Una vez que el programa de temperaturas funciona, es vital asegurarlo. **Git** es la herramienta que registra los cambios en tu código, y **GitHub** es el servidor en internet donde guardarás tu proyecto para que no se pierda.

### Paso 1: Crear el repositorio en GitHub

1. Inicia sesión en tu cuenta de [GitHub.com](https://github.com).
2. Haz clic en el botón **"+"** (arriba a la derecha) y selecciona **New repository**.
3. **Repository name:** Escribe `MonitoreoTemperaturas`.
4. Déjalo como **Public** y haz clic en **Create repository**.
5. En la pantalla que aparece, busca el enlace que termina en `.git` (ejemplo: `https://github.com/tu-usuario/MonitoreoTemperaturas.git`). Cópialo, lo usaremos al final.

### Paso 2: Configurar Git en tu Computador

Vuelve a VS Code. Abre la Terminal (Menú **Terminal -> New Terminal** o `Ctrl + Ñ`). Escribe estos comandos uno por uno:

**1. Iniciar el control de versiones:**

```bash
git init
```

**2. Identificarte (usa tus datos de GitHub):**

```bash
git config --global user.name "Tu Nombre"
git config --global user.email "tu-correo@ejemplo.com"
```

**3. Renombrar la rama a "main" (Paso Fundamental):**

```bash
git branch -M main
```

> Este comando asegura que tu rama principal se llame `main`, que es el estándar actual.

### Paso 3: Tu primer "Guardado" (Commit)

Imagina que tomas una foto de tu código actual para el historial.

**1. Preparar los archivos:**

```bash
git add .
```

**2. Hacer el guardado oficial:**

```bash
git commit -m "Versión inicial: Sistema de temperaturas con decimales"
```

### Paso 4: Subir a Internet (Push)

Conectaremos tu carpeta local con el servidor de GitHub.

**1. Vincular con la nube (pega el enlace que copiaste en el Paso 1):**

```bash
git remote add origin PEGA_AQUÍ_TU_ENLACE_DE_GITHUB
```

**2. Subir el código a la rama main:**

```bash
git push -u origin main
```

---

## 9. ¿Qué hacer si te equivocas con un comando?

- **Si escribiste mal el mensaje y ya hiciste push:**
  1. Corrige el mensaje en tu PC: `git commit --amend -m "Mensaje Correcto"`
  2. Actualiza GitHub a la fuerza: `git push --force origin main`

- **Si el comando no se reconoce:** Revisa que no tengas errores de ortografía y presiona Enter de nuevo.

- **Si te equivocas de enlace de GitHub:**
  1. Quita el malo: `git remote remove origin`
  2. Pon el bueno: `git remote add origin TU_LINK_CORRECTO`

---

## Resumen de Comandos Útiles (Tu Guía de Bolsillo)

Una vez que el proyecto ya está conectado a GitHub, estos son los comandos que usarás todos los días cada vez que hagas un cambio en tu código de temperaturas.

| Comando | ¿Qué hace? | ¿Para qué sirve en la vida real? |
|---------|-------------|----------------------------------|
| `git status` | Te dice qué archivos has modificado y no has guardado. | Para saber si vas por buen camino o si olvidaste guardar algún archivo antes de subirlo. |
| `git add .` | Prepara todos los cambios para ser guardados. | Es como poner los archivos en una caja antes de sellarla con cinta. El punto (`.`) significa "todo". |
| `git commit -m "mensaje"` | Crea una "foto" de seguridad de tu avance. | Es el punto de control. Si algo sale mal mañana, puedes regresar a esta "foto" exacta. El mensaje debe ser descriptivo. |
| `git push` | Sube tus últimos cambios a GitHub. | Envía tu trabajo de la computadora local a la nube. Si no haces push, tu profesor no podrá ver tus cambios. |

---

## El Ciclo de Trabajo Diario

Cuando retomes tu código mañana, el orden lógico para guardar tus avances siempre será este:

1. `git status` (para ver qué cambiaron).
2. `git add .` (para preparar los cambios).
3. `git commit -m "Añadido el método de insertar"` (para guardar localmente).
4. `git push` (para enviarlo a GitHub).

---

## Otros Comandos de "Rescate"

Si algo no sale como esperabas, recuerda estos tres:

- **`clear`** — Limpia toda la basura de la terminal para que la pantalla quede blanca (o negra) y limpia de nuevo.
- **`git branch -M main`** — Si ves que estás en una rama llamada "master" y la quieres en "main".
- **`Ctrl + C`** — El botón de pánico si la terminal se queda trabada pidiendo datos.
