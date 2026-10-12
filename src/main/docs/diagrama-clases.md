# Diagrama de clases

## Cartas

```mermaid
classDiagram

class Carta {
    <<abstract>>
    -String id
    -String nombre
    -Faccion faccion
    +getId() String
    +getNombre() String
    +getFaccion() Faccion
    +getDescripcion() String
    +getDescripcion(CartaClima clima) String
    +jugar(ContextoJugada contexto) void*
    +getTipoObjetivo() TipoObjetivo
    +permiteObjetivo(Jugador jugador, Jugador propietario) boolean
    +validarJugada(ContextoJugada contexto) void
}

class CartaCriatura {
    -int fuerza
    -TipoAtaque tipoAtaque
    +getFuerza() int
    +getTipoAtaque() TipoAtaque
    +getDescripcion() String
    +getDescripcion(CartaClima clima) String
    +jugar(ContextoJugada contexto) void
    +duplicarFuerza() void
}

class CartaCriaturaEspecial {
    -Efecto habilidad
    +getDescripcion() String
    +getTipoObjetivo() TipoObjetivo
    +permiteObjetivo(Jugador jugador, Jugador propietario) boolean
    +validarJugada(ContextoJugada contexto) void
    +jugar(ContextoJugada contexto) void
}

class CartaEfecto {
    -Efecto efecto
    +getDescripcion() String
    +getTipoObjetivo() TipoObjetivo
    +permiteObjetivo(Jugador jugador, Jugador propietario) boolean
    +validarJugada(ContextoJugada contexto) void
    +jugar(ContextoJugada contexto) void
}

class CartaClima {
    -EfectoClima efecto
    +getDescripcion() String
    +modificarFuerza(TipoAtaque tipoLinea, int fuerzaOriginal) int
    +jugar(ContextoJugada contexto) void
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
    -String nombre
    +getNombre() String
}

Carta <|-- CartaCriatura
CartaCriatura <|-- CartaCriaturaEspecial
Carta <|-- CartaEfecto
Carta <|-- CartaClima
Carta --> Faccion
CartaCriatura --> TipoAtaque
CartaCriaturaEspecial --> "1" Efecto : habilidad
CartaEfecto --> "1" Efecto : efecto
CartaClima --> "1" EfectoClima : efecto
Carta ..> ContextoJugada
Carta ..> TipoObjetivo
Carta ..> Jugador : permiteObjetivo
```

## Efectos

```mermaid
classDiagram

class Efecto {
    <<interface>>
    +getDescripcion() String
    +getTipoObjetivo() TipoObjetivo
    +permiteObjetivo(Jugador jugador, Jugador propietario) boolean
    +validar(ContextoJugada contexto) void
    +aplicar(ContextoJugada contexto) void
}

class RobarCartas {
    +getDescripcion() String
    +getTipoObjetivo() TipoObjetivo
    +validar(ContextoJugada contexto) void
    +aplicar(ContextoJugada contexto) void
}

class EliminarCarta {
    +getDescripcion() String
    +getTipoObjetivo() TipoObjetivo
    +permiteObjetivo(Jugador jugador, Jugador propietario) boolean
    +validar(ContextoJugada contexto) void
    +aplicar(ContextoJugada contexto) void
}

class ResucitarCarta {
    +getDescripcion() String
    +getTipoObjetivo() TipoObjetivo
    +validar(ContextoJugada contexto) void
    +aplicar(ContextoJugada contexto) void
}

class DuplicarFuerzaCriatura {
    +getDescripcion() String
    +getTipoObjetivo() TipoObjetivo
    +permiteObjetivo(Jugador jugador, Jugador propietario) boolean
    +validar(ContextoJugada contexto) void
    +aplicar(ContextoJugada contexto) void
}

class DuplicarFuerzaLinea {
    +getDescripcion() String
    +getTipoObjetivo() TipoObjetivo
    +permiteObjetivo(Jugador jugador, Jugador propietario) boolean
    +validar(ContextoJugada contexto) void
    +aplicar(ContextoJugada contexto) void
}

Efecto <|.. RobarCartas
Efecto <|.. EliminarCarta
Efecto <|.. ResucitarCarta
Efecto <|.. DuplicarFuerzaCriatura
Efecto <|.. DuplicarFuerzaLinea
Efecto ..> ContextoJugada
Efecto ..> TipoObjetivo
Efecto ..> Jugador : permiteObjetivo
```

## Clima

