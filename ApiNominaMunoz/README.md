# API Nómina Munoz

Proyecto Spring Boot que expone datos de nóminas desde un archivo JSON y ofrece vistas HTML simples.

**Resumen**
- **Propósito:** Proveer endpoints REST y páginas HTML para consultar nóminas de ejemplo.
- **Datos:** `data/nominas.json` (el repositorio crea el archivo si no existe).

**Ejecutar localmente**
1. Desde la raíz del proyecto (donde está `pom.xml`) ejecutar:

```powershell
mvn clean package
mvn spring-boot:run
```

2. La aplicación se levantará por defecto en `http://localhost:8080`.

**Endpoints disponibles**
- `GET /prueba` : Devuelve un texto simple para comprobar que la API está viva.
- `GET /nomina` : Devuelve la lista completa de nóminas en formato JSON.
- `GET /htmlnomina` : Página HTML con el listado de nóminas y enlaces a detalles.
- `GET /htmlnomina/{index}` : Página HTML con detalle y cálculos de la nómina en la posición `{index}`.
- `GET /test.html` : Página estática (creada en `src/main/resources/static`) para pruebas desde el navegador.

**Ejemplos de uso (curl / PowerShell)**

Obtener estado simple:
```powershell
curl http://localhost:8080/prueba
```

Obtener JSON de nóminas:
```powershell
curl http://localhost:8080/nomina
```

Abrir la página de pruebas en el navegador:

Visitar `http://localhost:8080/test.html` y usar la interfaz para listar y abrir detalles.

**Notas técnicas**
- Los datos se leen/escriben mediante `co.edu.udistrital.ApiNominaMunoz.util.StorageJSON`.
- El repositorio utiliza la ruta relativa `data/nominas.json` en el directorio de trabajo.
- Los controladores relevantes están en `src/main/java/co/edu/udistrital/ApiNominaMunoz/controller`.

Si quieres que agregue endpoints para crear/editar nóminas (POST/PUT/DELETE) puedo implementarlos.
