# ArrowFix

Proyecto base de Spigot 1.8.8 con package `dev.renso.arrowfix`.

## Contenido
- `src/main/java/dev/renso/arrowfix/ArrowFix.java` - Clase principal.
- `src/main/java/dev/renso/arrowfix/ArrowListener.java` - Listener de ejemplo (elimina flechas al impactar).
- `src/main/resources/plugin.yml` - Metadatos del plugin.
- `pom.xml` - Configuración Maven para compilar con Spigot 1.8.8.

## Requisitos
- Java 8 (JDK 1.8)
- Maven

## Compilar
1. Ejecuta:
   ```
   mvn clean package
   ```
2. El JAR resultante estará en `target/arrowfix-1.0.0.jar`.

## Instalar en servidor
- Copia el JAR a la carpeta `plugins/` de tu servidor Spigot 1.8.8 y arranca el servidor.

## Nota
Este repositorio es un esqueleto. Cambia la lógica del listener según lo que quieras "arreglar" con las flechas.