```mermaid
classDiagram

class EfectoClima {
    <<interface>>
    +getDescripcion() String
    +aplicar(ContextoJugada contexto, CartaClima carta) void
    +modificarFuerza(TipoAtaque tipoLinea, int fuerzaOriginal) int
}

class Escarcha {
    +getDescripcion() String
    +modificarFuerza(TipoAtaque tipoLinea, int fuerzaOriginal) int
}

class Niebla {
    +getDescripcion() String
    +modificarFuerza(TipoAtaque tipoLinea, int fuerzaOriginal) int
}

class Lluvia {
    +getDescripcion() String
    +modificarFuerza(TipoAtaque tipoLinea, int fuerzaOriginal) int
}

class Despejado {
    +getDescripcion() String
    +aplicar(ContextoJugada contexto, CartaClima carta) void
    +modificarFuerza(TipoAtaque tipoLinea, int fuerzaOriginal) int
}

EfectoClima <|.. Escarcha
EfectoClima <|.. Niebla
EfectoClima <|.. Lluvia
EfectoClima <|.. Despejado
CartaClima --> "1" EfectoClima
EfectoClima ..> ContextoJugada
EfectoClima ..> TipoAtaque
```

## Jugador y cartas disponibles

```mermaid
classDiagram

class Jugador {
    ~int VIDAS
    -int vidas
    -Mazo mazo
    -Mano mano
    -Descarte descarte
    +prepararManoInicial() void
    +verCartasMano() List~Carta~
    +verCartasDescarte() List~Carta~
    +cantidadCartasEnMano() int
    +descartarCartas(List~? extends Carta~ cartas) void
    +tomarCarta() void
    +seleccionarCarta(Carta carta) void
    +verVidas() int
    +perderVida() void
    +sigueEnJuego() boolean
    +tomarCartaDescarte(Carta carta) void
    +puedeRobarCarta() boolean
    +tieneCartaEnDescarte(Carta carta) boolean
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
    +contieneCarta(Carta carta) boolean
    +verCartas() List~Carta~
}

Jugador --> "1" Mazo : mazo
Jugador --> "1" Mano : mano
Jugador --> "1" Descarte : descarte
Mazo --> "0..*" Carta : cartas
Mano --> "0..*" Carta : cartas
Descarte --> "0..*" Carta : cartas
```

## Tablero

```mermaid
classDiagram

class Tablero {
    -CartaClima cartaClimaActual
    -Jugador jugadorClimaActual
    +retirarCriaturas(Jugador jugador) List~CartaCriatura~
    +calcularFuerzaTotal(Jugador jugador) int
    +getCartaClimaActual() CartaClima
    +jugarCriatura(Jugador jugador, CartaCriatura criatura) void
    +jugarClima(CartaClima nuevoClima, Jugador jugador) void
    +retirarCriatura(Jugador jugador, CartaCriatura criatura) CartaCriatura
    +contieneCriatura(Jugador jugador, CartaCriatura criatura) boolean
    +contieneLinea(Jugador jugador, LineaAtaque linea) boolean
    +limpiarClima() void
    +obtenerLinea(Jugador jugador, TipoAtaque tipo) LineaAtaque
}

class CampoJugador {
    +agregarCriatura(CartaCriatura criatura) void
    +retirarTodasLasCriaturas() List~CartaCriatura~
    +calcularFuerzaMilitar(CartaClima clima) int
    +retirarCriatura(CartaCriatura criatura) CartaCriatura
    +contieneCriatura(CartaCriatura criatura) boolean
    +contieneLinea(LineaAtaque linea) boolean
    +obtenerLinea(TipoAtaque tipo) LineaAtaque
}

class LineaAtaque {
    -TipoAtaque tipo
    -List~CartaCriatura~ criaturas
    +verCriaturas() List~CartaCriatura~
    +agregarCriatura(CartaCriatura criatura) void
    +retirarTodas() List~CartaCriatura~
    +calcularFuerza(CartaClima clima) int
    +getTipo() TipoAtaque
    +sacarCriatura(CartaCriatura criatura) CartaCriatura
    +contieneCriatura(CartaCriatura criatura) boolean
    +duplicarFuerza() void
}

Tablero "1" *-- "2" CampoJugador : campos
Tablero --> "2" Jugador : propietarios de campos
Tablero --> "0..1" CartaClima : cartaClimaActual
Tablero --> "0..1" Jugador : jugadorClimaActual
CampoJugador "1" *-- "3" LineaAtaque : lineas
LineaAtaque --> TipoAtaque : tipo
LineaAtaque --> "0..*" CartaCriatura : criaturas
CampoJugador ..> CartaClima : calcularFuerzaMilitar
LineaAtaque ..> CartaClima : calcularFuerza
```

## Partida y turnos

