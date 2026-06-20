# RESPUESTAS.md

**Trabajo Práctico — Ordenamiento de objetos: Comparable, Comparator y polimorfismo en acción**
**Programación III — UNLaR — 2026**

---

## Pregunta 1 (Ejercicio 1)

> ¿Por qué `Collections.sort()` no compila cuando le pasamos una `List<Estudiante>`? ¿Qué contrato exige Java que nuestra clase no está cumpliendo?

`Collections.sort(List<T> list)` está declarado con la firma `static <T extends Comparable<? super T>> void sort(List<T> list)`. Es decir, el método solo acepta listas cuyo tipo de elemento `T` implemente `Comparable`. El compilador analiza el tipo genérico en tiempo de compilación y, si la clase que estamos usando (en este caso `EstudianteSinOrden`) no implementa esa interfaz, no existe ninguna sobrecarga de `sort` que pueda aplicarse: la de un solo argumento exige `Comparable`, y la de dos argumentos exige que le pasemos explícitamente un `Comparator` como segundo parámetro.

En el fondo, lo que Java nos está diciendo es que **ordenar requiere una noción de "menor que" / "igual" / "mayor que"**, y esa noción no es algo que el lenguaje pueda inventar por nosotros para una clase arbitraria. Mientras que `Integer`, `String` o `LocalDate` ya traen esa noción incorporada (implementan `Comparable`), nuestra clase de dominio no la tiene a menos que nosotros la definamos explícitamente, ya sea implementando `Comparable<Estudiante>` o proveyendo un `Comparator<Estudiante>`. Por eso el error es de **compilación** y no de ejecución: Java prefiere frenarnos antes de que el programa corra, en lugar de fallar de forma impredecible.

---

## Pregunta 2 (Ejercicio 2)

> ¿Por qué elegiste el atributo `promedio` como orden natural? ¿Qué pasaría si mañana un nuevo requisito pide ordenar por `cantidadMateriasAprobadas`? ¿Modificarías `compareTo`? ¿Qué consecuencias tendría?

Elegí `promedio` como orden natural porque, en el contexto de un sistema universitario, es el criterio más "universal" y menos ambiguo para responder a la pregunta implícita de `compareTo`: *"dado un estudiante cualquiera, ¿cuál es el orden obvio/esperado por defecto?"*. El promedio resume el rendimiento académico global del estudiante en un solo número comparable, y es el dato que más comúnmente se usa para listar, becar o destacar estudiantes (por ejemplo, en un cuadro de honor), a diferencia de `edad` o `cantidadMateriasAprobadas`, que dependen más del contexto de uso.

Si mañana un nuevo requisito pidiera ordenar por `cantidadMateriasAprobadas`, **no modificaría `compareTo()`**. Hacerlo sería un error de diseño por varias razones:

1. **Romper el contrato existente**: cualquier código que ya dependa del orden natural actual (por ejemplo, un `TreeSet<Estudiante>`, un `Collections.sort(lista)` sin comparator explícito, o un `Collections.max()/min()`) cambiaría de comportamiento silenciosamente, sin que el compilador avise nada, generando bugs difíciles de rastrear.
2. **Un solo orden natural por clase**: `Comparable` modela "el" orden natural, no "un" orden posible. Si cambio el criterio cada vez que aparece un nuevo requisito, estoy usando mal la interfaz: en realidad lo que necesito son **múltiples criterios de ordenamiento**, y para eso existe `Comparator`.
3. La solución correcta es **crear un nuevo `Comparator<Estudiante>`** (por ejemplo `Comparator.comparing(Estudiante::getCantidadMateriasAprobadas)`) y usarlo donde se necesite ese orden específico, dejando intacto el orden natural por `promedio` para el resto del sistema.

En síntesis: nuevos criterios de orden deben resolverse agregando comparators externos, no modificando `compareTo()` cada vez que cambian los requisitos.

---

## Pregunta 3 (Ejercicio 3)

> `Comparable` nos ata a un único criterio de ordenamiento. ¿Qué problemas de diseño introduce esto si nuestro sistema necesitara ordenar la misma lista de estudiantes de 4 formas distintas según el contexto? Relacioná tu respuesta con los principios de responsabilidad única (SRP) y abierto/cerrado (OCP).

