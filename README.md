# 🔐 Java Login

> Aplicación de escritorio en **Java 21 (Swing)** con sistema de login, ventana principal y calculadora integrada — empaquetada como **`.exe` nativo de Windows** con runtime incluido (sin necesidad de instalar Java).

![Java](https://img.shields.io/badge/Java_21-ED8B00?logo=openjdk&logoColor=white)
![Swing](https://img.shields.io/badge/GUI-Swing-blue)
![Maven](https://img.shields.io/badge/Maven-C71A36?logo=apachemaven&logoColor=white)
![Windows](https://img.shields.io/badge/Build-.exe_(jpackage)-0078D6?logo=windows&logoColor=white)

---

## 📌 Qué hace

- **Ventana de Login:** autenticación de usuario con validación de credenciales antes de dar acceso a la aplicación.
- **Ventana Principal:** menú de la aplicación una vez autenticado.
- **Calculadora integrada:** calculadora funcional construida con Swing, accesible desde la ventana principal.
- **Distribución nativa:** el proyecto incluye un build con `jpackage` que genera `Java-Login.exe` con su propio runtime de Java embebido — el usuario final no necesita tener Java instalado.

## 🗂️ Estructura

```
src/main/java/PROYECTO_X/
├── PROYECTO_X.java      # Punto de entrada (main)
├── Login.java/.form     # Ventana de autenticación (Swing GUI Designer)
├── Principal.java/.form # Ventana principal tras login exitoso
└── Calculadora.java     # Calculadora integrada

output/Java-Login/
├── Java-Login.exe       # Ejecutable nativo (jpackage)
├── app/                 # JAR + configuración
└── runtime/             # Runtime de Java embebido
```

## 🚀 Cómo correrlo

### Opción 1 — Ejecutable (Windows, sin instalar Java)

```bash
output/Java-Login/Java-Login.exe
```

### Opción 2 — Desde el código fuente

**Requisitos:** Java 21+ y Maven

```bash
git clone https://github.com/krailynd/Java-login.git
cd Java-login
mvn clean package
java -jar target/libs/PROYECTO_X-1.0-SNAPSHOT.jar
```

### Opción 3 — Generar tu propio .exe

```bash
mvn clean package
jpackage --type app-image --input target/libs --name Java-Login \
  --main-jar PROYECTO_X-1.0-SNAPSHOT.jar --dest output
```

## 🧠 Qué demuestra este proyecto

- **POO en Java:** separación de responsabilidades por clase (login, principal, calculadora)
- **Java Swing:** interfaces gráficas con manejo de eventos (`ActionListener`)
- **Maven:** build, empaquetado JAR y gestión del ciclo de vida
- **Distribución de software real:** empaquetado con `jpackage` para entregar un producto instalable a usuarios finales, no solo código

## 🗺️ Roadmap

- [ ] Persistencia de usuarios (archivo o base de datos)
- [ ] Contraseñas hasheadas (nunca en texto plano)
- [ ] Migración de la UI a JavaFX
- [ ] Más herramientas en la ventana principal

---

**Autor:** Elvis Carbajal ([@krailynd](https://github.com/krailynd)) · [elvis-carbajal.vercel.app](https://elvis-carbajal.vercel.app)
