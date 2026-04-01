# Conversor de Monedas - Práctico 1

Esta es una aplicación de Android desarrollada en Java que permite realizar conversiones de divisas entre Dólares (USD) y Euros (EUR). La aplicación permite al usuario configurar dinámicamente el tipo de cambio y realizar cálculos precisos con validación de datos.

## Características

*   **Conversión Bidireccional:** Permite convertir de Dólares a Euros y viceversa mediante el uso de RadioButtons.
*   **Gestión del Tipo de Cambio:** El usuario puede visualizar y modificar el valor de conversión actual directamente desde la interfaz.
*   **Validación de Entradas:** Controla que los campos no estén vacíos, que los números sean positivos y que se haya seleccionado una opción de conversión.
*   **Redondeo Automático:** Los resultados se muestran redondeados a dos decimales.
*   **Interfaz Intuitiva:** Incluye un botón para limpiar todos los campos y reiniciar la operación.

## Implementación del Patrón MVVM

La aplicación sigue la arquitectura **MVVM (Model-View-ViewModel)** para separar la lógica de negocio de la interfaz de usuario, facilitando el mantenimiento y la escalabilidad.

### 1. View (Vista)
Representada por `MainActivity`. 
*   Se encarga únicamente de mostrar los datos al usuario y capturar sus interacciones.
*   Utiliza **ViewBinding** para acceder de manera segura a los componentes del layout (`activity_main.xml`).
*   **Observa** los cambios en los datos a través de objetos `LiveData` expuestos por el ViewModel.

### 2. ViewModel
Representado por `MainActivityViewModel`.
*   Extiende de `AndroidViewModel`, lo que permite que los datos sobrevivan a cambios de configuración (como la rotación de pantalla).
*   Contiene la **lógica de negocio**: fórmulas de conversión, reglas de redondeo y validaciones.
*   Expone el estado de la UI mediante **LiveData** (por ejemplo: el resultado del cálculo, mensajes de error o el texto de los botones).

### 3. Model (Modelo)
En esta implementación simplificada, el modelo reside en el estado interno del ViewModel y las constantes definidas, representando la información del tipo de cambio y los valores numéricos procesados.

---
*Desarrollado como parte del plan de estudios de Programación para Dispositivos Móviles.*