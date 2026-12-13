# SportNews

## descripcion del proyecto
SportNews es una aplicacion de consola desarrollada en java que permite gestionar una redaccion de noticias deportivas.

La aplicacion  permite registrar, eliminar redactores,añadir y eliminar noticias, consultar las noticias asociadas a cada redactor calcular el precio y la puntuacion de cada noticia segun unas reglas establecidas.

## Objetivos de aprendizaje 
El objetivo principal del proyecto es practicar los conceptos fundamentales de la  programacion  orientada a objetos en Java:

* Herencia.
* Polimorfismo.
* Clases Abstractas.
* Encapsulacion.
* Atributos static y final.
* Relaciones entre objetos.
* Gestion de colecciones mediante ArraysList.

### Tipos de noticias 

La aplicacion permite gestionar  cinco tipos de noticias deportivas:
* **Futbol**: competicion , club y jugador.
* **Baloncesto**: competicion y club.
* **Tenis:** competicion y jugadores.
* **Formula 1**: escuderia.
* **Motociclismo**: equipo.

Todas las noticias comparten una estructura comun definida en la clase abstracta News. Cada tipo de noticia implementa sus propios calculos de precio y puntuacion

### Funcionalidades

La aplicacion  dispone de un menu de consola con las siguientes opciones:

1. Registrar un redactor.
2. Eliminar un redactor.
3. Añadir una noticia a un redactor.
4. Eliminar una noticia.
5. Mostrar todas la noticias de un redactor.
6. Calcular la puntuacion de las noticias de un redactor.
7. Calcular el precio de las noticias de un redactor,
8. salir de la aplicacion.

Cada redactor puede tener asociadas varias noticias.

### Estructuras  y clases principales

* Reporter: representa un redactor.Contiene sus datos y una coleccion de noticias. Permite añadir,consultar, y eliminar noticias. El DNI es inmutable y el sueldo es compartido por todo los redactores.
* News: clase abstracta que define las caracteristicas comunes de todas las noticias y los metodos para calcular su precio y puntuacion.
* FootballNews: representa una noticia de futbol.
* BasketballNews: representa una noticia de baloncesto.
* TennisNews: representa una noticia de tenis.
* Formula1News: representa una noticia de formula 1.
* MotorcyclingNews: representa una noticia de motociclismo.
* Main: clase principal. contiene el metodo main(), inicializa la coleccion de redactores y gestiona el menu de la aplicacion.


## Reglas de calculo.

### Precio de noticias

#### Tipo de noticia y precio:

**Futbol**: 300 € de base. +100 € si es Champions League. +100 € si habla del Barcelona o del Madrid. +50 € si menciona a Ferran Torres o Benzema.

**Baloncesto**: 250 € de base. +75 € si es Euroliga. +75 € si habla del Barcelona o del Madrid.

**Tenis**: 150 € de base. +100 € si aparece Federer, Nadal o Djokovic.

**Formula 1**:100 € de base. +50 € si la escuderia es Ferrari o Mercedes.

**Motociclismo**:100 € de base. +50 € si el equipo es Honda o Yamaha.

### Puntuacion de las noticias

#### Tipo de noticia y sus puntuacion:
**Futbol**: 5 puntos de base. +3 si es Champions League. +2 si es Liga. +1 si es Barcelona o Madrid. +1 si menciona a Ferran Torres o Benzema.

**Baloncesto**: 4 puntos de base. +3 si es Euroliga. +2 si es ACB. +1 si es Barcelona o Madrid.

**Tenis**: 4 puntos de base. +3 si aparece Federer, Nadal o Djokovic.

**Formula 1**:4 puntos de base. +2 si es Ferrari o Mercedes.

**Motociclismo**:3 puntos de base. +3 si el equipo es Honda o Yamaha.

### Tecnologias y herramientas

* Java
* JDK (Java Development Kit).
* IntelliJ IDEA como entorno de desarrollo.

### Instalación y ejecución

1. Abrir el proyecto con IntelliJ IDEA.
2. Localizar la clase Main.
3. Ejecutar el metodo main().
4. Utilizar el menu de la consola para interactuar con la aplicacion.
5. Seleccionar la opción 8 para salir.

### Almacenamiento de datos

Los datos se mantienen en memoria durante la ejecución del programa. No se utiliza una base de datos ni almacenamiento en archivos.

#### Pruebas realizadas

Se han comprobado manualmente las opciones del menu  mediante ejecuciones en la consola:

* Registro y eliminación de redactores.
* Validación de los datos obligatorios del redactor.
* Incorporación de los cinco tipos de noticias.
* Eliminación de noticias.
* Consulta de las noticias de un redactor.
* Cálculo de las puntuaciones.
* Cálculo de los precios.
* Salida de la aplicación.









