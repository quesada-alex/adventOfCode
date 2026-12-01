# Advent of Code

Soluciones de [Advent of Code](https://adventofcode.com) en Kotlin. El proyecto Maven está en `advent/` y cada año tiene su paquete (`twentyThree`, `twentyFour`, …).

## Descargar el input desde la web

Cada usuario tiene un input distinto, así que la web solo lo entrega si estás identificado. `utils/WebUtils.kt` hace la petición usando tu **cookie de sesión**.

### 1. Obtener la cookie

1. Inicia sesión en https://adventofcode.com.
2. Abre las herramientas de desarrollador (`Cmd + Option + I` en macOS, `F12` en Windows/Linux).
3. Busca las cookies del sitio:
   - **Chrome / Edge / Brave:** pestaña **Application** → **Storage** → **Cookies** → `https://adventofcode.com`.
   - **Firefox:** pestaña **Storage** → **Cookies** → `https://adventofcode.com`.
   - **Safari:** activa antes *Ajustes → Avanzado → Mostrar funciones para desarrolladores web*; luego **Storage** → **Cookies**.
4. Copia el **Value** de la cookie `session`. Es una cadena hexadecimal larga, de unos 128 caracteres.

### 2. Guardar la cookie

Elige **una** de estas opciones:

- **Fichero (recomendado):** pega el valor, sin nada más, en `advent/aoc-session.txt`.

  ```sh
  printf '%s' 'TU_COOKIE' > advent/aoc-session.txt
  chmod 600 advent/aoc-session.txt
  ```

  El fichero está en `advent/.gitignore`, así que no se sube al repositorio.

- **Variable de entorno:** `export AOC_SESSION=TU_COOKIE`. Si está definida, tiene prioridad sobre el fichero.
  - En IntelliJ, el programa no lee tu `.zshrc`. Añádela en *Run → Edit Configurations… → Environment variables*.

### 3. Usarla en una solución

```kotlin
import utils.getInputLinesFromWeb

fun main() {
    val lines: List<String> = getInputLinesFromWeb(1)        // año 2026, día 1
    val old: List<String> = getInputLinesFromWeb(1, 2024)    // otro año
}
```

Devuelve una línea por elemento, igual que `File.readLines()`: el salto de línea final no genera una línea vacía extra.

### Problemas habituales

| Síntoma | Causa | Solución |
| --- | --- | --- |
| `No Advent of Code session cookie found` | No hay fichero ni variable, o el programa se ejecuta desde otra carpeta | El directorio de trabajo debe ser la raíz del repo, igual que para `FileUtils` |
| `HTTP 400` o `HTTP 500` | La cookie ha caducado (duran ~1 mes) o cerraste sesión | Copia la cookie de nuevo y sustitúyela en el fichero |
| `HTTP 404` | Ese día aún no está publicado | Los puzzles se publican a las 00:00 EST (06:00 en España) |

### Buenas prácticas

- **Trata la cookie como una contraseña:** da acceso a tu cuenta. No la subas al repositorio ni la escribas en el código.
- **No abuses de la web.** Cada llamada a `getInputLinesFromWeb` hace una petición nueva. Si vas a ejecutar la solución muchas veces, guarda el input en `advent/src/main/resources/{año}/{día}/input.txt` y usa `getInputFileFromDayNumber`.
