# 📚 Ejercicio de Programación Orientada a Objetos en Java – Clase Libro

## 📖 Descripción

Este proyecto consiste en un ejercicio práctico de **Programación Orientada a Objetos (POO) en Java** donde se modela una clase llamada **Libro**.
El programa permite crear objetos que representan libros, mostrar su información en pantalla y comparar cuál de ellos tiene **mayor número de páginas**.

El ejercicio aplica varios conceptos fundamentales de la programación orientada a objetos como **clases, objetos, encapsulamiento, constructores, métodos getter y setter, sobrescritura de métodos y uso de condicionales**.

---

## 🎯 Objetivo del ejercicio

El objetivo principal del ejercicio es comprender y aplicar los conceptos básicos de **POO en Java** mediante la creación de una clase que represente una entidad del mundo real (un libro) y realizar operaciones básicas con sus atributos.

Las tareas principales fueron:

* Crear una clase **Libro** con sus atributos.
* Implementar métodos **getter y setter** para acceder y modificar los datos.
* Crear un **constructor** para inicializar los objetos.
* Sobrescribir el método **toString()** para mostrar la información del libro.
* Crear dos objetos de tipo **Libro** en la clase principal.
* Comparar el número de páginas de ambos libros mediante una **estructura condicional**.

---

## 🧱 Conceptos de Programación Orientada a Objetos utilizados

### 1. Clases

Una **clase** es una plantilla o modelo que define las propiedades y comportamientos de un objeto.

En este ejercicio se crea la clase:

`Libro`

Esta clase representa un libro con sus características principales.

---

### 2. Objetos

Un **objeto** es una instancia de una clase.

En el método `main` se crean dos objetos:

* Un objeto que representa el libro *Don Quijote de la Mancha*
* Un objeto que representa el libro *El Principito*

Ejemplo de instanciación:

```java
Libro libro = new Libro("Don Quijote de la Mancha", "Miguel de Cervantes", "6767667", 1000);
Libro libro2 = new Libro("El Principito", "Antoine de Saint-Exupery", "355565", 112);
```

Cada objeto contiene sus propios valores para los atributos definidos en la clase.

---

### 3. Atributos

Los **atributos** representan las características de un objeto.

En la clase `Libro` se definieron los siguientes atributos:

* `isbn` → Identificador único del libro
* `titulo` → Nombre del libro
* `autor` → Autor del libro
* `numeroDePaginas` → Cantidad de páginas

```java
private String isbn;
private String titulo;
private String autor;
private int numeroDePaginas;
```

Estos atributos fueron declarados como **private** para aplicar el principio de encapsulamiento.

---

### 4. Encapsulamiento

El **encapsulamiento** consiste en restringir el acceso directo a los atributos de una clase y permitir su manipulación únicamente mediante métodos públicos.

En este ejercicio los atributos son privados y se accede a ellos mediante:

* **Getters** → para obtener el valor
* **Setters** → para modificar el valor

Ejemplo:

```java
public String getTitulo() {
    return titulo;
}

public void setTitulo(String titulo) {
    this.titulo = titulo;
}
```

Esto ayuda a mantener un mejor control sobre los datos del objeto.

---

### 5. Constructor

Un **constructor** es un método especial que se ejecuta cuando se crea un objeto de una clase.

Su función es **inicializar los atributos del objeto**.

En este ejercicio se creó el siguiente constructor:

```java
public Libro(String titulo, String autor, String isbn, int numeroPaginas){
    this.titulo = titulo;
    this.autor = autor;
    this.isbn = isbn;
    this.numeroDePaginas = numeroPaginas;
}
```

La palabra clave `this` se utiliza para referirse a los atributos de la clase.

---

### 6. Métodos Getter y Setter

Los métodos **getter** y **setter** permiten acceder y modificar los atributos de una clase de forma controlada.

Ejemplo de getter:

```java
public int getNumeroDePaginas() {
    return numeroDePaginas;
}
```

Ejemplo de setter:

```java
public void setNumeroDePaginas(int numeroDePaginas) {
    this.numeroDePaginas = numeroDePaginas;
}
```

---

### 7. Sobrescritura del método toString()

El método `toString()` se sobrescribe para mostrar la información del objeto de forma legible cuando se imprime.

```java
@Override
public String toString() {
    return "El libro: "+titulo+" con ISBN: "+isbn+" creado por el autor: "+autor+" tiene "+numeroDePaginas+" paginas";
}
```

Esto permite imprimir directamente el objeto con:

```java
System.out.println(libro);
```

---

### 8. Uso de condicionales

El programa utiliza una **estructura condicional `if-else`** para comparar el número de páginas de los dos libros.

```java
if (libro.getNumeroDePaginas() > libro2.getNumeroDePaginas()) {
    System.out.println("El libro con mas paginas es: "+libro.getTitulo());
}else{
    System.out.println("El libro con mas paginas es: "+libro2.getTitulo());
}
```

Esta condición evalúa cuál libro tiene más páginas y muestra el resultado en pantalla.

---

## ▶️ Funcionamiento del programa

1. Se crean dos objetos de tipo **Libro** con diferentes valores.
2. Se imprime la información de cada libro utilizando el método `toString()`.
3. Se comparan las páginas de ambos libros.
4. El programa muestra cuál de los dos tiene **mayor cantidad de páginas**.

---

## 💻 Ejemplo de salida del programa

```
El libro: Don Quijote de la Mancha con ISBN: 6767667 creado por el autor: Miguel de Cervantes tiene 1000 paginas
El libro: El Principito con ISBN: 355565 creado por el autor: Antoine de Saint-Exupery tiene 112 paginas
El libro con mas paginas es: Don Quijote de la Mancha
```

---

## 🧠 Conclusión

Este ejercicio permite practicar los fundamentos de **Programación Orientada a Objetos en Java**, aplicando conceptos esenciales como:

* Modelado de clases
* Creación de objetos
* Encapsulamiento
* Constructores
* Métodos getter y setter
* Sobrescritura de métodos
* Uso de estructuras condicionales

Además, demuestra cómo representar entidades del mundo real dentro de un programa y manipular sus datos mediante objetos.
