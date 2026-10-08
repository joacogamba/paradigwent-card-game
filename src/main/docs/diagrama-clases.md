## 1. Vista general del modelo

```mermaid
classDiagram

class Carta {
    <<abstract>>
}

class Efecto {
    <<interface>>
}

Carta <|-- CartaCriatura
Carta <|-- CartaClima
Carta <|-- CartaEfecto

Efecto <|.. RobarCartas

CartaEfecto --> "1" Efecto : efecto

Partida "1" *-- "2" Jugador : jugador / computadora
Partida "1" *-- "1" Tablero : tablero
Partida "1" *-- "1" Ronda : rondaActual

Ronda --> "1" Jugador : jugador
Ronda --> "1" Jugador : computadora
Ronda --> "1" Jugador : jugadorActual

Jugador --> "1" Mazo : mazo
Jugador --> "1" Mano : mano
Jugador --> "1" Descarte : descarte

Mazo --> "0..*" Carta : cartas
Mano --> "0..*" Carta : cartas
Descarte --> "0..*" Carta : cartas

Tablero --> "0..*" Jugador : claves de campos
Tablero --> "0..*" CampoJugador : valores de campos
Tablero --> "0..1" CartaClima : cartaClimaActual

CampoJugador "1" *-- "3" LineaAtaque : lineas
LineaAtaque --> "0..*" CartaCriatura : criaturas
```


## 2. Cartas y efectos

```mermaid
classDiagram

class Carta {
    <<abstract>>
    -String nombre
    -Faccion faccion
    +getNombre() String
    +getFaccion() Faccion
    +jugar(Tablero tablero, Jugador jugador) void*
}

class CartaCriatura {
    -int fuerza
    -TipoAtaque tipoAtaque
    +getFuerza() int
    +getTipoAtaque() TipoAtaque
    +jugar(Tablero tablero, Jugador jugador) void
}

class CartaClima {
    +jugar(Tablero tablero, Jugador jugador) void
}

class CartaEfecto {
    -Efecto efecto
    +jugar(Tablero tablero, Jugador jugador) void
}

class Faccion {
    <<enumeration>>
    REINOS_DEL_NORTE
    MONSTRUOS
    NILFGAARD
}

class TipoAtaque {
    <<enumeration>>
    CUERPO_A_CUERPO
    DISTANCIA
    ASEDIO
}

class Efecto {
    <<interface>>
    +aplicar(Jugador jugador) void
}

class RobarCartas {
    +aplicar(Jugador jugador) void
}

Carta <|-- CartaCriatura
Carta <|-- CartaClima
Carta <|-- CartaEfecto

Efecto <|.. RobarCartas

CartaEfecto --> "1" Efecto : efecto

Carta ..> Faccion : tipo
CartaCriatura ..> TipoAtaque : tipo

Carta ..> Tablero : jugar
Carta ..> Jugador : jugar

Efecto ..> Jugador : aplicar
RobarCartas ..> Jugador : tomarCarta
```


## 3. Jugador y sus cartas

```mermaid
classDiagram

class Carta {
    <<abstract>>
}

class Jugador {
    ~int VIDAS = 3
    -int vidas
    -Mazo mazo
    -Mano mano
    -Descarte descarte

    +descartarCartas(List~? extends Carta~ cartas) void
    +tomarCarta() void
    +seleccionarCarta(Carta carta) void
    +verVidas() int
    +perderVida() void
    +sigueEnJuego() boolean
}

class Mazo {
    -ArrayList~Carta~ cartas

    +agregarCarta(Carta carta) void
    +barajar() void
    +estaVacio() boolean
    +cantidadCartas() int
    +robarCarta() Carta
}

class Mano {
    -ArrayList~Carta~ cartas

    +agregarCarta(Carta carta) void
    +sacarCarta(Carta carta) void
    +cantidadCartas() int
    +estaVacia() boolean
    +getCartas() List~Carta~
}

class Descarte {
    -ArrayList~Carta~ cartas

    +agregarCarta(Carta carta) void
    +sacarCarta(Carta carta) Carta
}

Jugador --> "1" Mazo : mazo
Jugador --> "1" Mano : mano
Jugador --> "1" Descarte : descarte

Mazo --> "0..*" Carta : cartas
Mano --> "0..*" Carta : cartas
Descarte --> "0..*" Carta : cartas

Jugador ..> Carta : parametros
```


## 4. Tablero y líneas de ataque

```mermaid
classDiagram

class Tablero {
    -CartaClima cartaClimaActual
    -Map~Jugador, CampoJugador~ campos

    +agregarCriatura(Jugador jugador, CartaCriatura criatura) void
    +retirarCriaturas(Jugador jugador) List~CartaCriatura~
    +calcularFuerzaTotal(Jugador jugador) int
    +jugarCriatura(Jugador jugador, CartaCriatura criatura) void
    +jugarClima(CartaClima clima) void
}

class CampoJugador {
    -Map~TipoAtaque, LineaAtaque~ lineas

    +agregarCriatura(CartaCriatura criatura) void
    +retirarTodasLasCriaturas() List~CartaCriatura~
    +calcularFuerzaMilitar() int
}

class LineaAtaque {
    -TipoAtaque tipo
    -List~CartaCriatura~ criaturas

    +agregarCriatura(CartaCriatura criatura) void
    +eliminarCriatura(CartaCriatura criatura) CartaCriatura
    +retirarTodas() List~CartaCriatura~
    +calcularFuerza() int
    +getTipo() TipoAtaque
}

Tablero --> "0..*" Jugador : claves de campos
Tablero --> "0..*" CampoJugador : valores de campos
Tablero --> "0..1" CartaClima : cartaClimaActual

CampoJugador "1" *-- "3" LineaAtaque : lineas
LineaAtaque --> "0..*" CartaCriatura : criaturas

LineaAtaque ..> TipoAtaque : tipo
CampoJugador ..> TipoAtaque : clave / valores
CampoJugador ..> CartaCriatura : agregar / retirar

Tablero ..> CartaCriatura : agregar / jugar / retirar
```


## 5. Partida y ronda

```mermaid
classDiagram

class Carta {
    <<abstract>>
}

class Partida {
    -Jugador jugador
    -Jugador computadora
    -Tablero tablero
    -Ronda rondaActual
    -int numeroRonda

    +iniciarPartida() void
    +iniciarNuevaRonda() void
    +jugarCarta(Jugador jugador, Carta carta) void
    +pasar(Jugador jugador) void
    +finalizarRonda() void
    +resolverGanadorRonda() void
    +terminoPartida() boolean
    +obtenerGanador() Jugador
}

class Ronda {
    -Jugador jugador
    -Jugador computadora
    -Jugador jugadorActual
    -boolean pasoJugador
    -boolean pasoComputadora

    -definirJugadorQueEmpieza() void

    +getJugadorActual() Jugador
    +cambiarTurno() void
    +pasar(Jugador player) void
    +terminoRonda() boolean
    +paso(Jugador player) boolean
}

Partida "1" *-- "2" Jugador : jugador / computadora
Partida "1" *-- "1" Tablero : tablero
Partida "1" *-- "1" Ronda : rondaActual

Ronda --> "1" Jugador : jugador
Ronda --> "1" Jugador : computadora
Ronda --> "1" Jugador : jugadorActual

Partida ..> Carta : jugarCarta
Partida ..> CartaCriatura : finalizarRonda
Partida ..> Mazo : crea
Partida ..> Mano : crea
Partida ..> Descarte : crea
```
