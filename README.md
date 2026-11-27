# Proyecto Base Retrofit – App Android con la API de Dragon Ball

Proyecto base para la clase práctica. Vas a construir una app Android en **Kotlin** que consume la
[API de Dragon Ball](https://web.dragonball-api.com/documentation) y muestra los personajes en una lista
(imagen + nombre), y vas a trabajar con **Git y GitHub usando una rama propia**.

> El repositorio solo trae la **estructura de carpetas y archivos**. El código lo escribiremos juntos en clase.

---

## 1. Requisitos previos

Instala y configura todo esto **antes** de la clase.

| Recurso | Para qué | Enlace |
|---|---|---|
| **Android Studio** (recomendado) o **IntelliJ IDEA** con el plugin de Android | IDE para escribir, compilar y ejecutar la app | [Android Studio](https://developer.android.com/studio) · [IntelliJ IDEA](https://www.jetbrains.com/idea/download/) |
| **JDK 21** | Gradle se ejecuta con Java 21 (ver nota abajo) | [Adoptium Temurin 21](https://adoptium.net/temurin/releases/?version=21) |
| **Android SDK 35** (Android 15) | Versión con la que compila el proyecto | Desde *SDK Manager* del IDE |
| **Emulador Android** o un celular con *Depuración USB* | Ejecutar la app (Android 7.0 / API 24 o superior) | *Device Manager* del IDE |
| **Git** | Control de versiones | [git-scm.com](https://git-scm.com/downloads) |
| **Cuenta de GitHub** | Clonar el repositorio y subir tus cambios | [github.com/signup](https://github.com/signup) |
| **Conexión a Internet** | La app consume una API pública; Gradle descarga dependencias | — |

> **¿IntelliJ o Android Studio?** Android Studio está construido sobre IntelliJ IDEA y ya trae todo lo
> necesario para Android. Si usas IntelliJ IDEA, verifica que el plugin **Android** esté activo
> (*Settings → Plugins*) y que tengas el **Android SDK** configurado.

> **¿Por qué JDK 21?** Las versiones recientes del IDE traen Java 25, pero Kotlin 2.0.21 y el plugin de
> Android 8.13 no funcionan con Java 25 (verás un error que solo dice `25.0.x`). El archivo
> [`gradle/gradle-daemon-jvm.properties`](gradle/gradle-daemon-jvm.properties) le indica a Gradle que use
> Java 21, así que solo necesitas tenerlo instalado. Si el IDE no lo encuentra, selecciónalo en
> *Settings → Build, Execution, Deployment → Build Tools → Gradle → Gradle JDK*.

### Verifica tu instalación

Abre una terminal y ejecuta:

```powershell
git --version
```

```powershell
java -version
```

Configura tu identidad en Git (solo la primera vez):

```powershell
git config --global user.name "Tu Nombre"
```

```powershell
git config --global user.email "tu-correo@ejemplo.com"
```

> Usa el mismo correo de tu cuenta de GitHub para que tus commits aparezcan asociados a tu perfil.

---

## 2. Tecnologías y librerías del proyecto

Ya están declaradas en [`app/build.gradle.kts`](app/build.gradle.kts) y
[`gradle/libs.versions.toml`](gradle/libs.versions.toml). No necesitas instalarlas a mano: Gradle las
descarga al sincronizar.

| Librería | Versión | Uso |
|---|---|---|
| Kotlin | 2.0.21 | Lenguaje |
| Android Gradle Plugin | 8.13.1 | Compilación |
| Retrofit + Gson Converter | 2.11.0 | Peticiones HTTP y conversión de JSON a objetos |
| Kotlin Coroutines (vía `lifecycle-runtime-ktx`) | 2.8.0 | Llamadas a la API sin bloquear la pantalla |
| RecyclerView | 1.4.0 | Lista de personajes |
| Glide | 4.14.2 | Cargar imágenes desde una URL |
| Material Components / AppCompat | 1.10.0 / 1.6.1 | Componentes visuales |

El permiso de Internet ya está en [`AndroidManifest.xml`](app/src/main/AndroidManifest.xml):

```xml
<uses-permission android:name="android.permission.INTERNET"/>
```

---

## 3. Estructura del proyecto

```
proyectobase-retrofit/
├── app/
│   ├── build.gradle.kts              ← dependencias del módulo
│   └── src/main/
│       ├── AndroidManifest.xml       ← permisos y Activity principal
│       ├── java/com/example/projectretrofit/
│       │   ├── data/                 ← modelos (data class) del JSON
│       │   │   ├── Characters.kt
│       │   │   └── CharacterDetail.kt
│       │   ├── services/             ← Retrofit: interfaz y cliente HTTP
│       │   │   └── Service.kt
│       │   ├── adapter/              ← Adapter + ViewHolder del RecyclerView
│       │   │   └── CharacterAdapter.kt
│       │   └── main/                 ← Activities (pantallas)
│       │       ├── Pantalla.kt
│       │       └── DetallePersonaje.kt
│       └── res/layout/
│           ├── pantallaweb.xml       ← pantalla con el RecyclerView
│           ├── detallepersonaje.xml  ← pantalla de detalle de un personaje
│           ├── character.xml         ← diseño de cada elemento de la lista
│           └── mainprincipal.xml
├── gradle/libs.versions.toml         ← catálogo de versiones
├── build.gradle.kts
└── settings.gradle.kts
```

| Carpeta | Qué vas a programar |
|---|---|
| `data` | La `data class Character` con los campos que devuelve la API (`name`, `image`, …) |
| `services` | La interfaz de Retrofit con los `@GET` y el objeto que crea el cliente con la `BASE_URL` |
| `adapter` | El `CharacterAdapter` que pinta cada personaje (nombre + imagen con Glide) |
| `main` | La Activity `Pantalla`, que configura el RecyclerView y llama a la API con corrutinas, y `DetallePersonaje`, que recibe el `id` del personaje tocado y muestra su detalle |
| `data` (detalle) | `CharacterDetail`, con todos los campos que devuelve `characters/{id}` |

> Las clases vienen **vacías** (`class Character { }`, `interface RetrofitService { }`, etc.) para que las
> completes en clase. `Pantalla` ya hereda de `ComponentActivity` y está registrada en el manifest, así que
> el proyecto compila y la app abre (en blanco) desde el inicio.

---

## 4. API de Dragon Ball

- **Documentación:** https://web.dragonball-api.com/documentation
- **URL base:** `https://dragonball-api.com/api/`
- **Autenticación:** no requiere API key. Es pública y gratuita.

### Endpoints que usaremos

| Método | Endpoint | Descripción |
|---|---|---|
| GET | `characters?page=1&limit=10` | Lista paginada de personajes |
| GET | `characters/{id}` | Detalle de un personaje (incluye planeta de origen y transformaciones) |
| GET | `characters?race=Saiyan` | Filtro por `name`, `race`, `gender` o `affiliation` (devuelve un **arreglo**, sin paginación) |
| GET | `planets?page=1&limit=10` | Lista paginada de planetas |
| GET | `transformations` | Lista de transformaciones |

Puedes probarlos directamente en el navegador, por ejemplo:
https://dragonball-api.com/api/characters?page=1&limit=10

### Respuesta de `GET /characters` (paginada)

La lista **no** es un arreglo directo: viene dentro de `items`.

```json
{
  "items": [
    {
      "id": 1,
      "name": "Goku",
      "ki": "60.000.000",
      "maxKi": "90 Septillion",
      "race": "Saiyan",
      "gender": "Male",
      "description": "El protagonista de la serie...",
      "image": "https://dragonball-api.com/characters/goku_normal.webp",
      "affiliation": "Z Fighter",
      "deletedAt": null
    }
  ],
  "meta":  { "totalItems": 58, "itemCount": 10, "itemsPerPage": 10, "totalPages": 6, "currentPage": 1 },
  "links": { "first": "...", "previous": "", "next": "...", "last": "..." }
}
```

> **Pista:** necesitarás una clase que represente esta respuesta (por ejemplo, una con
> `val items: List<Character>`) además de la clase `Character`.

---

## 5. Clonar el proyecto

1. Inicia sesión en GitHub.
2. Abre el repositorio del curso y copia la URL desde el botón verde **Code**.
3. En una terminal, ubícate en la carpeta donde quieras guardar el proyecto y clónalo:

```powershell
git clone https://github.com/<usuario-del-docente>/proyectobase-retrofit.git
```

```powershell
cd proyectobase-retrofit
```

4. Abre la carpeta en **Android Studio / IntelliJ** (*File → Open*) y espera a que termine
   **Gradle Sync**. Si pide instalar el SDK 35 o actualizar algo, acepta.
5. Ejecuta la app (▶ *Run 'app'*) en el emulador para comprobar que todo compila.

> El docente te dará acceso como colaborador del repositorio para que puedas subir tu rama.
> Acepta la invitación que llega a tu correo o en https://github.com/notifications.

---

## 6. Trabajo con Git: una rama por estudiante

Nadie trabaja directamente sobre `main` ni `develop`. Cada estudiante crea **su propia rama** a partir
de `develop`.

```
main      ← versión estable (solo el docente integra aquí)
 └─ develop   ← rama de integración
      ├─ feature/jperez
      ├─ feature/mlopez
      └─ feature/<tu-usuario>
```

### Convención de nombres

`feature/<tu-usuario-de-github>` — en minúsculas, sin espacios ni tildes. Ejemplo: `feature/jperez`.

### Flujo de trabajo

**1. Actualiza `develop` y crea tu rama**

```powershell
git checkout develop
```

```powershell
git pull origin develop
```

```powershell
git checkout -b feature/<tu-usuario>
```

**2. Trabaja y guarda tus cambios con commits pequeños**

```powershell
git status
```

```powershell
git add .
```

```powershell
git commit -m "feat: crear modelo Character"
```

**3. Sube tu rama a GitHub** (la primera vez con `-u`)

```powershell
git push -u origin feature/<tu-usuario>
```

**4. Abre un Pull Request** en GitHub desde `feature/<tu-usuario>` hacia `develop`, describe lo que hiciste
y espera la revisión del docente.

**5. Mantén tu rama al día** si `develop` cambió:

```powershell
git pull origin develop
```

### Mensajes de commit

Usa prefijos cortos y descriptivos ([Conventional Commits](https://www.conventionalcommits.org/es/)):

| Prefijo | Cuándo usarlo | Ejemplo |
|---|---|---|
| `feat:` | Nueva funcionalidad | `feat: consumir endpoint de personajes` |
| `fix:` | Corrección de un error | `fix: cargar imagen con Glide` |
| `style:` | Cambios de diseño/formato | `style: ajustar layout del item` |
| `refactor:` | Reorganizar código sin cambiar el comportamiento | `refactor: mover Retrofit a services` |
| `docs:` | Documentación | `docs: actualizar README` |

### Reglas

- No hagas `push` a `main` ni a `develop`.
- No uses `git push --force` sobre ramas compartidas.
- Haz `commit` seguido y con mensajes claros.
- No subas carpetas generadas (`build/`, `.gradle/`, `local.properties`); ya están en `.gitignore`.

---

## 7. Objetivo de la práctica

Al terminar la clase, tu app debe:

- [ ] Tener la `data class Character` y la clase de respuesta paginada en `data/`.
- [ ] Definir el servicio de Retrofit con `BASE_URL = "https://dragonball-api.com/api/"` en `services/`.
- [ ] Mostrar la lista de personajes (imagen + nombre) en un `RecyclerView` usando el `CharacterAdapter`.
- [ ] Hacer la llamada a la API con corrutinas sin bloquear la interfaz.
- [ ] Tener tus cambios subidos en tu rama `feature/<tu-usuario>` con un Pull Request hacia `develop`.

**Retos opcionales:** mostrar `race` y `ki` en cada tarjeta, abrir una pantalla de detalle con
`characters/{id}`, filtrar por raza o paginar con `page`.

---

## 8. Problemas frecuentes

| Problema | Solución |
|---|---|
| Gradle Sync falla | Revisa tu conexión a Internet y usa *File → Sync Project with Gradle Files*. |
| `SDK location not found` | Instala el SDK desde *SDK Manager*; el IDE crea `local.properties` automáticamente. |
| La lista sale vacía | Verifica el permiso de Internet, la `BASE_URL` (debe terminar en `/`) y que lees `items` de la respuesta. |
| No cargan las imágenes | El campo de la API se llama `image`; revisa el `@SerializedName`. |
| `Permission denied` al hacer `push` | Acepta la invitación de colaborador o revisa que iniciaste sesión en GitHub. |
| `rejected (non-fast-forward)` | Ejecuta `git pull origin <tu-rama>` antes de volver a hacer `push`. |