```mermaid
classDiagram

class Partida {
    -Jugador jugador1
    -Jugador jugador2
    -Tablero tablero
    -Ronda rondaActual
    -int numeroRonda
    -Jugador jugadorRendido
    +iniciarPartida(Mazo mazo1, Mazo mazo2) void
    +iniciarNuevaRonda() void
    +jugarCarta(Jugador jugador, Carta carta) void
    +jugarCarta(Jugador jugador, Carta carta, Carta cartaDescarteObjetivo) void
    +jugarCarta(Jugador jugador, Carta carta, CartaCriatura criaturaObjetivo, Jugador jugadorObjetivo) void
    +jugarCarta(Jugador jugador, Carta carta, Jugador juagdorObjetivo, LineaAtaque lineaObjetivo) void
    +pasar(Jugador jugador) void
    +finalizarRonda() void
    +rendirse(Jugador jugador) void
    +terminoPartida() boolean
    +obtenerGanador() Jugador
    +getNumeroRonda() int
    +getJugadorActual() Jugador
    +getJugador1() Jugador
    +getJugador2() Jugador
    +getTablero() Tablero
}

class Ronda {
    -Jugador jugador1
    -Jugador jugador2
    -Jugador jugadorActual
    -boolean pasoJugador1
    -boolean pasoJugador2
    +getJugadorActual() Jugador
    +cambiarTurno() void
    +pasar(Jugador player) void
    +terminoRonda() boolean
    +paso(Jugador player) boolean
}

Partida "1" *-- "2" Jugador : jugador1 y jugador2
Partida "1" *-- "1" Tablero : tablero
Partida "1" *-- "1" Ronda : rondaActual
Partida --> "0..1" Jugador : jugadorRendido
Ronda --> "2" Jugador : participantes
Ronda --> "1" Jugador : jugadorActual
Partida ..> ContextoJugada : crea
Partida ..> Carta : jugarCarta
Partida ..> Mazo : iniciarPartida
```

## Contexto y objetivos

```mermaid
classDiagram

class ContextoJugada {
    -Jugador jugador
    -Tablero tablero
    -Jugador jugadorObjetivo
    -CartaCriatura criaturaObjetivo
    -LineaAtaque lineaObjetivo
    -Carta cartaDescarteObjetivo
    +getJugador() Jugador
    +getTablero() Tablero
    +getCriaturaObjetivo() CartaCriatura
    +getJugadorObjetivo() Jugador
    +getLineaObjetivo() LineaAtaque
    +getCartaDescarteObjetivo() Carta
    +ContextoJugada(Jugador jugador, Tablero tablero)
    +ContextoJugada(Jugador jugador, Tablero tablero, Jugador jugadorObjetivo, CartaCriatura criaturaObjetivo)
    +ContextoJugada(Jugador jugador, Tablero tablero, Jugador jugadorObjetivo, LineaAtaque lineaObjetivo)
    +ContextoJugada(Jugador jugador, Tablero tablero, Carta cartaDescarteObjetivo)
}

class TipoObjetivo {
    <<enumeration>>
    NINGUNO
    CRIATURA
    LINEA
    CARTA_DESCARTE
}

ContextoJugada --> "1" Jugador : jugador
ContextoJugada --> "1" Tablero : tablero
ContextoJugada --> "0..1" Jugador : jugadorObjetivo
ContextoJugada --> "0..1" CartaCriatura : criaturaObjetivo
ContextoJugada --> "0..1" LineaAtaque : lineaObjetivo
ContextoJugada --> "0..1" Carta : cartaDescarteObjetivo
Carta ..> TipoObjetivo
Efecto ..> TipoObjetivo
```

## Carga de mazos

```mermaid
classDiagram

class CargadorMazos {
    -Gson gson
    +leerDefinicion(String nombreArchivo) JsonObject
    +cargarMazo(String nombreArchivo) Mazo
}

class FabricaCartas {
    -FabricaEfectos fabricaEfectos
    +crearCarta(JsonObject datos, Faccion faccion) Carta
}

class FabricaEfectos {
    +crearEfecto(String nombre) Efecto
    +crearClima(String nombre) EfectoClima
}

CargadorMazos ..> FabricaCartas : crea
CargadorMazos ..> Mazo : crea
FabricaCartas "1" *-- "1" FabricaEfectos : fabricaEfectos
FabricaCartas ..> Faccion
FabricaCartas ..> CartaCriatura : crea
FabricaCartas ..> CartaCriaturaEspecial : crea
FabricaCartas ..> CartaEfecto : crea
FabricaCartas ..> CartaClima : crea
FabricaEfectos ..> RobarCartas : crea
FabricaEfectos ..> EliminarCarta : crea
FabricaEfectos ..> ResucitarCarta : crea
FabricaEfectos ..> DuplicarFuerzaCriatura : crea
FabricaEfectos ..> DuplicarFuerzaLinea : crea
FabricaEfectos ..> Escarcha : crea
FabricaEfectos ..> Niebla : crea
FabricaEfectos ..> Lluvia : crea
FabricaEfectos ..> Despejado : crea
```

## Pantallas y audio

