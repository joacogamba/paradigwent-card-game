# Paradigwent

**Trabajo Práctico – FIUBA**

**Materia:** Paradigmas de Programacion  
**Docentes:** Diego Essaya, Santiago Maraggi  
**Corrector:** Dante Finci

**Integrantes:**
- Joaquin Gambatese, 114299
- Bruno Diaz, 114380

## Descripción

Paradigwent es un juego de cartas por turnos inspirado en *Gwent*, desarrollado en Java utilizando Programación Orientada a Objetos.

El objetivo es ganar rondas acumulando la mayor fuerza posible mediante cartas de criaturas, clima y efectos especiales. 
Cada jugador dispone de un mazo perteneciente a una de las tres facciones disponibles: Reinos del Norte, Monstruos o Nilfgaard.

El juego cuenta con una interfaz gráfica desarrollada en JavaFX y utiliza archivos JSON para definir los mazos.

## Requisitos y ejecución

Para ejecutar el juego es necesario contar con:

- Java JDK [versión]
- Maven

Desde la carpeta raíz del proyecto, ejecutar:

```bash
mvn javafx:run
```

*Verificar el comando según la configuración del proyecto.*

## Cómo jugar

Al comenzar una partida, cada jugador recibe diez cartas y comienza con tres vidas.

Los jugadores se turnan para jugar cartas o pasar. Las criaturas se colocan en una de las tres líneas de ataque: cuerpo a cuerpo, distancia o asedio. Las cartas de clima y efectos especiales modifican las condiciones del juego.

Cuando ambos jugadores pasan, termina la ronda y se compara la fuerza total de cada uno. El jugador con menor fuerza pierde una vida y, en caso de empate, ambos pierden una.

La partida termina cuando se cumple la condición de victoria establecida por el juego.

**Controles:**
- **Clic sobre una carta:** jugarla.
- **Pasar el mouse sobre una carta:** ver su descripción.
- **Clic sobre un objetivo:** seleccionarlo cuando una carta lo requiere.
- **Botón Pasar:** finalizar la participación en la ronda.
- **Botón Cancelar:** cancelar una selección.

## Diseño

El proyecto separa la lógica del juego (modelo) de la interfaz gráfica, aplicando conceptos de encapsulamiento, herencia y polimorfismo.

El diagrama de clases UML actualizado del modelo se encuentra en:

**docs/diagrama-clases.md**

## Recursos y licencias

Las ilustraciones y los sonidos utilizados fueron [generados / obtenidos de fuentes externas].

**Créditos de recursos externos:**

Las ilustraciones de las cartas, el tablero y los demás recursos gráficos del juego fueron generados mediante ChatGPT.

Los efectos de sonido y la música fueron obtenidos de Freesound.org.

Por ultimo, doy el link al drive que contiene los videos individuales de cada integrante:

https://drive.google.com/drive/folders/1hMP6Ptj78EaNlOtVjE09WeLtTXt18o0q?usp=sharing
