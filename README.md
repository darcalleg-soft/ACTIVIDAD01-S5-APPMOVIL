# Diseño responsivo del inicio de sesión – Banca Móvil (referencia: Banco Pichincha)

Actividad 01 · Semana 5 · Aplicaciones Móviles

## Objetivo

Reproducir en Android Studio la pantalla de inicio de sesión de una aplicación móvil de una empresa
reconocida del Ecuador, usando **archivos XML** y **ConstraintLayout** para lograr una interfaz
**responsiva** que se vea correctamente en teléfonos pequeños, teléfonos grandes y tablets.

> Proyecto con fines exclusivamente académicos. No existe autenticación real ni conexión con los
> servidores del banco. El emblema es un dibujo vectorial propio, no el logotipo oficial.

## Aplicación seleccionada

**Banca Móvil de Banco Pichincha.** Análisis de su pantalla de autenticación:

| Elemento de la app original | Implementación en este proyecto |
|---|---|
| Cabecera amarilla con la marca | `View` con degradado amarillo y bordes inferiores redondeados + `ImageView` (emblema) + 2 `TextView` |
| Saludo de bienvenida | `TextView` "¡Hola! Qué gusto verte" y subtítulo |
| Campo de usuario | `TextInputLayout` (Material) con icono y botón para borrar |
| Campo de contraseña | `TextInputLayout` con icono de candado y botón mostrar/ocultar |
| Recordar usuario / recuperar clave | `MaterialCheckBox` + `TextView` como enlace |
| Botón de acceso | `MaterialButton` amarillo "Ingresar" |
| Acceso biométrico | `MaterialButton` con contorno e icono de huella |
| Registro de nuevos usuarios | Texto + enlace "Regístrate" |
| Accesos rápidos inferiores | 4 `ImageView` circulares + `TextView` (Ubícanos, Contáctanos, Seguridad, Servicios) |

**Colores:** amarillo `#FFDD00`, azul oscuro `#0F265C`, azul medio `#1F4A9C`, fondo `#F3F5F9`.
**Tipografía:** familia del sistema (Roboto) en pesos `sans-serif`, `sans-serif-medium` y `sans-serif-black`.

## Tecnologías

- Android Studio · Java · Gradle (Kotlin DSL) · AGP 9.5
- `minSdk 34`, `targetSdk 37`
- AndroidX ConstraintLayout 2.2 · Material Components 1.14 (Material 3)

## Estructura principal

```
app/src/main/
├── java/com/actividad01s5appmovil/LoginActivity.java   # barras del sistema + validación local
└── res/
    ├── layout/activity_login.xml        # ← diseño completo de la pantalla
    ├── values/colors.xml                # paleta
    ├── values/dimens.xml                # medidas para teléfonos
    ├── values-sw600dp/dimens.xml        # medidas para tablets (≥ 600dp)
    ├── values/strings.xml               # todos los textos
    ├── values/themes.xml                # tema Material 3 y estilos reutilizables
    └── drawable/                        # iconos vectoriales y fondos
```

## Diseño responsivo con ConstraintLayout

| Técnica | Dónde se usa | Para qué |
|---|---|---|
| `ConstraintLayout` anidado | raíz, contenido y tarjeta | Posicionar todo por restricciones, sin coordenadas absolutas |
| `Guideline` con `layout_constraintGuide_percent` (0.06 / 0.94) | cabecera | Márgenes laterales proporcionales al ancho de la pantalla |
| `layout_width="0dp"` (match constraints) | campos, botones, tarjeta | Los controles ocupan el ancho disponible entre sus restricciones |
| `layout_constraintWidth_max` | tarjeta y logo | Evita que el formulario se estire en tablets; queda centrado |
| `layout_constraintWidth_percent` + `layout_constraintDimensionRatio="1:1"` | logo | El logo escala con la pantalla y se mantiene cuadrado |
| Chains horizontales (`spread`, `spread_inside`, `packed`) | opciones, separador "o", registro, accesos rápidos | Repartir el espacio en columnas iguales o centrar grupos |
| Chain vertical `packed` con `layout_constraintVertical_bias="1.0"` | accesos rápidos + versión | Se van al fondo en pantallas altas y quedan bajo la tarjeta en pantallas pequeñas |
| `Barrier` | debajo de "Recordar usuario" / "¿Olvidaste tu clave?" | El botón siempre queda debajo del elemento más alto, aunque el texto ocupe 2 líneas |
| `layout_constrainedWidth="true"` | textos de las chains | El texto hace salto de línea en lugar de salirse o montarse |
| `Space` como ancla | `espacioSolape` | El fondo amarillo termina a mitad de la tarjeta en cualquier tamaño |
| `NestedScrollView` + `fillViewport` | contenedor principal | En pantallas pequeñas o con teclado abierto se desplaza en vez de recortarse |
| Recursos `@dimen` + `values-sw600dp` | márgenes, textos, botones | Tamaños mayores automáticamente en tablets |
| Unidades `dp` / `sp` | todo el layout | Independencia de la densidad y respeto al tamaño de letra del usuario |
| Edge-to-edge con `WindowInsets` | `LoginActivity.java` | El amarillo se extiende bajo la barra de estado sin tapar contenido |

El layout no tiene vistas personalizadas ni código que modifique el diseño, así que se puede
editar directamente en el editor visual (**Design / Split**) de Android Studio.

## Capturas de pantalla

| Teléfono mediano | Teléfono pequeño | Tablet |
|---|---|---|
| ![Teléfono mediano](capturas/01_telefono_mediano.png) | ![Teléfono pequeño](capturas/02_telefono_pequeno.png) | ![Tablet](capturas/03_tablet.png) |

| Validación de campos | Vista Design de Android Studio |
|---|---|
| ![Validación](capturas/04_validacion.png) | ![Editor](capturas/05_editor_android_studio.png) |

## Cómo ejecutarlo

1. Clonar el repositorio y abrir la carpeta en Android Studio.
2. Esperar la sincronización de Gradle.
3. Ejecutar `app` en un emulador o dispositivo con Android 14 (API 34) o superior.
