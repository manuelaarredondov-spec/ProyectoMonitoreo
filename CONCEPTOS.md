# CONCEPTOS FUNDAMENTALES DE JAVA (para novatos)

---

## 1. TDA (Tipo de Dato Abstracto)

Es una **IDEA** o **MODELO** de cómo organizar datos y qué operaciones se pueden hacer con ellos, **SIN decir cómo se programa por dentro**.

**Ejemplo de la vida real:** un "termómetro" es un TDA.
Sabemos que puede: medir, registrar y mostrar temperaturas.
Pero **NO nos importa** cómo funciona internamente (circuitos, mercurio, etc.).

**En este proyecto**, el TDA es:
> "Un sistema que guarda temperaturas y permite agregarlas, buscarlas, borrarlas, actualizarlas e insertarlas."

---

## 2. CLASE

Es la **IMPLEMENTACIÓN** del TDA. Es decir, es el **CÓDIGO REAL** que hace que la idea funcione.

Una clase es como un **PLANO** o **MOLDE**.
Por ejemplo, el plano de una casa dice cómo será la casa, pero **el plano NO es la casa**.

**En este proyecto**, `Vector` es la clase (archivo `Vector.java`).
Es el plano que dice: "tendré un arreglo de temperaturas y métodos para manipularlas".

```java
public class Vector {
    // ... aquí va todo el código de la clase
}
```

---

## 3. ATRIBUTO

Son las **VARIABLES** que pertenecen a la clase. Representan las **CARACTERÍSTICAS** o **DATOS** que la clase necesita guardar.

Siguiendo el ejemplo de la casa: los atributos serían el color, el número de pisos, la dirección, etc.

**En la clase Vector los atributos son:**

| Atributo | Tipo | Para qué sirve |
|----------|------|-----------------|
| `datos` | `float[]` | El arreglo donde se guardan las temperaturas |
| `n` | `int` | Cuántas temperaturas hay guardadas realmente |
| `sc` | `Scanner` | El lector de teclado para pedir datos al usuario |

```java
private float[] datos;  // las temperaturas
private int n;          // el contador
private Scanner sc;     // el lector de teclado
```

> `private` significa que **SOLO** esta clase puede usar estas variables directamente. Nadie de afuera puede tocarlas. Esto se llama **encapsulamiento**.

---

## 4. MÉTODO

Son las **ACCIONES** o **FUNCIONES** que la clase puede realizar. Es lo que la clase **"sabe hacer"**.

Siguiendo el ejemplo de la casa: los métodos serían abrir la puerta, encender la luz, cerrar la ventana, etc.

**En la clase Vector los métodos son:**

| Método | Qué hace |
|--------|----------|
| `ingresarN()` | Define el tamaño del arreglo (cuántas temperaturas caben) |
| `llenar()` | Pide temperaturas al usuario y las guarda |
| `listar()` | Muestra todas las temperaturas en pantalla |
| `buscar()` | Busca una temperatura y dice en qué posición está |
| `borrar()` | Elimina una temperatura del arreglo |
| `actualizar()` | Corrige/reemplaza una temperatura existente |
| `insertar()` | Agrega una temperatura nueva en medio del arreglo |

```java
public void listar() {
    // código que muestra las temperaturas...
}
```

---

## 5. MÉTODO CONSTRUCTOR

Es un método **ESPECIAL** que se ejecuta **AUTOMÁTICAMENTE** cuando creamos un objeto con `new`.

### Reglas del constructor:
- Tiene el **MISMO NOMBRE** que la clase
- **NO lleva tipo de retorno** (ni `void`, ni `int`, ni nada)
- Sirve para **PREPARAR** o **INICIALIZAR** el objeto (darle sus valores iniciales)

**En la clase Vector**, el constructor es:

```java
public Vector() {
    sc = new Scanner(System.in).useLocale(Locale.US);
}
```

Se activa cuando en `Principal.java` escribimos `new Vector()`. En ese momento, automáticamente se crea el Scanner para leer del teclado.

---

## 6. OBJETO

Es una **INSTANCIA** (copia real) creada a partir de la clase.

- Si la clase es el **PLANO** de la casa → el objeto es la **CASA CONSTRUIDA**
- Podemos crear **MUCHOS** objetos de una misma clase (muchas casas con el mismo plano)

**En `Principal.java`**, cuando escribimos:

```java
Vector miTermometro = new Vector();
```

`miTermometro` es el **OBJETO**. Es una caja real en memoria que tiene sus propios datos y puede ejecutar los métodos de la clase.

Luego usamos el objeto así:

```java
miTermometro.llenar();     // le decimos al objeto: "llena tus temperaturas"
miTermometro.listar();     // le decimos al objeto: "muestra tus temperaturas"
miTermometro.buscar(36.5); // le decimos al objeto: "busca este valor"
```

---

## RESUMEN RÁPIDO

| Concepto | Qué es | Analogía |
|----------|--------|----------|
| **TDA** | La idea abstracta | "Quiero un sistema de temperaturas" |
| **Clase** | El código/plano que implementa la idea | El plano de la casa |
| **Atributo** | Las variables/datos de la clase | El color, pisos, dirección de la casa |
| **Método** | Las acciones/funciones de la clase | Abrir puerta, encender luz |
| **Constructor** | El método que prepara el objeto al crearlo | La inauguración de la casa |
| **Objeto** | Una copia real de la clase en memoria | La casa ya construida y habitada |