```mermaid
classDiagram

class App {
    +start(Stage stage) void
    +main(String[] args) void$
}

class Navegacion {
    ~crearPartida() Partida
    +iniciarJuego(Stage stage) void
    +mostrarResultados(Stage stage, Partida partida) void
    +mostrarMenu(Stage stage) void
}

class MenuControlador {
    -ReproductorMusica musicaMenu
    -Navegacion navegacion
    -iniciarJuego(ActionEvent evento) void
    -salir() void
}

class TableroControlador {
    -Partida partida
    -SeleccionObjetivo seleccionPendiente
    -Jugador jugadorVisible
    -int rondaVisible
    -ReproductorMusica musicaPartida
    -ReproductorMusica sonidoClima
    -CartaClima climaConSonido
    -ReproductorMusica sonidoCarta
    -Navegacion navegacion
    +detenerMusica() void
    +setPartida(Partida partida) void
    -mostrarPantallaTurno() void
    -comenzarTurno() void
    -pasarTurno() void
    -rendirse() void
    -jugarCartaSeleccionada(Carta carta) void
    -cancelarSeleccion() void
    -seleccionarCriatura(CartaCriatura criatura, Jugador propietario) void
    -mostrarSelectorDescarte() void
    -seleccionarLinea(LineaAtaque linea, Jugador propietario) void
    -mostrarLinea(Jugador jugador, TipoAtaque tipo, HBox contenedor) void
    -actualizarSonidoClima(CartaClima clima) void
    -actualizarVista() void
}

class ResultadosControlador {
    -ReproductorMusica musicaGanador
    -Navegacion navegacion
    +mostrarResultado(Partida partida) void
    -jugarDeNuevo(ActionEvent evento) void
    -volverAlMenu(ActionEvent evento) void
}

class ReproductorMusica {
    -MediaPlayer reproductor
    +reproducirUnaVez() void
    +reproducirDesdeInicio() void
    +reproducir() void
    +detener() void
    +cerrar() void
}

Application <|-- App
App ..> MenuControlador : Menu.fxml
Navegacion ..> CargadorMazos
Navegacion ..> Partida : crea
Navegacion ..> MenuControlador : Menu.fxml
Navegacion ..> TableroControlador : Tablero.fxml
Navegacion ..> ResultadosControlador : Resultados.fxml
MenuControlador --> "1" Navegacion
TableroControlador --> "1" Navegacion
ResultadosControlador --> "1" Navegacion
TableroControlador --> "1" Partida
TableroControlador --> "0..1" Jugador : jugadorVisible
TableroControlador --> "0..1" SeleccionObjetivo : seleccionPendiente
TableroControlador ..> SelectorDescarte
TableroControlador ..> VistaCarta
ResultadosControlador ..> Partida
MenuControlador --> "0..1" ReproductorMusica : musicaMenu
TableroControlador --> "0..3" ReproductorMusica : musica y efectos
ResultadosControlador --> "0..1" ReproductorMusica : musicaGanador
ReproductorMusica --> "1" MediaPlayer : reproductor
```

## Selección y vista de cartas

```mermaid
classDiagram

class SeleccionObjetivo {
    -Carta carta
    -Jugador jugador
    +getCarta() Carta
    +getTipoObjetivo() TipoObjetivo
    +permiteObjetivo(Jugador propietario) boolean
    +seleccionarCriatura(Partida partida, CartaCriatura criatura, Jugador propietario) void
    +verCartasDescarte() List~Carta~
    +seleccionarLinea(Partida partida, LineaAtaque linea, Jugador propietario) void
    +seleccionarCartaDescarte(Partida partida, Carta cartaObjetivo) void
}

class SelectorDescarte {
    +mostrar(Window propietario, List~Carta~ cartas) Optional~Carta~
}

class VistaCarta {
    ~double ANCHO$
    ~double ALTO$
    ~VistaCarta(Carta carta)
    ~VistaCarta(Carta carta, CartaClima clima)
}

class CatalogoImagenes {
    +obtenerRuta(Carta carta) String
}

SeleccionObjetivo --> "1" Carta : carta
SeleccionObjetivo --> "1" Jugador : jugador
SeleccionObjetivo ..> Partida : jugarCarta
SeleccionObjetivo ..> TipoObjetivo
SeleccionObjetivo ..> CartaCriatura
SeleccionObjetivo ..> LineaAtaque
SelectorDescarte ..> Carta
SelectorDescarte ..> VistaCarta
VBox <|-- VistaCarta
VistaCarta ..> Carta : imagen y descripcion
VistaCarta ..> CartaClima : descripcion con clima
VistaCarta ..> CatalogoImagenes
VistaCarta ..> Tooltip : ampliacion
CatalogoImagenes ..> Carta : obtenerRuta
```