Si tuviera que ordenar la misma lista de 4 formas distintas usando solamente `Comparable`, me vería forzado a modificar repetidamente el método `compareTo()` de `Estudiante` cada vez que necesitara un criterio nuevo, ya que esa interfaz solo permite **un** orden natural por clase. Esto introduce varios problemas:

- **Viola SRP (Principio de Responsabilidad Única)**: la clase `Estudiante` es una entidad de dominio; su responsabilidad es modelar los datos y el comportamiento intrínseco de un estudiante, no decidir "cómo se debe mostrar una lista en la pantalla X" o "qué orden necesita el reporte Y". Si `compareTo()` tuviera que adaptarse a 4 contextos de uso distintos, la clase terminaría acumulando responsabilidades que no le pertenecen y que en realidad son de la capa de presentación o de los casos de uso que consumen esos datos.

- **Viola OCP (Principio Abierto/Cerrado)**: cada vez que aparece un nuevo requisito de orden, tendría que **modificar** código existente (el `compareTo()` de `Estudiante`) en lugar de **extender** el comportamiento sin tocar lo que ya funciona. Esto es exactamente lo opuesto a lo que OCP propone: el software debería estar abierto a la extensión pero cerrado a la modificación. Además, modificar una clase de dominio compartida por todo el sistema es riesgoso: cualquier otro módulo que dependiera del orden natural anterior se vería afectado sin saberlo.

- **Acoplamiento innecesario**: `Comparable` acopla la lógica de comparación *dentro* de la clase de dominio. Si necesito 4 criterios, estoy mezclando la entidad con 4 preocupaciones de presentación/contexto distintas, cuando en realidad esos 4 criterios no tienen relación entre sí más que el hecho de comparar el mismo tipo de objeto.

La solución natural es usar **`Comparator<Estudiante>`**: cada criterio (por promedio, por edad, por nombre, por materias aprobadas) se modela como una estrategia externa e independiente, sin tocar la clase `Estudiante`. Agregar un quinto criterio mañana es tan simple como escribir un nuevo `Comparator` y usarlo donde corresponda, sin modificar nada existente (cumpliendo OCP) y sin ensuciar la responsabilidad de la entidad de dominio (cumpliendo SRP).

---

## Pregunta 4 (Ejercicio 6)

> Explicá con tus palabras qué es un overflow de enteros, por qué el "truco de la resta" lo provoca, qué parte del contrato de `Comparator` rompe, y por qué `Integer.compare()` no sufre este problema.

Un **overflow de enteros** ocurre cuando el resultado de una operación aritmética excede el rango de valores representables por el tipo de dato utilizado. En Java, un `int` se representa con 32 bits con signo, por lo que puede almacenar valores entre `Integer.MIN_VALUE` (-2.147.483.648) y `Integer.MAX_VALUE` (2.147.483.647). Si una operación produce un resultado fuera de ese rango, el valor "da la vuelta" (wrap-around): en lugar de lanzar una excepción, Java silenciosamente devuelve un número incorrecto (típicamente, un número grande positivo se transforma en un número negativo, o viceversa).

El **"truco de la resta"** (`e1.getEdad() - e2.getEdad()`) provoca overflow porque la resta de dos `int` puede dar un resultado que no entra en 32 bits. Por ejemplo, si `e1.getEdad()` es `Integer.MAX_VALUE` (2.147.483.647) y `e2.getEdad()` es `-1`, la resta matemáticamente correcta sería `2.147.483.648`, que **no existe** como `int`: se desborda y el resultado real que devuelve Java es un número negativo (`Integer.MIN_VALUE`). Como consecuencia, el comparator interpreta que `e1` es "menor" que `e2`, cuando en realidad `e1` (con edad `Integer.MAX_VALUE`) debería ser claramente mayor.

Esto rompe directamente el **contrato de `Comparator`/`compareTo`**, específicamente la **consistencia del signo**: el contrato exige que el signo devuelto refleje fielmente la relación de orden entre los dos elementos (negativo si el primero va antes, positivo si va después, cero si son iguales) y que ese signo sea **transitivo y simétrico** (`signo(compare(a,b)) == -signo(compare(b,a))`). Cuando hay overflow, el signo devuelto no tiene ninguna relación con el valor real de los enteros comparados, así que el contrato se rompe: el orden resultante de `list.sort()` puede ser arbitrario, inconsistente, o incluso provocar comportamientos indefinidos en estructuras que dependen de un orden total correcto (como `TreeMap` o `TreeSet`).

