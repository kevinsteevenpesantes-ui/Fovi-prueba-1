# Oscuridad (mod de Fabric para Minecraft 1.21.4)

Incluye: Mineral Oscuro (bloque, se genera en el mundo), Fragmento Oscuro, Espada de la Oscuridad,
Zombi de Roca Oscuro, Zombi de Roca Consumido y Araña de Roca de las Sombras.

## Compilar con GitHub
1. En github.com crea un repositorio nuevo (New repository) y súbele todo el contenido de esta carpeta
   (Add file > Upload files, arrastrando los archivos y carpetas ya descomprimidos).
2. Comprueba que existe `.github/workflows/build.yml`. Si no aparece (las carpetas que empiezan con punto
   a veces no se arrastran), crea el archivo con Add file > Create new file, escribe esa ruta como nombre
   y pega el contenido de `build.yml`.
3. Entra en la pestaña Actions. Se ejecuta solo al subir; también puedes lanzarlo con "Run workflow".
4. Cuando termine en verde, abre la ejecución y descarga `oscuridad-mod` (sección Artifacts).
   Dentro está `oscuridad-1.0.0.jar`.

## Instalar en Minecraft (singleplayer)
1. Instala Fabric Loader para 1.21.4 con el instalador de fabricmc.net.
2. Descarga Fabric API 0.119.4+1.21.4 (Modrinth o CurseForge).
3. Copia `oscuridad-1.0.0.jar` y el jar de Fabric API a la carpeta `mods` de tu Minecraft.
4. Abre el perfil de Fabric 1.21.4 y crea un mundo.

## Probar
- `/give @s oscuridad:espada_oscura`, `/give @s oscuridad:fragmento_oscuro`, `/give @s oscuridad:mineral_oscuro`
- `/summon oscuridad:zombie_cobblestone_oscuro`, `/summon oscuridad:zombie_cobblestone_consumido`,
  `/summon oscuridad:arana_cobblestone_sombras`
- Receta de la espada: 2 fragmentos arriba de 1 palo (como una espada normal).
