# Cotizador de envíos por consola

Octavo proyecto de la ruta Java. Compara el precio de enviar un paquete con dos modalidades: estándar y exprés.

## Funcionamiento

El usuario introduce el peso en kilogramos y la distancia en kilómetros. El programa valida los valores y calcula ambas tarifas. Las fórmulas son ejemplos didácticos, no precios reales de un transportista:

- Estándar: 3,50 + 0,80 por kg + 0,02 por km.
- Exprés: 6,00 + 1,20 por kg + 0,04 por km.

Los importes se redondean a dos decimales y aceptan coma o punto en el peso.

## Requisitos y ejecución

Necesitas JDK 11 o posterior. Desde esta carpeta:

```bash
javac -d out src/Main.java src/Paquete.java src/TarifaEnvio.java src/TarifaEstandar.java src/TarifaExpress.java
java -cp out Main
```

## Conceptos que practicarás

- Declarar una interfaz (`TarifaEnvio`) para definir un contrato.
- Implementar dos estrategias diferentes y usar polimorfismo.
- Separar los datos del paquete del algoritmo que calcula el precio.
- Usar `BigDecimal` para operaciones monetarias y validar entradas.

## Reto opcional

Añade una tercera clase `TarifaLocal` que implemente `TarifaEnvio`, y una opción para que el cliente elija si prioriza el precio o la rapidez. Mantén las tarifas de ejemplo separadas de la lógica general del programa.
