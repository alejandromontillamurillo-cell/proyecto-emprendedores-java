# Contribuir

¡Gracias por tu interés en contribuir! Puedes mejorar un proyecto existente o proponer uno nuevo, manteniendo el enfoque práctico y didáctico del repositorio.

## Empezar

1. Clona el repositorio y entra en su carpeta:

   ```bash
   git clone <URL-del-repositorio>
   cd proyecto-emprendedores-java
   ```

2. Elige una carpeta de proyecto (`NN-nombre`), revisa su `README.md` y trabaja dentro de ella. Los proyectos son auto-contenidos: cada uno tiene su propio código, instrucciones y, cuando corresponde, pruebas.

3. Necesitas JDK 11 o posterior. Desde la carpeta elegida, compila los archivos Java de `src`:

   ```bash
   javac --release 11 -d out src/*.java
   ```

   Para ejecutar la aplicación, usa la clase principal indicada en el README del proyecto, por ejemplo:

   ```bash
   java -cp out Main
   ```

   Si existe una carpeta `test`, consulta el README del proyecto para compilar y ejecutar sus pruebas. Las pruebas Java estándar se pueden compilar con el código y ejecutar por su clase principal de prueba.

## Proponer cambios

- Para una idea, duda o cambio importante, abre primero un issue y descríbelo con claridad.
- Para contribuir con código o documentación, abre un pull request y explica qué cambiaste y cómo lo probaste.
- Conserva el estilo y el nivel didáctico del proyecto; actualiza su README si cambian las instrucciones o el comportamiento.
- No agregues archivos `.class` ni dependencias externas. Mantén las pruebas, cuando las haya, ejecutables con Java estándar.

Antes de enviar, comprueba que el proyecto compila y que sus pruebas disponibles pasan. ¡Gracias por ayudar a mejorar estos proyectos!
