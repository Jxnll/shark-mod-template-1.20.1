# Mod tiburon Proyecto POOE

## Descripción del proyecto

Shark Mod es un mod desarrollado para Minecraft Java Edition 1.20.1 que incorpora una entidad acuática personalizada: un tiburón.

El objetivo del proyecto es implementar una criatura con modelo 3D, texturas, animaciones y comportamiento propio dentro del mundo de Minecraft, utilizando programación orientada a objetos.

## Características principales

- Entidad de tiburón personalizada.
- Modelo 3D y textura propios.
- Animaciones mediante GeckoLib.
- Movimiento y navegación acuática.
- Ataque cuerpo a cuerpo.
- Huevo de aparición personalizado.

## Tecnologías utilizadas

- **Lenguaje:** Java 17.
- **Videojuego:** Minecraft Java Edition 1.20.1.
- **Entorno de desarrollo:** IntelliJ IDEA.
- **Mod Loader:** Fabric.
- **Biblioteca de animaciones:** GeckoLib 4.4.
- **Modelado:** Blockbench.

## Estructura del proyecto

- `SharkEntity.java`: define el comportamiento, movimiento e inteligencia artificial del tiburón.
- `SharkMod.java`: registra la entidad, sus atributos y el huevo de aparición.
- `SharkModClient.java`: realiza la configuración del lado del cliente.
- `SharkRenderer.java`: se encarga de representar visualmente al tiburón.
- `SharkModel.java`: conecta el modelo, la textura y las animaciones.

## Programación orientada a objetos

En el desarrollo se aplicaron los siguientes conceptos:

- **Herencia:** la clase `SharkEntity` hereda de `WaterCreatureEntity`.
- **Encapsulamiento:** se utilizan atributos privados para proteger información interna de la entidad.
- **Polimorfismo:** se sobrescriben métodos heredados para personalizar el comportamiento del tiburón.
- **Abstracción:** se utilizan sistemas de navegación, movimiento y animación proporcionados por las bibliotecas de Minecraft y GeckoLib.

## Diagramas de flujo

### Modelo del tiburón

![Diagrama](imagenes/mermaid-diagram%281%29.png)

### Funcionamiento del tiburón

![Diagrama](imagenes/mermaid-diagram.png)
## Instalación

1. Instalar Minecraft Java Edition 1.20.1.
2. Instalar Fabric Loader compatible con Minecraft 1.20.1.
3. Instalar GeckoLib 4.4 para Fabric.
4. Colocar el archivo `sharkmod-1.0.0.jar` en la carpeta `mods`.
5. Iniciar Minecraft utilizando el perfil de Fabric.

## Objetivo académico

Este proyecto fue desarrollado como proyecto final de la materia, con el propósito de aplicar los conocimientos de programación orientada a objetos, organización de clases, uso de bibliotecas externas y desarrollo de funcionalidades dentro de un videojuego.

## Autor

Desarrollado por: Jenell

