# Simulador de Paqueteria en Java

Aplicacion sencilla en Java para calcular el costo de envio de paquetes.

## Conceptos aplicados

- Creacion de clases.
- Declaracion de atributos.
- Constructores.
- Metodos.
- Instanciacion de objetos.
- Uso de condiciones `if`.
- Comentarios basicos en el codigo.

## Estructura

```text
SimuladorPaqueteriaJava/
└── src/
    ├── Main.java
    ├── Paquete.java
    └── Envio.java
```

## Como ejecutar

Desde la carpeta del proyecto:

```bash
javac src/*.java
java -cp src Main
```

## Descripcion

El programa crea paquetes con descripcion, peso, destino y si son fragiles. Despues crea envios con un tipo de servicio y calcula el total a pagar.
