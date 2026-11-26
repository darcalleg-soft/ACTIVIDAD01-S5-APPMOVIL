# Diseño responsivo del inicio de sesión – Banca Móvil (referencia: Banco del Pacífico)

Actividad 01 · Semana 5 · Aplicaciones Móviles

## Objetivo

Reproducir en Android Studio la pantalla de inicio de sesión de una aplicación móvil de una empresa
reconocida del Ecuador, usando **archivos XML** y **ConstraintLayout** para lograr una interfaz
**responsiva** que se vea correctamente en teléfonos pequeños, teléfonos grandes y tablets.

> Proyecto con fines exclusivamente académicos. No existe autenticación real ni conexión con los
> servidores del banco. Saldos, movimientos y favoritos son datos ficticios.

## Aplicación seleccionada

**Banca Móvil de Banco del Pacífico.** Se analizó el flujo de autenticación de la app y se
reprodujeron cuatro pantallas:

| # | Pantalla | Layout | Elementos de la app original |
|---|---|---|---|
| 1 | Bienvenida | `activity_bienvenida.xml` | Avatar, saludo "Hola …", tarjetas *Ingresar con contraseña* / *Ingresar con huella*, enlace *No soy …*, accesos *Solicitar productos* y *PacificID – Token Virtual* |
| 2 | Inicio de sesión | `activity_login.xml` | Botón regresar, avatar, saludo, campo **Contraseña** con mostrar/ocultar, *¿Olvidaste tu contraseña?*, botón **Iniciar sesión**, *No soy …*, accesos inferiores |
| 3 | Cambia tu contraseña | `activity_recuperar.xml` | Botón regresar, candado, título, campo **Cédula de identidad o pasaporte**, botón **Continuar** al pie |
| 4 | Inicio de la banca | `activity_inicio.xml` | Cabecera azul con fecha, saludo y QR; tarjeta de cuenta con saldo; últimos movimientos; favoritos; menú inferior (Inicio, Enviar, Pagar, Solicitar, Perfil) |

Flujo: **Bienvenida → (contraseña) → Login → (¿Olvidaste…?) → Cambia tu contraseña**;
**Login** o **huella** → **Inicio**.

**Colores:** azul `#2660B4`, azul suave `#8FB0DC`, fondo `#FDFDFD`, gris de tarjetas `#F4F5F8`,
rojo de débitos `#C0392B`.
**Tipografía:** familia del sistema (Roboto) en estilos regular y negrita.

## Tecnologías

- Android Studio · Java · Gradle (Kotlin DSL) · AGP 9.5
- `minSdk 34`, `targetSdk 37`
- AndroidX ConstraintLayout 2.2 · Material Components 1.14 (Material 3)

## Componentes de interfaz utilizados

| Componente | Uso |
|---|---|
| `ConstraintLayout` | Contenedor de todas las pantallas, tarjetas y bloques |
| `NestedScrollView` | Desplazamiento en pantallas pequeñas o con el teclado abierto |
| `Guideline`, `Barrier`, `Space` | Márgenes proporcionales, alineación dinámica y anclas |
| `ImageView`, `ImageButton` | Avatar, iconos, botón regresar, código QR |
| `TextView` | Títulos, subtítulos, enlaces, saldos y movimientos |
| `TextInputLayout` + `TextInputEditText` (Material) | Campos de contraseña y cédula con validación |
| `MaterialButton` | *Iniciar sesión* y *Continuar* |
| `MaterialCardView` | Tarjetas de opciones, accesos, cuenta, movimientos y favoritos |
| `HorizontalScrollView` | Lista horizontal de favoritos |
| `BottomNavigationView` + `res/menu` | Menú inferior de la pantalla de inicio |
| `<include>` | Bloque de accesos reutilizado (`bloque_accesos.xml`) |
| Vector drawables | Todos los iconos (`res/drawable`) |

## Estructura principal

