# SanrioDex 💖✨

**SanrioDex** es una aplicación de Android moderna y encantadora diseñada para los amantes de los personajes de Sanrio. Funciona como una enciclopedia visual (estilo Pokédex) donde puedes explorar, buscar y conocer los detalles de tus personajes favoritos como Hello Kitty, Kuromi, Cinnamoroll y muchos más.

---

## 🚀 Características (Features)

✅ **Autenticación con Firebase:**
*   Sistema de **Registro** y **Login** real utilizando Firebase Auth.
*   **Sesión Automática:** La app recuerda al usuario para que no tenga que loguearse cada vez.
*   Validaciones de correo y contraseña con mensajes de error personalizados.

🎨 **Diseño Visual PRO (Sanrio Style):**
*   Interfaz basada en **Jetpack Compose** con Material 3.
*   Paleta de colores rosados y pasteles personalizada (`PinkPrimary`, `WhiteSoft`, etc.).
*   Componentes con bordes redondeados (`RoundedCornerShape`) y sombras elegantes.
*   **Animaciones:** Transiciones suaves y efectos de escala en las tarjetas de personajes.

🔍 **Exploración y Búsqueda:**
*   **Grid Adaptativo:** Lista de personajes que se ajusta a cualquier tamaño de pantalla.
*   **Buscador Inteligente:** Filtra los 100 personajes en tiempo real por nombre.
*   **Pantalla de Detalle:** Información completa, descripción y universo de cada personaje con scroll suave.

🖼️ **Gestión de Imágenes:**
*   Carga de imágenes optimizada desde internet usando la librería **Coil**.
*   Sistema de **Placeholders** y manejo de errores (si no hay internet, verás un icono cute de error).

---

## 🛠️ Stack Tecnológico

*   **Lenguaje:** [Kotlin](https://kotlinlang.org/)
*   **UI:** [Jetpack Compose](https://developer.android.com/jetpack/compose) (Material 3)
*   **Arquitectura:** MVVM (Model-View-ViewModel)
*   **Backend:** [Firebase Authentication](https://firebase.google.com/docs/auth)
*   **Navegación:** Compose Navigation
*   **Carga de Imágenes:** Coil
*   **Inyección de dependencias:** Version Catalogs (libs.versions.toml)

---

## 📋 Requisitos Previos

1.  Android Studio Ladybug o superior.
2.  Dispositivo físico o emulador con Android 8.0 (API 26) o superior.
3.  Conexión a internet (para cargar imágenes y autenticación).

---

## ⚙️ Configuración (Setup)

Para que la parte de Firebase funcione en una copia nueva:
1.  Crea un proyecto en [Firebase Console](https://console.firebase.google.com/).
2.  Añade una aplicación Android con el package name `com.example.sanriodex`.
3.  Descarga el archivo `google-services.json` y colócalo en la carpeta `app/`.
4.  Activa **Email/Password** en la sección de Authentication de Firebase.

---

## 📂 Estructura del Proyecto

```text
com.example.sanriodex
 ├─ data
 │   ├─ local        # Base de datos de los 100 personajes (SanrioData)
 │   └─ repository   # Lógica de acceso a datos
 ├─ domain
 │   └─ model        # Clases de datos (CharacterItem, CharacterDetail)
 ├─ ui
 │   ├─ screens
 │   │   ├─ login    # Pantalla de acceso y registro + ViewModel
 │   │   ├─ list     # Pantalla principal (Grid + Buscador)
 │   │   └─ detail   # Detalle del personaje seleccionado
 │   ├─ theme        # Colores, tipografía y tema de Sanrio
 │   └─ MainActivity # Punto de entrada y NavHost
 └─ ...
```

---

## 🎀 Créditos

Diseñado con amor para la comunidad fan de Sanrio. 
*Imágenes cortesía de Sanrio Wiki Fandom.*

---
✨ *¡Que disfrutes explorando el mundo de Sanrio!* ✨
