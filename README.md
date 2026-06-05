# SRE-FIUNA: Sistema de Registro de Proyectos de Extensión 

Este proyecto es una aplicación de escritorio desarrollada en Java para la Dirección de Extensión Universitaria de la Facultad de Ingeniería de la UNA (FIUNA). Permite registrar, clasificar y gestionar el financiamiento de proyectos de extensión mediante una interfaz gráfica interactiva, asegurando la persistencia de los datos.

Este sistema fue desarrollado como práctica integral de la asignatura **Programación Orientada a Objetos**.

##  Características Principales

- **Registro Clasificado:** Permite registrar proyectos de tipo "Social" (con comunidad beneficiada) o de "Investigación" (con línea de investigación) aprovechando el Polimorfismo.
- **Interfaz Dinámica:** Formulario inteligente construido con Java Swing. Los campos de financiación externa (Monto y Fuente) se habilitan o deshabilitan visualmente dependiendo de las necesidades del proyecto.
- **Persistencia Binaria:** Autoguardado y lectura de objetos en un archivo `proyectos.dat` utilizando el framework de Colecciones y Serialización.
- **Exportación de Reportes:** Generación de un resumen legible por humanos en formato `reporte.txt` mediante `BufferedWriter`.
- **Reglas de Negocio Estrictas:** Implementación de excepciones personalizadas (`DuracionInvalidaException`) para garantizar que la duración de los proyectos esté dentro del rango permitido (1 a 24 meses).

##  Estructura del Proyecto (Arquitectura)

El código fuente respeta una estricta separación de responsabilidades dividida en 4 paquetes:

*  `modelo`: Entidades del sistema (`Proyecto`, `ProyectoSocial`, `ProyectoInvestigacion`).
*  `persistencia`: Acceso a datos y almacenamiento (`GestorGenerico<T>`, `ArchivoGestor`).
*  `excepciones`: Control de errores personalizados (`DuracionInvalidaException`).
*  `gui`: Interfaz gráfica del usuario (`VentanaProyectos`).

##  Tecnologías Utilizadas

* **Lenguaje:** Java (JDK 8 o superior)
* **GUI:** Java Swing (Diseñado con Matisse / Beans Binding)
* **Paradigma:** Programación Orientada a Objetos (Herencia, Polimorfismo, Clases Abstractas, Tipos Genéricos).

##  Cómo ejecutar el proyecto

1. Asegúrate de tener instalado el **JDK** y un IDE compatible (se recomienda fuertemente **Apache NetBeans**).
2. Clona o descarga el proyecto en tu computadora.
3. Abre el proyecto en NetBeans (`File > Open Project`).
4. Navega hasta el paquete `gui` y busca el archivo `VentanaProyectos.java`.
5. Haz clic derecho sobre el archivo y selecciona **"Run File"** (o presiona `Shift + F6`).

> **Nota sobre los datos:** La primera vez que ejecutes el programa, la lista aparecerá vacía. Al registrar tu primer proyecto, el sistema creará automáticamente el archivo `proyectos.dat` en la carpeta raíz del proyecto.
