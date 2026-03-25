#  Sistema Multiagente de Robots Recolectores (JADE)

Proyecto desarrollado para la asignatura **Sistemas Multiagentes (UNIR)**.

##  Descripción

Este proyecto implementa un **sistema multiagente** en Java utilizando el framework **JADE**, donde varios robots cooperan para recoger objetos distribuidos en una rejilla bidimensional y transportarlos a una base común.

La simulación incluye:

- Entorno 2D (rejilla 10x10)
- Robots autónomos
- Objetos con estados (pendiente, asignado, entregado)
- Coordinación entre agentes
- Interfaz gráfica en tiempo real
- Métricas de rendimiento



##  Objetivo

Simular un sistema multiagente capaz de:

- Distribuir tareas entre robots
- Minimizar desplazamientos
- Evitar conflictos entre agentes
- Evaluar el rendimiento del sistema



##  Arquitectura del sistema

El sistema se compone de:

###  Entorno
- Gestiona el estado global
- Controla posiciones y objetos
- Realiza la asignación de tareas

###  Robots (Agentes)
- Reciben tareas
- Se desplazan por la rejilla
- Recogen y entregan objetos

###  Coordinador
- Inicializa el sistema
- Supervisa la ejecución (rol básico)



##  Funcionamiento

El sistema funciona por **turnos**:

1. Se asigna a cada robot el objeto más cercano
2. Los robots se mueven paso a paso
3. Recogen el objeto
4. Vuelven a la base (0,0)
5. Lo entregan

Se repite hasta que no quedan objetos.



##  Estrategia de coordinación

- Selección por **distancia Manhattan**
- Control de estados para evitar conflictos
- Simulación de concurrencia por turnos



##  Interfaz gráfica

Desarrollada con **Swing**, permite visualizar:

- Rejilla del entorno
- Posición de robots
- Estado de los objetos
- Movimiento en tiempo real


##  Métricas

El sistema calcula:

- Pasos por robot
- Entregas por robot
- Pasos totales
- Distribución del trabajo



##  Pruebas realizadas

| Prueba | Robots | Objetos | Pasos | Resultado |
|------|--------|--------|------|----------|
| 1 | 3 | 6 | 74 | Equilibrado |
| 2 | 6 | 6 | 71 | Muy eficiente |
| 3 | 2 | 6 | 98 | Menor eficiencia |
| 4 | 1 | 6 | 65 | Sin paralelismo |



##  Conclusiones

- Más robots → mejor distribución (hasta cierto punto)
- Demasiados robots → mejora limitada
- Pocos robots → mayor carga individual
- 1 robot → sistema funcional pero no multiagente



##  Tecnologías utilizadas

- Java
- JADE (Java Agent DEvelopment Framework)
- Swing (interfaz gráfica)
- IntelliJ IDEA


