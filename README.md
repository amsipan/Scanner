# Analizador Léxico en Java - Practica 1 Compiladores y Lenguajes

## Universidad, materia y docente
Escuela Politecnica Nacional
Comiladores y Lenguajes
MSc. Thomas Borja

## Creadores
Jibaja Amaya Velky Sebastián  
Tamayo Larrea Oscar Alejandro

## Introducción
Este proyecto implementa un analizador léxico (scanner) en Java, desarrollado como parte de la Práctica 1 del curso Compiladores y Lenguajes.  
El programa analiza una línea de código fuente e identifica los tokens que la componen, clasificándolos en categorías como:
- Palabras reservadas  
- Identificadores  
- Números enteros, flotantes, octales y hexadecimales  
- Símbolos y operadores  
- Comentarios de una o varias líneas  

El objetivo es simular el comportamiento de la primera fase de un compilador: el análisis léxico.

---

## Ejemplo de Ejecucion
***Entrada***
``` bash
float num = 2.5;
```
***Salida***
```bash
Cantidad de Tokens: 4
Palabra clave: float
Identificador: num
Símbolo: =
Float: 2.5
Símbolo: ;
```