```
app/src/main/
├── java/com/actividad01s5appmovil/
│   ├── BienvenidaActivity.java     # pantalla 1 (inicio de la app)
│   ├── LoginActivity.java          # pantalla 2
│   ├── RecuperarActivity.java      # pantalla 3
│   ├── InicioActivity.java         # pantalla 4
│   └── Pantalla.java               # barras del sistema, validación y avisos
└── res/
    ├── layout/                     # activity_*.xml + bloque_accesos.xml
    ├── menu/menu_inferior.xml
    ├── values/                     # colors, dimens, strings, themes
    ├── values-sw600dp/dimens.xml   # medidas para tablets (≥ 600dp)
    ├── color/selector_menu.xml
    └── drawable/                   # iconos vectoriales
```

## Diseño responsivo con ConstraintLayout

| Técnica | Dónde se usa | Para qué |
|---|---|---|
| `ConstraintLayout` anidado | todas las pantallas y tarjetas | Posicionar por restricciones, sin coordenadas absolutas |
| `Guideline` vertical con `layout_constraintGuide_percent` (5%/95%, 4%/96%) | todas las pantallas | Márgenes laterales proporcionales al ancho |
| `Guideline` horizontal en porcentaje (10%) | bienvenida | Ubicar el avatar según el alto de la pantalla |
| `layout_width="0dp"` (match constraints) | campos, botones, tarjetas | Ocupar el ancho disponible entre restricciones |
| `layout_constraintWidth_max` | campos, botones, tarjetas | En tablets el contenido no se estira y queda centrado |
| `layout_constraintWidth_percent` + `layout_constraintDimensionRatio="1:1"` | avatar, candado | El icono escala con la pantalla y sigue cuadrado |
| Chains horizontales (`packed`, `spread`, `spread_inside`) | tarjetas de ingreso, accesos, "Últimos movimientos / Ver todos", favoritos | Repartir el ancho en partes iguales o separar a los extremos |
| Alto `0dp` atado a la tarjeta vecina | tarjetas de ingreso y accesos | Ambas tarjetas tienen siempre la misma altura |
| `layout_constraintVertical_bias="1.0"` | botón *Continuar* | Al fondo en pantallas altas; bajo el campo en pantallas pequeñas o con teclado |
| `Barrier` | tarjeta de cuenta | El saldo empieza debajo del elemento más bajo (texto o icono) |
| `Space` como ancla | inicio | El fondo azul termina 40dp debajo de la tarjeta en cualquier pantalla |
| `layout_constraintBaseline_toBaselineOf` | movimientos | Descripción y valor alineados por la línea base del texto |
| `ellipsize` + ancho `0dp` | descripciones de movimientos | Textos largos se cortan con "…" sin empujar el valor |
| `NestedScrollView` + `fillViewport` | todas las pantallas | Sin recortes en pantallas pequeñas u orientación horizontal |
| `@dimen` + `values-sw600dp` | márgenes, textos, botones, iconos | Tamaños mayores automáticamente en tablets |
| Unidades `dp` / `sp` | todos los layouts | Independencia de densidad y respeto al tamaño de letra del usuario |
| Edge-to-edge con `WindowInsets` | `Pantalla.java` | Contenido fuera de las barras del sistema y del teclado |

Los layouts no usan vistas personalizadas ni código que cambie el diseño: todo se puede editar
en el editor visual (**Design / Split**) de Android Studio. Textos, colores y medidas están en
`strings.xml`, `colors.xml` y `dimens.xml`.

## Capturas de pantalla

### Teléfono

| Bienvenida | Inicio de sesión | Cambia tu contraseña | Inicio |
|---|---|---|---|
| ![Bienvenida](capturas/01_bienvenida.png) | ![Login](capturas/02_login.png) | ![Recuperar](capturas/03_recuperar.png) | ![Inicio](capturas/04_inicio.png) |

### Otros tamaños de pantalla

Pantalla de inicio en un teléfono pequeño (Small Phone) y en una tablet en horizontal
(Medium Tablet): el contenido se desplaza sin recortes y en tablet se centra con ancho máximo.

| Teléfono pequeño | Tablet (horizontal) |
|---|---|
| ![Teléfono pequeño](capturas/05_telefono_pequeno.png) | ![Tablet](capturas/06_tablet.png) |

### Editor de Android Studio

![Vista Design](capturas/07_editor_android_studio.png)

## Cómo ejecutarlo

1. Clonar el repositorio y abrir la carpeta en Android Studio.
2. Esperar la sincronización de Gradle.
3. Ejecutar `app` en un emulador o dispositivo con Android 14 (API 34) o superior.
