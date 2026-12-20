# Proyectos de facultad

Trabajos prácticos de la **Licenciatura en Ciencia de Datos** (Facultad de Ciencias Exactas y Naturales, Universidad de Buenos Aires). Este repositorio reúne los proyectos que mejor muestran mi trabajo con análisis de datos, estadística, modelado y algoritmos.

La mayoría de los trabajos se hicieron en equipo. Cada proyecto tiene su carpeta con el código y, cuando corresponde, el informe.

**Contacto:** [LinkedIn](https://www.linkedin.com/in/juan-cruz-callejo-8895032a3/) · juancruzcallejo@gmail.com

---

## Índice

| Proyecto | Materia | Herramientas |
|---|---|---|
| [Segmentación y predicción del desarrollo de países](#1-segmentación-y-predicción-del-desarrollo-de-países) | Laboratorio de Datos | Análisis exploratorio, regresión, K-means, árboles de decisión |
| [Establecimientos educativos de la Provincia de Buenos Aires](#2-establecimientos-educativos-de-la-provincia-de-buenos-aires) | Laboratorio de Datos | Análisis exploratorio, calidad de datos, modelo relacional |
| [Inferencia estadística y simulación](#3-inferencia-estadística-y-simulación) | Estadística | R |
| [Red de museos de CABA: PageRank y comunidades](#4-red-de-museos-de-caba-pagerank-y-comunidades) | Álgebra Lineal Computacional | Python (NumPy, GeoPandas, NetworkX, SciPy) |
| [Ecuación de Burgers](#5-ecuación-de-burgers) | Modelado Continuo | Python (NumPy, Matplotlib) |
| [Algoritmos y estructuras de datos](#6-algoritmos-y-estructuras-de-datos) | Algoritmos y Estructuras de Datos (I y III) | Java, Python, Haskell |

---

## 1. Segmentación y predicción del desarrollo de países

**Carpeta:** `Labo_De_Datos/` (TP2)

Análisis de 154 países con indicadores de Gapminder y del Banco Mundial (esperanza de vida, mortalidad infantil, saneamiento, pobreza extrema, huella material, entre otros).

- Análisis exploratorio, matriz de correlación y tratamiento de datos faltantes.
- **Regresión polinómica** entre el acceso a saneamiento y la esperanza de vida, eligiendo el grado con validación cruzada.
- **K-means** con método del codo: se identificaron tres perfiles de países (desarrollo intermedio, menor desarrollo y mayor desarrollo).
- **Árbol de decisión** para clasificar el nivel de desarrollo, evaluado con accuracy, precisión y recall sobre un conjunto de prueba.

## 2. Establecimientos educativos de la Provincia de Buenos Aires

**Carpeta:** `Labo_De_Datos/` (TP1)

Análisis de 21.609 establecimientos y 35 variables de datos abiertos del Gobierno de la Provincia de Buenos Aires.

- Estudio de la distribución por ámbito, categoría y región (conurbano e interior), y de la relación entre matrícula y cantidad de secciones.
- Evaluación de la calidad de los datos con la metodología **Goal-Question-Metric** (11,57% de datos faltantes en la variable categoría).
- Diseño del **diagrama entidad-relación** y del modelo relacional.

## 3. Inferencia estadística y simulación

**Carpeta:** `Estadistica/`

Trabajo práctico final de Estadística, en R, con resolución analítica en papel de varios ejercicios.

- Estimadores de máxima verosimilitud y de momentos, comparados con simulaciones de Monte Carlo.
- Intervalos de confianza (asintóticos y bootstrap) y evaluación de su cubrimiento.
- Tests de hipótesis, funciones de potencia y comparaciones múltiples con corrección de Bonferroni.
- Regresión lineal y selección de modelos por validación cruzada.
- Aplicaciones con datos reales: brecha de ingresos por sexo con intervalos bootstrap (EPH) y análisis del biomarcador LYVE1 según diagnóstico de cáncer de páncreas.

## 4. Red de museos de CABA: PageRank y comunidades

**Carpeta:** `Algebra_Lineal_Computacional/`

Análisis de la red de museos de la Ciudad de Buenos Aires construida a partir de sus distancias geográficas.

- **PageRank** resolviendo el sistema lineal con factorización LU, y análisis de sensibilidad del ranking a los parámetros de la red.
- Cota del error con el número de condición de la matriz.
- **Detección de comunidades** con métodos espectrales (laplaciano y modularidad), usando método de la potencia y deflación.
- Visualización de los resultados sobre el mapa de los barrios de CABA.

## 5. Ecuación de Burgers

**Carpeta:** `Modelado_Continuo/`

Trabajo práctico final de Modelado Continuo (2.º cuatrimestre de 2026), presentado con defensa oral.

- Resolución analítica del caso lineal y simulación con un **método pseudoespectral (FFT) y Runge-Kutta de orden 4**, con filtro de dealiasing.
- Validación de la simulación contra la solución analítica.
- Estudio de la formación de choques, del fenómeno de Gibbs y de los *tygers* (oscilaciones por truncamiento espectral), y análisis del espectro espacio-temporal en casos lineales y no lineales.

> **Nota:** el notebook completo no está en el repositorio por su tamaño (unos 80 MB, por las animaciones). Se incluye la presentación en PowerPoint, que resume el trabajo y sus resultados.

## 6. Algoritmos y estructuras de datos

**Carpetas:** `Algoritmos_1/`, `Algoritmos_2/`, `Algoritmos_3/`

- **Haskell:** cifrados César y Vigenère, con funciones de análisis de frecuencias.
- **Especificación y verificación:** especificación formal de problemas y demostraciones de correctitud con precondición más débil.
- **Java:** sistema de asignación de traslados con colas de prioridad implementadas sobre heaps con handles, con análisis de complejidad.
- **Python:** algoritmos de grafos (BFS, orden topológico, árbol generador mínimo), programación dinámica y algoritmos greedy.

---

## Tecnologías

Python (pandas, NumPy, SciPy, Matplotlib, Seaborn, GeoPandas, NetworkX), R, SQL, Java, Haskell.

## Sobre este repositorio

El material se publica como muestra de mi trabajo. Si estás cursando alguna de estas materias, los enunciados y soluciones pueden cambiar de un cuatrimestre a otro, y la idea es que sirvan para entender los métodos, no para copiar.
