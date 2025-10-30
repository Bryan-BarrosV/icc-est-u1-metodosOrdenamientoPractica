# Proyecto: Métodos de Ordenamiento en Java

> **Materia:** Estructura de Datos  
> **Autor:** Bryan Barros

> **Universidad:** Universidad Politécnica Salesiana  
> **Carrera:** Computación  

---

##  Descripción General
Este proyecto implementa **tres métodos clásicos de ordenamiento** en Java, con la posibilidad de elegir el tipo de orden (ascendente o descendente) y visualizar el proceso paso a paso desde un **menú interactivo en consola**.

Los algoritmos desarrollados son:
- **Selection Sort (Método de Selección)**  
- **Insertion Sort (Método de Inserción)**  
- **Bubble Sort (Método de Burbuja)**  

---

## Explicacion Metodos
> **En todos los Sort se puede reutilizar el mismo algoritmo dependiendo de como quieras ordenar ya sea de menor a mayor o viceversa, en donde radica la diferencia es en el **signo** **< o >**.**
> **De igual manera se puede reusar los Metodos ``printArray()`` y ``sort().``**

![Resultado](assets/MetodosSortYArray.png)
---

### App.java:
---
![Resultado](assets/App.png)
---
### Bucle while
- Permite mostrar el menú principal repetidamente hasta que el usuario decida salir.
- Cada iteración del bucle da las opciones al usuario y permite que se ejecute.
### Switch
Evalúa la opción seleccionada por el usuario.
Cada case corresponde a un método de ordenamiento o salir del programa.
break evita que se ejecuten los demás casos después de uno seleccionado.
### Instanciación de Clases
Para cada opción de ordenamiento se crea un objeto de la clase correspondiente.

---
### View.java
![Resultado](assets/View1.png)
![Resultado](assets/View2.png)
---

#### Uso de Métodos de View

- **view.showMenu()**: muestra el menú principal.
- **view.inputOption(max)**: obtener la opción del usuario y la valida.
- **view.shortOrder()**: pide el tipo de orden (ascendente o descendente).
- **view.showPasosMenu()**: pregunta si se quieren mostrar los pasos del algoritmo.

### Resultado Opcion Metodo Selection:
---
### Ascendente:
![Resultado de Ejecución](assets/SortBubbleMAscendente.png)
---
### Descendente:
![Resultado de Ejecución](assets/SortBubbleMDescendente.png)
---

## Parámetros usados
- **numeros**: Arreglo de enteros que quieres ordenar.  

- **pasos**: Si es **true**, muestra cada paso del proceso; si es **false**, solo muestra el resultado final.

## Funcionalidad

### Paso 1: Bucle Externo
```java
for (int i = 0; i < numeros.length - 1; i++)
```
- **i** recorre desde la primera hasta la penúltima posición del arreglo.  
- En cada vuelta, busca el número más pequeño en la parte desordenada.

### Paso 2: Bucle Interno
```java
for (int j = i + 1; j < numeros.length; j++)
```
- **j** busca en la parte no ordenada del arreglo (desde **i+1** hasta el final).  
- Compara cada elemento para encontrar el más pequeño.
### Paso 3: Comparación
```java
if (numeros[j] < numeros[posMenor])
```
- Si encuentra un número más pequeño que el actual, guarda su posición.  
- **posMenor** almacena la posición del número más pequeño encontrado.
### Paso 4: Intercambio
```java
if (posMenor != i)
```
- Si el número más pequeño no está en su posición correcta, lo intercambia.  
- Mueve el número más pequeño a la posición actual **i**.


---
### Resultado Opcion Sort Insertion:
---
### Ascendente:
![Resultado de Ejecución](assets/SortInserccionAscendente.png)
---
### Descendente:
---
![Resultado de Ejecución](assets/SortInserccionDescendente.png)
---
### Funcionalidad

### Paso 1: Recorrido del Arreglo
```java
for (int i = 1; i < numeros.length; i++)
```
- Comienza desde la segunda posición (**i = 1**), porque el primer elemento ya se considera ordenado.  
- En cada iteración, selecciona un número (**aux**) que se insertará en la parte ordenada.
### Paso 2: Comparación y Desplazamiento
```java
while (j >= 0 && numeros[j] < aux)
```
- Mientras el número anterior sea menor que **aux**, se desplaza hacia la derecha. Así, los números más grandes van quedando al inicio del arreglo.
### Paso 3: Comparación y Desplazamiento
``` java
while (j >= 0 && numeros[j] > aux)
```
- Mientras el número anterior sea mayor que **aux**, se desplaza hacia la derecha. Esto crea espacio para insertar **aux** en su posición ordenada.
### Paso 4: Inserción
``` java
numeros[j + 1] = aux;
```
- Una vez que se encuentra la posición correcta, **aux** se inserta en el lugar adecuado. El proceso se repite hasta que todo el arreglo esté ordenado de menor a mayor.

### Resultado Opcion Sort Bubble:
---
### Ascendente:
![Resultado de Ejecución](assets/SortBubbleMAscendente.png)
---
### Descendente:
![Resultado de Ejecución](assets/SortBubbleMDescendente.png)
---
### Funcionalidad 
### Paso 1: Recorrido Externo
```java
for (int i = 0; i < numeros.length; i++)
```
- Recorre el arreglo varias veces.
- Cada pasada mueve el número más grande (o más pequeño, según el orden) hacia su posición final.
- Se utiliza una bandera **hayCambio** para detener el algoritmo si el arreglo ya está ordenado.

### Paso 2: Comparación e Intercambio
``` java
if ((ascendente && numeros[j] > numeros[j + 1]) || (!ascendente && numeros[j] < numeros[j + 1]))
```
- Compara elementos adyacentes.
- Si no están en el orden deseado, se intercambian.
- En **ascendente**: el mayor se desplaza hacia el final.
- En **descendente**: el menor se desplaza hacia el final

### Paso 3: Actualización del Arreglo
``` java
int temp = numeros[j];
numeros[j] = numeros[j + 1];
numeros[j + 1] = temp;
```
- Realiza el intercambio de los valores.
- Si pasos es **true**, se imprime el estado actual del arreglo después de cada intercambio.

### Paso 4: Optimización
``` java
if (!hayCambio) 
    break;
```
- Si en una pasada no hubo intercambios, significa que el arreglo ya está ordenado.
- Se detiene el algoritmo para ahorrar comparaciones innecesarias.

## Conclusión

Este programa nos permite ordenar un arreglo de números usando los métodos de **Selección**, **Inserción** y **Burbuja**.  
Con el menú interactivo podemos elegir qué método usar, si queremos que sea **ascendente o descendente**, y también decidir si queremos ver **los pasos del proceso**.  
El código usa **bucles**, **switch** y **métodos de clases**, lo que lo hace más organizado y fácil de entender mientras aprendemos cómo funcionan los distintos algoritmos de ordenamiento.
