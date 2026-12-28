# Sidelo Installer

**Sidelo by TSun Studio** · Install. Manage. Control.

[English](README.md) | [简体中文](README_CN.md) | **Español** | [日本語](README_JA.md) | [Deutsch](README_DE.md)

[![License: GPL v3](https://img.shields.io/badge/License-GPLv3-blue.svg)](https://www.gnu.org/licenses/gpl-3.0)
[![Última versión](https://img.shields.io/github/v/release/Saeed-io/Sidelo-Installer?label=Estable)](https://github.com/Saeed-io/Sidelo-Installer/releases/latest)
[![Beta](https://img.shields.io/github/v/release/Saeed-io/Sidelo-Installer?include_prereleases&label=Beta)](https://github.com/Saeed-io/Sidelo-Installer/releases)
[![Issues](https://img.shields.io/badge/GitHub-Issues-blue)](https://github.com/Saeed-io/Sidelo-Installer/issues)

> Un instalador de aplicaciones Android moderno y funcional. (Sabes que algunos pájaros no están hechos para estar enjaulados, sus plumas son demasiado brillantes.)

¿Buscas un mejor instalador de aplicaciones? Prueba **Sidelo**.

**Sidelo**, también llamado **Sidelo Installer**, es un instalador moderno de paquetes Android para archivos APK, APKS, APKM y XAPK. El identificador de la aplicación es `io.sidelo.installer`.

Está diseñado para reemplazar instaladores stock u OEM limitados con una interfaz más clara, soporte de paquetes más amplio, perfiles de instalación configurables y flujos privilegiados mediante Shizuku, Root, Dhizuku o el modo de instalador del sistema.

## Si el instalador de paquetes de Android no funciona

Si el instalador stock u OEM se detiene una y otra vez, un APK no se instala o Android indica que la aplicación no se instaló, Sidelo Installer puede encargarse de la instalación como instalador de paquetes independiente. Abre el APK, APKS, APKM, XAPK o ZIP en Sidelo, o establece Sidelo como instalador predeterminado cuando la ROM lo permita.

Sidelo resulta útil en estos casos:

- El instalador integrado se cierra, se detiene o no abre la pantalla de instalación.
- Necesitas un instalador de APK para Android que pueda abrir paquetes divididos (APKS, APKM, XAPK) o APK dentro de un ZIP sin extraerlos primero.
- Quieres un error más claro cuando falla la instalación, por ejemplo un error de análisis, un split ausente, una incompatibilidad de ABI o un conflicto de firma.

Sidelo no repara la aplicación Package Installer del sistema. Android sigue rechazando paquetes corruptos, incompletos, incompatibles con el dispositivo o firmados de forma distinta a una actualización ya instalada. Play Protect y las comprobaciones de instalación del OEM todavía pueden bloquear una instalación. La instalación silenciosa y algunas rutas de compatibilidad OEM requieren Shizuku, Root o Dhizuku, salvo que Sidelo ya esté funcionando como instalador de paquetes del sistema. Fijar Sidelo como instalador predeterminado desde la pantalla principal requiere Shizuku, Root o Dhizuku.

Cuando Sidelo está instalado como aplicación de usuario sin un autorizador privilegiado, concede el permiso **Instalar aplicaciones desconocidas** antes de instalar. Ese aviso se omite cuando Sidelo ya funciona como instalador de paquetes del sistema. Los pasos de configuración y una ayuda más completa están en el [sitio de Sidelo](https://sidelo.tsunstudio.cv/).

## Documentación

La guía de usuario completa, instrucciones de instalación, opciones avanzadas, notas de integración del sistema y FAQ están en el [sitio de documentación](https://sidelo.tsunstudio.cv/). La guía del repositorio está en [README_ES.md](README_ES.md).

## Capacidades principales

- **Formatos de paquete:** APK, APKS, APKM, XAPK, APK dentro de ZIP e instalación por lotes.
- **Flujos de instalación:** instalación por diálogo, instalación en segundo plano con notificación, instalación automática, instalación silenciosa cuando los privilegios lo permiten y progreso Live Activity en Android 16+ en sistemas compatibles.
- **Autorizadores:**
  - **Root:** puede ejecutar todas las operaciones privilegiadas, pero puede ser más lento por el arranque en frío de `app_process`.
  - **Shizuku:** obtiene capacidades shell o root según su modo de activación, y normalmente responde más rápido que Root directo.
  - **Dhizuku:** puede realizar operaciones basadas en DevicePolicyManager, como bloquear el instalador predeterminado e instalar aplicaciones, pero está limitado en otras tareas privilegiadas.
  - **None:** queda completamente limitado por el sistema, pero puede instalar silenciosamente cuando Sidelo funciona como instalador del sistema.
- **Perfiles:** definen cómo se procesan las solicitudes de instalación y desinstalación, incluido el modo de instalación, override del autorizador, metadatos de instalador/solicitante, usuario de destino, DexOpt, borrado automático, selección de splits, listas negras y reglas de firma.
- **Integración del sistema:** Sidelo puede fijarse como instalador predeterminado desde la tarjeta de estado de la pantalla principal, usarse con módulos LSPosed como [InxLocker](https://github.com/Chimioo/InxLocker), o instalarse como reemplazo del instalador del sistema para usuarios avanzados.
- **Interfaz moderna:** Material 3 Expressive y Miuix, modo oscuro, color dinámico, paletas avanzadas, paquetes de iconos del sistema, diálogos con color, notificaciones estándar, Live Activity y notificaciones estilo isla de Xiaomi HyperOS en dispositivos Xiaomi compatibles.
- **Controles de seguridad:** listas negras por nombre de paquete y SharedUID, reglas para firma no coincidente o desconocida, vista previa de permisos, flags de instalación y sugerencias inteligentes de un solo uso para algunos bloqueos.

## Versiones de Android compatibles

- **Soporte completo:** Android SDK 34 - 37.0
- **Soporte limitado:** Android SDK 26 - 33

Soporte limitado significa que Sidelo puede funcionar, pero algunas funciones pueden no estar disponibles o comportarse de forma distinta por limitaciones de Android, OEM o el autorizador.

## Descargas

- **Versiones estables:** https://github.com/Saeed-io/Sidelo-Installer/releases/latest
- **Versiones Preview:** https://github.com/Saeed-io/Sidelo-Installer/releases
- **Compilaciones CI:** https://github.com/Saeed-io/Sidelo-Installer/actions/workflows/auto-preview-dev.yml
- **GitHub Issues:** https://github.com/Saeed-io/Sidelo-Installer/issues

Al reportar errores, intenta reproducirlos con la versión Preview o CI más reciente siempre que sea posible, porque el problema puede estar ya corregido respecto a Stable.

Sidelo se publica ahora como un único APK. El acceso a la red se controla mediante un ajuste dentro de la aplicación. El nombre del archivo publicado conserva `online` únicamente por compatibilidad con clientes antiguos de actualización dentro de la aplicación; ya no identifica una variante de compilación independiente.

## Compilación

Sidelo es un proyecto Android Gradle.

### Requisitos previos

- **JDK 25** con `JAVA_HOME` configurado correctamente.
- Android SDK / Android Studio con la plataforma y herramientas de compilación necesarias.
- Credenciales de GitHub Packages para la dependencia snapshot `miuix`.

### Autenticación de GitHub Packages

GitHub Packages requiere autenticación incluso para paquetes públicos. Añade tu usuario de GitHub y un token personal clásico con el scope `read:packages` al archivo global de propiedades de Gradle:

- Linux / macOS: `~/.gradle/gradle.properties`
- Windows: `%USERPROFILE%\.gradle\gradle.properties`

```properties
gpr.user=YOUR_GITHUB_USERNAME
gpr.key=YOUR_PERSONAL_ACCESS_TOKEN
```

No confirmes estas credenciales en este repositorio.

### Comandos de compilación

Para una compilación debug local:

```bash
./gradlew assembleUnstableDebug
```

Para una compilación de prueba estilo PR con un identificador de aplicación separado:

```bash
./gradlew assemblePreviewDebug -PAPP_ID="io.sidelo.installer.test"
```

## Preguntas comunes

### El instalador de paquetes de Android no funciona. ¿Puede ayudar Sidelo?

Sí, cuando el fallo está en la propia aplicación instaladora: se detiene, no muestra la pantalla de confirmación o no puede abrir el paquete seleccionado. Instala Sidelo, abre el APK o el paquete dividido con él y concede **Instalar aplicaciones desconocidas** si no usas Shizuku, Root o Dhizuku. Si la ROM lo permite, usa Shizuku, Root o Dhizuku para fijar Sidelo como instalador predeterminado desde la tarjeta de estado de la pantalla principal.

Sidelo no puede hacer instalable un paquete defectuoso. Un error de análisis, un certificado ausente, una incompatibilidad de ABI o un conflicto de firma sigue significando que hay que sustituir el APK o el conjunto de splits, o usar una versión adecuada para el dispositivo. La ayuda más completa está en el [sitio de Sidelo](https://sidelo.tsunstudio.cv/).

### No puedo instalar un APK, o Android dice que la aplicación no se instaló

Abre el mismo archivo en Sidelo y lee el error que muestra. Las causas habituales incluyen la falta del permiso **Instalar aplicaciones desconocidas**, poco almacenamiento, un APK dividido ausente, una arquitectura de CPU incompatible o una actualización firmada con otro certificado. Vuelve a descargar el paquete desde una fuente de confianza si Sidelo indica que el APK no es válido o no se pudo analizar.

Si el instalador stock es la parte que falla, usar Sidelo como instalador es la alternativa práctica. Si Android rechaza el paquete en sí, Sidelo muestra ese rechazo y no lo anula.

### ¿Dónde debo reportar errores o hacer preguntas?

Usa [GitHub Issues](https://github.com/Saeed-io/Sidelo-Installer/issues) para bugs reproducibles y feature requests concretas. Las buenas sugerencias también son bienvenidas. Usa [GitHub Issues](https://github.com/Saeed-io/Sidelo-Installer/issues) para preguntas generales y discusiones de compatibilidad.

Antes de abrir un issue, lee [CONTRIBUTING.md](../CONTRIBUTING.md) para conocer los logs y detalles de reproducción requeridos.

### No puedo fijar Sidelo como instalador predeterminado

Algunos sistemas OEM controlan estrictamente el instalador predeterminado. Abre la página del instalador predeterminado desde la tarjeta de estado de la pantalla principal e intenta fijarlo allí. Si la ROM todavía lo impide, usa un módulo LSPosed como [InxLocker](https://github.com/Chimioo/InxLocker).

### HyperOS dice que instalar aplicaciones del sistema requiere un instalador válido

Es una restricción de seguridad del OEM. Sidelo puede declarar metadatos de instalador mediante perfiles, y en HyperOS usa `com.android.shell` como paquete instalador de compatibilidad predeterminado. Este flujo requiere Shizuku o Root; Dhizuku no es suficiente.

### El progreso de instalación por notificación se queda atascado

Algunas ROM restringen agresivamente los servicios en segundo plano. Configura Sidelo sin restricciones de batería/segundo plano si la instalación por notificación se atasca. Sidelo limpia su servicio en primer plano poco después de terminar la instalación.

### ¿Cómo reemplazo el instalador del sistema?

Es un flujo avanzado de alto riesgo. En resumen: usa Core Patch para sobrescribir el APK, flashea un módulo compatible o integra el paquete correspondiente en `super` / una compilación de ROM. Antes de flashear o empaquetar, verifica el nombre de paquete, la ruta de montaje y el archivo de permisos de tu ROM.

Consulta la guía de integración del sistema: https://sidelo.tsunstudio.cv/ o [README_ES.md](README_ES.md) en este repositorio.

## Localización

Informa traducciones faltantes o incorrectas en [GitHub Issues](https://github.com/Saeed-io/Sidelo-Installer/issues).

## Licencia

Copyright (C) [iamr0s](https://github.com/iamr0s) and contributors

Los avisos de copyright originales se conservan en los archivos fuente.

Sidelo se publica bajo la [GNU General Public License v3](http://www.gnu.org/licenses/gpl-3.0).

Si basas tu trabajo en Sidelo, debes cumplir los términos de la licencia de código abierto de la versión específica del código fuente que uses.

## Agradecimientos

Este proyecto usa código de, o se basa en la implementación de, los siguientes proyectos:

- [tiann/KernelSU](https://github.com/tiann/KernelSU)
- [RikkaApps/Shizuku](https://github.com/RikkaApps/Shizuku)
- [zacharee/InstallWithOptions](https://github.com/zacharee/InstallWithOptions)
- [vvb2060/PackageInstaller](https://github.com/vvb2060/PackageInstaller)
- [compose-miuix-ui/miuix](https://github.com/compose-miuix-ui/miuix)
