# 📦 Evaluación Práctica EcoLogistics (Opción A)

Este proyecto implementa una **API RESTful** para la gestión de envíos, utilizando **Apache Camel** para la integración y procesamiento de datos. La solución se enfoca en la carga inicial de datos desde un archivo CSV y la exposición de endpoints REST para interactuar con la información en tiempo real.

## 🚀 Tecnologías Utilizadas

- **Java 17** - Lenguaje de programación principal
- **Apache Maven** - Herramienta de gestión de proyectos y construcción
- **Apache Camel 3.22.1** - Framework de integración para definir rutas y procesar mensajes
- **Camel Undertow** - Componente de Camel para la creación de endpoints REST
- **Camel Jackson** - Componente de Camel para la serialización/deserialización JSON
- **Log4j2** - Sistema de logging para la aplicación

## 📂 Estructura del Proyecto

```
evaluacion-practica-ecologistics/
├── src/
│   └── main/
│       ├── java/com/example/
│       │   ├── model/
│       │   │   └── Envio.java              # Modelo de datos para un envío
│       │   ├── repo/
│       │   │   └── EnvioRepo.java          # Repositorio en memoria para gestionar envíos
│       │   ├── Routes.java                 # Definición de las rutas de Apache Camel
│       │   └── MainApp.java                # Clase principal para iniciar la aplicación
│       └── resources/
│           └── log4j2.xml                  # Configuración del sistema de logging
├── envios.csv                              # Archivo CSV con datos iniciales de envíos
├── openapi.yaml                            # Definición de la API REST en formato OpenAPI 3.0
├── postman_collection.json                 # Colección de Postman para probar los endpoints
├── README.md                               # Documentación del proyecto
├── reflexion.md                            # Documento de reflexión sobre la evaluación
├── pom.xml                                 # Archivo de configuración de Maven
└── logs/                                   # Directorio para los archivos de log generados
```

## ⚙️ Cómo Ejecutar el Proyecto

### Prerrequisitos
- **Java 17** o superior
- **Apache Maven 3.6+**

### 1. Compilar el Proyecto

Desde la raíz del proyecto (donde se encuentra `pom.xml`), ejecuta:

```bash
mvn clean package
```

Este comando:
- Limpia el proyecto
- Descarga las dependencias
- Compila el código fuente
- Genera el archivo `.jar` en la carpeta `target/`

### 2. Iniciar la Aplicación

Una vez compilado, inicia la aplicación:

```bash
mvn exec:java
```

**Resultado esperado:**
```
[INFO] --- exec:3.1.0:java (default-cli) @ evaluacion-practica-ecologistics ---
INFO: starting server: Undertow - 2.2.28.Final
API iniciada en http://localhost:8082
```

### 3. Verificar que la API esté funcionando

Abre una nueva terminal y prueba:

```bash
# Verificar que el puerto esté abierto
netstat -an | findstr :8082

# Probar la API
curl http://localhost:8082/envios
```

## 🌐 Endpoints de la API REST

La API está disponible en `http://localhost:8082` y ofrece los siguientes endpoints:

### 📋 GET /envios
**Descripción:** Obtiene una lista de todos los envíos registrados.

**Método:** `GET`  
**URL:** `http://localhost:8082/envios`

**Respuesta de ejemplo (200 OK):**
```json
[
  {
    "id": "001",
    "cliente": "Juan Pérez",
    "direccion": "Calle 12 #45",
    "estado": "Entregado"
  },
  {
    "id": "002",
    "cliente": "María Gómez",
    "direccion": "Avenida 10 #33",
    "estado": "En tránsito"
  }
]
```

### 🔍 GET /envios/{id}
**Descripción:** Obtiene los detalles de un envío específico por su ID.

**Método:** `GET`  
**URL:** `http://localhost:8082/envios/{id}`

**Ejemplo:** `http://localhost:8082/envios/001`

**Respuesta de ejemplo (200 OK):**
```json
{
  "id": "001",
  "cliente": "Juan Pérez",
  "direccion": "Calle 12 #45",
  "estado": "Entregado"
}
```

**Respuesta de ejemplo (404 Not Found):** Si el ID no existe.

### ➕ POST /envios
**Descripción:** Crea un nuevo envío.

**Método:** `POST`  
**URL:** `http://localhost:8082/envios`  
**Content-Type:** `application/json`

**Cuerpo de la petición:**
```json
{
  "id": "004",
  "cliente": "Ana Torres",
  "direccion": "Av. Central #100",
  "estado": "Pendiente"
}
```

**Respuesta de ejemplo (200 OK):**
```json
{
  "id": "004",
  "cliente": "Ana Torres",
  "direccion": "Av. Central #100",
  "estado": "Pendiente"
}
```

## 📄 Contrato de la API (OpenAPI)

La definición completa del contrato de la API se encuentra en el archivo `openapi.yaml`. Puedes usar herramientas como **Swagger UI** o **Postman** para visualizar y probar la API basándote en esta especificación.