`Integer.compare(int x, int y)` **no sufre este problema** porque no calcula una resta en ningún momento: internamente compara los dos valores directamente (equivalente a `(x < y) ? -1 : ((x == y) ? 0 : 1)`), evaluando la relación de orden entre `x` e `y` sin generar ningún valor intermedio que pueda desbordar el rango de `int`. Por eso es la forma correcta y segura de comparar enteros (y `Double.compare()`, `Long.compare()`, etc. siguen el mismo principio para sus respectivos tipos).

---

## Pregunta 5 (Ejercicio 8)

> ¿Qué patrón de diseño estás aplicando al usar un `Map<String, Comparator<T>>` en lugar de un `switch`? Explicá cómo se relaciona este patrón con el polimorfismo y por qué es preferible a la alternativa procedural.

El patrón aplicado es **Strategy** (Estrategia), uno de los patrones de comportamiento del catálogo de Gamma, Helm, Johnson y Vlissides (GoF). La idea central de Strategy es encapsular una familia de algoritmos intercambiables (en este caso, distintos criterios de comparación) detrás de una interfaz común (`Comparator<Estudiante>`), de modo que el algoritmo concreto pueda variar de forma independiente del código que lo utiliza (`EstudianteService.ordenar()`).

El `Map<String, Comparator<Estudiante>>` actúa como un **registro de estrategias**: cada entrada del mapa asocia una clave (el criterio textual que llega desde el request, por ejemplo `"promedio"`) con un objeto concreto (`Comparator<Estudiante>`) que implementa una estrategia de comparación distinta. Elegir la estrategia correcta se reduce a una simple búsqueda (`map.get(sortBy)`), y el método `ordenar()` no necesita saber nada sobre los detalles de cada criterio: solo necesita un objeto que cumpla el contrato `Comparator<Estudiante>` y lo invoca de manera uniforme a través de `list.sort(comparator)`.

Esto se relaciona directamente con el **polimorfismo**: en tiempo de ejecución, la variable `comparatorPrincipal` puede apuntar a cualquiera de las cinco implementaciones distintas de `Comparator<Estudiante>` (por promedio, por edad, por nombre, etc.), y el código que la usa (`resultado.sort(comparatorFinal)`) ejecuta el método `compare()` correspondiente sin necesitar un `if` o un `switch` que distinga "qué tipo de comparator es este". Es polimorfismo en su forma más pura: mismo mensaje (`compare`), comportamiento distinto según el objeto concreto que lo recibe.

Esta solución es preferible a una alternativa procedural con `switch` o cadenas de `if-else` por varias razones:

- **Cumple OCP (Abierto/Cerrado)**: agregar un nuevo criterio de ordenamiento implica únicamente agregar una nueva entrada al `Map`, sin tocar la lógica de `ordenar()`. Con un `switch`, en cambio, cada nuevo criterio obliga a modificar el método existente, agregando un nuevo `case`.
- **Reduce la complejidad ciclomática**: un `switch` con 5 o más casos (y más adelante, posiblemente más) es más difícil de leer, testear y mantener que una búsqueda en un mapa.
- **Centraliza la responsabilidad de selección**: el conocimiento de "qué comparator corresponde a qué clave" vive en un solo lugar (la definición del mapa), separado limpiamente del flujo de control de `ordenar()`. Esto deja al controller (y al propio método `ordenar()`) completamente libres de lógica condicional de selección, tal como exige el criterio de aceptación del Ejercicio 8.
- **Facilita el testing**: cada estrategia (cada `Comparator`) puede probarse de forma aislada, y el comportamiento de selección del mapa es trivial de verificar (¿existe la clave?, ¿no existe?).

En definitiva, el patrón Strategy con un `Map` de comparators traslada una decisión que en un diseño procedural estaría "hardcodeada" en un bloque condicional, hacia una estructura de datos extensible que aprovecha el polimorfismo de Java para delegar el comportamiento real a objetos intercambiables.

---

*Cátedra Programación III — UNLaR, 2026.*
