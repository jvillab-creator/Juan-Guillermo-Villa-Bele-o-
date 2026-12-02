# Conversor de Unidades (Ejercicio 2)

## Descripción
Aplicación de línea de comandos (CLI) en **Java** para convertir unidades básicas:
1. Kilómetros a millas (`kilometrosAMillas`)
2. Grados Celsius a Fahrenheit (`celsiusAFahrenheit`)
3. Kilogramos a libras (`kilogramosALibras`)
4. Centímetros a pulgadas (`centimetrosAPulgadas`)

## Integrante y Rol (Trabajo Individual - Rama Única)
| Rol | Nombre | Rama |
|-----|--------|------|
| Integrador / Desarrollador único | Juan Guillermo Villa (`jvillab-creador`) | `main` / `feature/conversor-unidades` |

> **Nota sobre la modalidad individual:** Esta actividad se realizó de forma individual integrando las 4 conversiones del **Ejercicio 2** en una sola rama de trabajo (`feature/conversor-unidades`) hacia `main` mediante Pull Request.

## Funcionalidades Implementadas
- **Kilómetros a millas:** `km * 0.621371`
- **Celsius a Fahrenheit:** `(celsius * 9 / 5) + 32`
- **Kilogramos a libras:** `kg * 2.20462`
- **Centímetros a pulgadas:** `cm / 2.54`

## Requisitos
- Java JDK instalado (probado con OpenJDK 25).

## Instrucciones de Compilación y Ejecución
Desde la raíz del proyecto:

```bash
# Compilar
javac -d out src/main/java/com/ejemplo/conversor/ConversorUnidades.java

# Ejecutar
java -cp out com.ejemplo.conversor.ConversorUnidades
```

## Flujo en Git y GitHub (Una sola rama feature -> `main`)
1. Crear repositorio público en GitHub.
2. Subir la base inicial en `main` (`README.md`, `.gitignore` y estructura inicial).
3. Crear una única rama de desarrollo:
   ```bash
   git checkout -b feature/conversor-unidades
   git add .
   git commit -m "Agregar conversor de unidades completo en Java"
   git push origin feature/conversor-unidades
   ```
4. Crear el Pull Request hacia `main`, agregar comentario de revisión, hacer **Merge** hacia `main` y eliminar la rama remota.
5. Verificar el historial final:
   ```bash
   git log --oneline --graph --decorate --all
   ```

## Evidencias del Flujo en GitHub
*(Agregar aquí el enlace del repositorio remoto y las capturas de pantalla requeridas en la carpeta `evidencias/`)*
- URL del repositorio: `https://github.com/jvillab-creador/Juan-Guillermo-Villa-Bele-o-`
- Captura de rama `main`
- Captura de rama `feature/conversor-unidades`
- Captura de Pull Request, comentario y Merge
- Captura de historial `git log --oneline --graph --decorate --all`