- **Archivo:** `openapi.yaml`

## 🧪 Pruebas con Postman

Se proporciona una colección de Postman (`postman_collection.json`) para facilitar las pruebas de la API.

### Cómo Importar la Colección en Postman

1. **Abre Postman**
2. **Haz clic en "Import"** (botón en la esquina superior izquierda)
3. **Arrastra y suelta** el archivo `postman_collection.json` o haz clic en **"Upload Files"**
4. **Selecciona** el archivo `postman_collection.json` de la raíz del proyecto
5. **Haz clic en "Import"**

### Cómo Probar los Endpoints

1. **Asegúrate** de que la aplicación Java esté ejecutándose (`mvn exec:java`)
2. **En Postman**, expande la colección **"EcoLogistics"**
3. **Selecciona** la petición que deseas probar (ej. `GET /envios`)
4. **Haz clic en "Send"** para enviar la petición y ver la respuesta

### Pruebas con PowerShell (Alternativa)

```powershell
# Listar todos los envíos
Invoke-WebRequest -Uri "http://localhost:8082/envios" -Method GET

# Obtener un envío específico
Invoke-WebRequest -Uri "http://localhost:8082/envios/001" -Method GET

# Crear un nuevo envío
$body = '{"id":"005","cliente":"Test Usuario","direccion":"Calle Test #123","estado":"Pendiente"}'
Invoke-WebRequest -Uri "http://localhost:8082/envios" -Method POST -Body $body -ContentType "application/json"
```

## 📝 Logging

La aplicación utiliza **Log4j2** para el registro de eventos. Los logs se muestran en la consola y se guardan en un archivo:

- **Consola:** Salida estándar de la terminal donde se ejecuta la aplicación
- **Archivo:** `logs/camel.log` (dentro de la carpeta `logs` en la raíz del proyecto)

### Ver Logs en Tiempo Real

```bash
# En Windows (PowerShell)
Get-Content logs/camel.log -Wait -Tail 10

# En Linux/Mac
tail -f logs/camel.log
```

## 🔧 Solución de Problemas

### Error: "Address already in use: bind"
**Causa:** El puerto 8082 ya está siendo utilizado por otra aplicación.

**Solución:**
```powershell

Get-Process | Where-Object {$_.ProcessName -like "*java*"} | Stop-Process -Force


taskkill /F /IM java.exe
```

### Error: "No se encontró envios.csv"
**Causa:** El archivo `envios.csv` no está en la raíz del proyecto.

**Solución:** Asegúrate de que el archivo `envios.csv` esté en la misma carpeta que `pom.xml`.

### Error: "BUILD FAILURE"
**Causa:** Problemas de compilación o dependencias.

**Solución:**
```bash

mvn clean
mvn compile
mvn package
```

## 🏗️ Arquitectura del Proyecto

### Patrón de Integración
- **Message Channel Pattern:** El archivo CSV actúa como canal de entrada
- **REST API Gateway Pattern:** La API REST sirve como punto de entrada único

### Flujo de Datos
```
envios.csv → Apache Camel → EnvioRepo (memoria) → API REST → Cliente
```

### Componentes Principales
- **Envio.java:** Modelo de datos
- **EnvioRepo.java:** Repositorio en memoria
- **Routes.java:** Definición de rutas Camel
- **MainApp.java:** Punto de entrada de la aplicación

## 📊 Características del Proyecto

- ✅ **API REST completa** con 3 endpoints
- ✅ **Carga automática** de datos desde CSV
- ✅ **Almacenamiento en memoria** para acceso rápido
- ✅ **Documentación OpenAPI** incluida
- ✅ **Colección de Postman** para pruebas
- ✅ **Logging configurado** con Log4j2
- ✅ **Manejo de errores** 

## 💡 Reflexión del Proyecto

Se incluye un archivo `reflexion.md` que contiene un análisis profundo sobre:
- Patrones de integración aplicados
- Ventajas y limitaciones del enfoque
- Escalabilidad para entornos complejos
- Reflexiones sobre el aprendizaje

- **Archivo:** `reflexion.md`

## 📋 Checklist de Verificación

Antes de entregar, verifica que:

- [ ] La aplicación se ejecuta sin errores (`mvn exec:java`)
- [ ] GET /envios retorna la lista completa
- [ ] GET /envios/{id} retorna un envío específico
- [ ] POST /envios crea nuevos envíos
- [ ] Los logs se generan correctamente
- [ ] La colección de Postman funciona
- [ ] El archivo OpenAPI está actualizado

## 👨‍💻 Autor

**Mateo Rosero**  
*Evaluación Práctica - Integración de Sistemas*

---

## 📞 Soporte

Si encuentras algún problema o tienes preguntas sobre el proyecto, revisa la sección de **Solución de Problemas** o consulta los logs en `logs/camel.log`.