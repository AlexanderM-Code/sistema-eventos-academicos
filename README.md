# Sistema de Registro de Participación en Eventos Académicos

Este proyecto es una aplicación Spring Boot que gestiona la participación de estudiantes en eventos académicos.

## Aplicación de los pilares de la Programación Orientada a Objetos (POO)

### 1. Encapsulamiento
**¿Cómo se protege el acceso directo a los atributos de las clases `Event` y `Student`? ¿Qué mecanismos se usan para acceder y modificar estos datos?**

El acceso a los atributos de las clases `Event` y `Student` se protege declarándolos como `private`. Esto asegura que los datos no puedan ser modificados directamente desde fuera de la clase. Para interactuar con estos atributos, se utilizan métodos públicos conocidos como `getters` (para obtener el valor) y `setters` (para modificar el valor), permitiendo un acceso controlado y seguro.

### 2. Abstracción
**¿Qué detalles se ocultan en las clases de servicio (`EventService`, `StudentService`) y cómo se simplifica el uso de estas funcionalidades desde los controladores?**

Las clases de servicio abstraen la lógica de negocio y el manejo de datos. Por ejemplo, `StudentService` oculta los detalles de cómo se busca un estudiante o cómo se le inscribe en un evento (la interacción con el `StudentRepository` y la manipulación de listas en memoria). Los controladores solo necesitan invocar métodos simples como `enrollStudentInEvent(studentId, event)`, sin preocuparse por la implementación subyacente. Esto simplifica el código del controlador y lo hace más legible.

### 3. Herencia
**Aunque no se usa herencia explícita en este proyecto, ¿cómo se podría aplicar si se quisiera extender el comportamiento de los eventos para incluir tipos especializados (por ejemplo, eventos con certificación)?**

Se podría crear una clase base `Event` (como la actual) y luego extenderla para crear tipos de eventos más específicos. Por ejemplo, una clase `CertifiedEvent` podría heredar de `Event` y añadir atributos adicionales como `certificationProvider` o un método `generateCertificate()`. De esta manera, `CertifiedEvent` reutilizaría las propiedades y métodos comunes de `Event` mientras añade su propio comportamiento especializado.

### 4. Polimorfismo
**¿Dónde se podría aplicar polimorfismo en este proyecto si se agregaran diferentes tipos de estudiantes o eventos con comportamientos distintos?**

Si tuviéramos diferentes tipos de eventos que heredan de una clase base `Event` (por ejemplo, `Workshop` y `Conference`), podríamos tratarlos a todos como objetos `Event` en una lista. Al recorrer la lista y llamar a un método común (por ejemplo, `getDetails()`), cada objeto respondería de acuerdo a su implementación específica (polimorfismo). Lo mismo aplicaría si tuviéramos diferentes tipos de `Student` (como `UndergraduateStudent` y `PostgraduateStudent`) con métodos que varían según el tipo, como `calculateTuition()`.
