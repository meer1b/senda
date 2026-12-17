# Procedimiento de comprobación de tareas

Este procedimiento define cómo decido que una tarea de Senda está bien hecha. Se escribe una vez y se aplica cada vez que cierro una tarea; el resultado de cada comprobación queda en un comentario de la issue de esa tarea.

## Qué cubre

Datos y pantallas de Senda (Room + Compose): toda tarea que guarde, lea o muestre perfiles, rutinas o tareas con pictogramas.

## Riesgos que quiero controlar

- Se pierde una rutina al cerrar la app (persistencia en Room).
- Las tareas salen en un orden equivocado (campo `orden`).
- La rutina de un perfil aparece en otro.
- Se guarda un nombre vacío.
- Un pictograma no carga.

## Decisiones

| Decisión | Qué hago | Por qué |
|---------------|----------|---------|
| Qué compruebo | Toda tarea que guarde, lea o muestre perfiles, rutinas o tareas con pictogramas | Lo peor que le puede pasar a Senda es perder una rutina o mezclar la de un perfil con otro |
| Cuándo | Antes de pasar la issue a Terminado, con el código ya subido en un commit | Así sé exactamente qué versión funcionaba |
| Cómo | Mínimo 3 casos por tarea: normal, límite y error, probados a mano en el emulador Medium_Phone. Tras guardar, cierro y reabro la app para comprobar que los datos siguen | Es lo que puedo hacer de forma constante en cada tarea, y comprueba lo que ve el usuario de verdad, incluida la persistencia |
| Evidencia | Comentario en la issue con la versión (commit), la tabla de casos, el resultado y las incidencias | Sin registro no hay forma de saber qué se comprobó ni cuándo |
| Si falla | La issue sigue En curso y la tarjeta del tablero no pasa a Terminado. Anoto qué falló y el siguiente paso. Si el fallo es nuevo, añado un caso para que no vuelva | Una tarea con un fallo conocido no está terminada, aunque compile |

## Cómo repetir la comprobación

1. Anotar la versión: `git log --oneline -1`
2. Abrir el emulador Medium_Phone y ejecutar la app desde Android Studio.
3. Probar a mano los casos de la tabla de la issue, cerrando y reabriendo la app cuando haya que comprobar que los datos siguen.
4. Comentar el resultado en la issue con la plantilla de abajo.

## Plantilla del comentario en la issue

    Comprobación según «Procedimiento de comprobación de tareas» (docs/procedimiento.md)
    Versión: <commit>

    | Caso | Entrada | Esperado | Obtenido | Ok |
    |--------|---------|----------|----------|----|
    | Normal | <...> | <...> | <...> | |
    | Límite | <...> | <...> | <...> | |
    | Error | <...> | <...> | <...> | |

    Incidencias: <ninguna o cuál>
    Estado: <En curso o Terminado>, porque <...>

## Ajustes

Si una comprobación me enseña algo (un caso que no había previsto, un fallo que se repite), lo añado a los riesgos y a los casos de este documento. Si un fallo de datos se repite, lo convertiré en un test automático de Room para no tener que probarlo a mano cada vez.

## Ayudas usadas

He usado Claude (IA) para preparar el borrador de este procedimiento, la plantilla del comentario de las issues y los comandos de git para limpiar el repositorio. Los riesgos y los casos de prueba salen de las pantallas y los datos de Senda, y la comprobación de T05 la hice yo a mano en el emulador.
