# AvisosCampus

App Android hecha con Kotlin, Jetpack Compose y Material 3 que muestra notificaciones locales. Permite mostrar un aviso con un botón, programar un recordatorio de 10 segundos con cuenta regresiva y cancelación, y escuchar el modo avión del celular. Todos los avisos quedan en un historial, y la app sigue funcionando si el usuario niega el permiso de notificaciones.

Laboratorio 15, Fase 1 · Programación en Móviles · Tecsup

## Estructura del proyecto

```text
com.lajara.avisoscampus/
├── AvisosApp.kt
├── MainActivity.kt
├── model/
│   └── Modelos.kt
├── data/
│   └── AvisosRepository.kt
├── notificacion/
│   └── Notificador.kt
├── receiver/
│   └── ModoAvionReceiver.kt
├── viewmodel/
│   ├── AvisosViewModel.kt
│   └── AvisosViewModelFactory.kt
└── ui/
    ├── PantallaAvisos.kt
    ├── HistorialAvisos.kt
    └── theme/
        └── Theme.kt
```

## Arquitectura MVVM

```text
PantallaAvisos (UI)  ──acciones──►  AvisosViewModel  ──►  AvisosRepository
       ▲                                  │
       │                                  ├─ StateFlow: permiso, faltan, avisos, mensaje, escuchandoAvion
       └──────── estado y eventos ◄───────┘─ SharedFlow: eventos
       │
       └──► Notificador y ModoAvionReceiver (usan Context, por eso viven fuera del ViewModel)
```

La pantalla observa el estado del ViewModel y le envía las acciones del usuario. El ViewModel registra los avisos en el repositorio y emite un evento cada vez que hay uno nuevo. La pantalla recibe ese evento y le pide al `Notificador` que dibuje la notificación, porque el ViewModel no puede tener `Context`.

## Capturas

| Notificación | Recordatorio | Modo avión |
|---|---|---|
| ![img.png](img.png) | ![img_1.png](img_1.png) | ![img_2.png](img_2.png) |

| Historial | Permiso denegado |
|---|---|
| ![img_3.png](img_3.png) | ![img_4.png](img_4.png) |

## Para pensar

**1. ¿Qué diferencia hay entre el canal y el permiso?**
El canal agrupa las notificaciones de la app y define su importancia y cómo se comportan, y el usuario puede ajustarlo desde Ajustes. El permiso `POST_NOTIFICATIONS` es la autorización que el usuario da para que la app pueda mostrar notificaciones. Hacen falta los dos: sin canal no hay dónde publicar, y sin permiso Android bloquea el aviso.

**2. ¿Por qué el ViewModel emite un evento y no muestra la notificación él mismo?**
Para mostrar una notificación se necesita un `Context` y el `NotificationManager`, y el ViewModel no debe tenerlos porque sobrevive a la pantalla y podría filtrar memoria. Por eso solo emite un evento, y la pantalla, que sí tiene el contexto, le pide al `Notificador` que la muestre. Así el ViewModel se mantiene fácil de probar.

**3. ¿Qué pasa si se usa el mismo id para dos notificaciones?**
La segunda reemplaza a la primera y solo se ve una. Por eso se usa el id de cada aviso: al ser distinto, cada notificación aparece por separado.

**4. ¿Por qué `onReceive` debe ser corto y por qué se quita el receptor en `onDispose`?**
`onReceive` se ejecuta en el hilo principal y tiene muy poco tiempo, así que un trabajo largo congelaría la app. El receptor se quita en `onDispose` para que no siga registrado cuando la pantalla ya no existe, porque si no se filtra memoria y se reciben anuncios que nadie atiende.

**5. ¿Qué diferencia hay entre una notificación local y un push de Firebase?**
La notificación local la crea la propia app dentro del celular, sin servidor ni internet. Un push de Firebase lo envía un servidor y llega al celular aunque la app esté cerrada, así que sirve para avisar de cosas que pasan fuera del dispositivo, como un mensaje nuevo de otra persona.
