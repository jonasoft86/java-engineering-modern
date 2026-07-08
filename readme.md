# Java Engineering Modern

Laboratorio práctico de **Java moderno** enfocado en genéricos, programación funcional, records, streams y concurrencia con **Virtual Threads**.

El objetivo del repositorio es practicar conceptos avanzados del lenguaje Java mediante ejemplos pequeños, claros y orientados a problemas reales de ingeniería de software.

## Vista general

Este repositorio reúne ejercicios y ejemplos prácticos para reforzar habilidades modernas en Java, especialmente aquellas usadas en backend, sistemas empresariales y aplicaciones concurrentes.

Los ejemplos están organizados por tema para facilitar el estudio progresivo: desde genéricos básicos hasta concurrencia moderna con Virtual Threads.

## Temas principales

* Genéricos en Java.
* Genéricos con restricciones.
* Interfaces reutilizables.
* Programación funcional.
* Lambdas.
* Predicate.
* Streams.
* Records.
* Pipelines funcionales.
* Concurrencia moderna.
* Virtual Threads con Java 21+.
* Casos prácticos aplicados a dominios como fintech y last mile.

## Estructura del proyecto

```bash id="ls7ndk"
java-engineering-modern/
├── Genericos/
│   ├── Caja.java
│   └── Main.java
├── GenericosRestriccion/
│   ├── Factura.java
│   ├── Main.java
│   ├── Pedido.java
│   ├── Procesable.java
│   └── Procesador.java
├── ProgramacionFuncional/
│   ├── Calculadora/
│   ├── PipelineFuncional/
│   ├── Predicate/
│   ├── Records/
│   ├── SteamsProductos/
│   └── Streams/
├── VirtualThreads/
│   ├── Fintech/
│   └── LastMile/
└── readme.md
```

## Módulos del repositorio

### 1. Genéricos

Ejemplos introductorios para comprender cómo crear clases reutilizables usando tipos genéricos.

Conceptos practicados:

* Clases genéricas.
* Tipos parametrizados.
* Reutilización de código.
* Seguridad de tipos en tiempo de compilación.

Ejemplo conceptual:

```java id="b6qv83"
Caja<String> cajaTexto = new Caja<>("Mensaje");
Caja<Integer> cajaNumero = new Caja<>(100);
```

### 2. Genéricos con restricción

Ejercicios para aplicar restricciones mediante interfaces y tipos acotados.

Conceptos practicados:

* Interfaces como contrato.
* Restricción de tipos genéricos.
* Procesamiento de objetos con comportamiento común.
* Separación entre datos y lógica de procesamiento.

Ejemplo conceptual:

```java id="wa5vbw"
Procesador<Factura> procesadorFacturas = new Procesador<>();
procesadorFacturas.procesar(new Factura());
```

### 3. Programación funcional

Conjunto de ejercicios para trabajar con un estilo más declarativo usando funciones, lambdas, predicates, records y streams.

Conceptos practicados:

* Expresiones lambda.
* Interfaces funcionales.
* Predicate.
* Stream API.
* Transformación de colecciones.
* Filtrado y mapeo de datos.
* Records para modelado simple e inmutable.
* Pipelines funcionales.

Ejemplo conceptual:

```java id="08n4bm"
productos.stream()
    .filter(producto -> producto.precio() > 10000)
    .map(Producto::nombre)
    .forEach(System.out::println);
```

### 4. Virtual Threads

Ejemplos orientados a concurrencia moderna con Java 21+, usando Virtual Threads para manejar muchas tareas concurrentes de forma más simple y eficiente que con hilos tradicionales.

Conceptos practicados:

* Virtual Threads.
* Concurrencia ligera.
* Tareas paralelas.
* Simulación de procesos concurrentes.
* Casos aplicados a dominios como fintech y logística last mile.

Ejemplo conceptual:

```java id="1gc7xd"
try (var executor = Executors.newVirtualThreadPerTaskExecutor()) {
    executor.submit(() -> procesarTransaccion());
    executor.submit(() -> calcularRutaEntrega());
}
```

## Requisitos

Para ejecutar los ejemplos se recomienda usar:

* Java 21 o superior.
* JDK instalado localmente.
* IntelliJ IDEA, Eclipse, VS Code o cualquier IDE compatible con Java.
* Terminal o consola para compilar y ejecutar archivos `.java`.

Verifica tu versión de Java:

```bash id="zanj7a"
java --version
```

## Cómo ejecutar los ejemplos

Clona el repositorio:

```bash id="z4w411"
git clone https://github.com/jonasoft86/java-engineering-modern.git
cd java-engineering-modern
```

Compila un ejemplo individual:

```bash id="v6vclu"
javac Genericos/*.java
```

Ejecuta el archivo principal:

```bash id="fc1zqq"
java Genericos.Main
```

Para otros módulos, entra a la carpeta correspondiente y ejecuta el `Main.java` asociado.

Ejemplo:

```bash id="52p5g1"
cd GenericosRestriccion
javac *.java
java Main
```

## Enfoque técnico

Este repositorio demuestra conocimientos clave para desarrollo backend moderno con Java:

* Uso de tipos genéricos para crear código flexible y seguro.
* Diseño basado en interfaces.
* Separación de responsabilidades.
* Programación declarativa con lambdas y streams.
* Modelado simple de datos con records.
* Uso de APIs modernas del lenguaje.
* Introducción práctica a concurrencia moderna con Virtual Threads.
* Organización de ejemplos por módulos de aprendizaje.

## Objetivo de aprendizaje

Este proyecto está pensado para reforzar fundamentos que suelen aparecer en proyectos Java profesionales:

1. Escribir código reusable sin perder seguridad de tipos.
2. Reducir código imperativo usando programación funcional.
3. Procesar colecciones de forma clara con Streams.
4. Modelar datos simples con Records.
5. Entender cómo Java moderno simplifica la concurrencia.
6. Construir ejemplos pequeños pero conectados con problemas reales.

## Casos de uso de los ejemplos

Los ejercicios pueden servir como base para:

* APIs backend con Java.
* Servicios con alto volumen de tareas concurrentes.
* Procesamiento de datos.
* Validaciones funcionales.
* Sistemas empresariales con entidades procesables.
* Simulaciones de procesos fintech.
* Simulaciones de logística y entregas last mile.

## Mejoras futuras

* Agregar Maven o Gradle para facilitar compilación.
* Incorporar tests con JUnit 5.
* Agregar ejemplos con Optional.
* Agregar ejemplos con CompletableFuture.
* Comparar Threads tradicionales vs Virtual Threads.
* Crear benchmarks simples de concurrencia.
* Agregar ejemplos con sealed classes.
* Agregar documentación interna por carpeta.
* Crear ejercicios propuestos por cada módulo.
* Incorporar diagramas simples de flujo.
* Agregar GitHub Actions para validar compilación.
* Crear paquetes Java consistentes para cada ejemplo.

## Estado del proyecto

Proyecto educativo en desarrollo, orientado a practicar características modernas de Java mediante ejemplos simples y progresivos.

