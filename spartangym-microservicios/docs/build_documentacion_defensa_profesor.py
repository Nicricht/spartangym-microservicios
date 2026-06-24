from docx import Document
from docx.enum.table import WD_CELL_VERTICAL_ALIGNMENT, WD_TABLE_ALIGNMENT
from docx.enum.text import WD_ALIGN_PARAGRAPH
from docx.oxml import OxmlElement
from docx.oxml.ns import qn
from docx.shared import Inches, Pt, RGBColor


OUTPUT = "docs/SpartanGym_Documentacion_Defensa_Profesor.docx"


def shade(cell, fill):
    tc_pr = cell._tc.get_or_add_tcPr()
    shd = OxmlElement("w:shd")
    shd.set(qn("w:fill"), fill)
    tc_pr.append(shd)


def cell_text(cell, text, bold=False, size=9):
    cell.text = ""
    p = cell.paragraphs[0]
    p.paragraph_format.space_after = Pt(0)
    r = p.add_run(text)
    r.bold = bold
    r.font.name = "Calibri"
    r.font.size = Pt(size)
    cell.vertical_alignment = WD_CELL_VERTICAL_ALIGNMENT.CENTER


def setup_doc():
    doc = Document()
    section = doc.sections[0]
    section.top_margin = Inches(0.8)
    section.right_margin = Inches(0.8)
    section.bottom_margin = Inches(0.8)
    section.left_margin = Inches(0.8)
    section.header_distance = Inches(0.492)
    section.footer_distance = Inches(0.492)
    styles = doc.styles
    styles["Normal"].font.name = "Calibri"
    styles["Normal"].font.size = Pt(11)
    return doc


def heading(doc, text, level=1):
    p = doc.add_heading(text, level=level)
    for r in p.runs:
        r.font.name = "Calibri"
        r.font.color.rgb = RGBColor(46, 116, 181) if level <= 2 else RGBColor(31, 77, 120)
    return p


def body(doc, text):
    p = doc.add_paragraph()
    p.paragraph_format.space_after = Pt(6)
    p.paragraph_format.line_spacing = 1.10
    r = p.add_run(text)
    r.font.name = "Calibri"
    r.font.size = Pt(11)
    return p


def bullet(doc, text):
    p = doc.add_paragraph(style="List Bullet")
    p.paragraph_format.space_after = Pt(4)
    r = p.add_run(text)
    r.font.name = "Calibri"
    r.font.size = Pt(10.5)
    return p


def number(doc, text):
    p = doc.add_paragraph(style="List Number")
    p.paragraph_format.space_after = Pt(4)
    r = p.add_run(text)
    r.font.name = "Calibri"
    r.font.size = Pt(10.5)
    return p


def code(doc, text):
    p = doc.add_paragraph()
    p.paragraph_format.space_before = Pt(2)
    p.paragraph_format.space_after = Pt(8)
    r = p.add_run(text)
    r.font.name = "Consolas"
    r.font.size = Pt(8.3)
    return p


def table(doc, headers, rows, widths=None):
    t = doc.add_table(rows=1, cols=len(headers))
    t.style = "Table Grid"
    t.alignment = WD_TABLE_ALIGNMENT.CENTER
    for i, h in enumerate(headers):
        cell_text(t.rows[0].cells[i], h, bold=True, size=9)
        shade(t.rows[0].cells[i], "E8EEF5")
        if widths:
            t.rows[0].cells[i].width = Inches(widths[i])
    for row in rows:
        cells = t.add_row().cells
        for i, value in enumerate(row):
            cell_text(cells[i], value, size=8.7)
            if widths:
                cells[i].width = Inches(widths[i])
    doc.add_paragraph()
    return t


def callout(doc, title, text):
    t = doc.add_table(rows=1, cols=1)
    t.style = "Table Grid"
    c = t.rows[0].cells[0]
    shade(c, "F4F6F9")
    c.text = ""
    p = c.paragraphs[0]
    p.paragraph_format.space_after = Pt(3)
    r = p.add_run(title + ": ")
    r.bold = True
    r.font.name = "Calibri"
    r.font.size = Pt(10.5)
    r.font.color.rgb = RGBColor(31, 58, 95)
    r2 = p.add_run(text)
    r2.font.name = "Calibri"
    r2.font.size = Pt(10.5)
    doc.add_paragraph()


def build():
    doc = setup_doc()

    title = doc.add_paragraph()
    title.alignment = WD_ALIGN_PARAGRAPH.CENTER
    r = title.add_run("SpartanGym Microservicios")
    r.bold = True
    r.font.name = "Calibri"
    r.font.size = Pt(25)
    r.font.color.rgb = RGBColor(11, 37, 69)

    subtitle = doc.add_paragraph()
    subtitle.alignment = WD_ALIGN_PARAGRAPH.CENTER
    r = subtitle.add_run("Documentacion tecnica para defensa academica, explicacion del codigo y valor profesional")
    r.font.name = "Calibri"
    r.font.size = Pt(12)
    r.font.color.rgb = RGBColor(85, 85, 85)

    meta = doc.add_paragraph()
    meta.alignment = WD_ALIGN_PARAGRAPH.CENTER
    r = meta.add_run("Backend de gestion de gimnasio con Java, Spring Boot, microservicios, Docker, Eureka, Gateway, Swagger, JUnit y Mockito")
    r.font.name = "Calibri"
    r.font.size = Pt(10)
    r.font.color.rgb = RGBColor(85, 85, 85)

    callout(
        doc,
        "Idea central para decir al profesor",
        "SpartanGym no es una sola aplicacion grande; es un ecosistema de microservicios. Cada modulo resuelve una parte del negocio del gimnasio y se comunica por HTTP usando Gateway, Eureka y Feign.",
    )

    heading(doc, "1. Resumen ejecutivo", 1)
    body(
        doc,
        "SpartanGym es un sistema backend distribuido para administrar operaciones de un gimnasio: usuarios, clases, inventario, finanzas, planes, rutinas, asistencia, reservas, notificaciones y resenas. El proyecto se ejecuto con una arquitectura de microservicios para separar responsabilidades, facilitar mantenimiento y demostrar tecnologias usadas en entornos profesionales.",
    )
    body(
        doc,
        "La solucion incluye documentacion de APIs con Swagger/OpenAPI, descubrimiento de servicios con Eureka, entrada centralizada con Spring Cloud Gateway, comunicacion interna con OpenFeign, persistencia con MySQL, pruebas con JUnit/Mockito y ejecucion reproducible con Docker Compose.",
    )

    heading(doc, "2. Objetivos del proyecto", 1)
    for item in [
        "Construir un backend modular para un gimnasio usando microservicios.",
        "Separar cada area del negocio en servicios independientes.",
        "Centralizar el acceso mediante un API Gateway.",
        "Registrar y descubrir servicios con Eureka.",
        "Documentar endpoints con Swagger/OpenAPI para poder probarlos desde navegador.",
        "Usar MySQL para persistencia de datos.",
        "Ejecutar todo con Docker Compose para que funcione igual en otra maquina.",
        "Agregar pruebas unitarias con JUnit y Mockito para demostrar calidad minima.",
    ]:
        bullet(doc, item)

    heading(doc, "3. Tecnologias usadas, para que sirven y valor en el mercado", 1)
    table(
        doc,
        ["Tecnologia", "Uso en SpartanGym", "Valor profesional / de mercado"],
        [
            ["Java 21", "Lenguaje principal de todos los microservicios.", "Muy usado en backend empresarial, banca, retail, seguros, gobierno y sistemas de larga vida."],
            ["Spring Boot 3.5.15", "Framework para crear APIs REST con configuracion rapida.", "Stack backend muy pedido para empleos Java; permite crear servicios productivos rapido."],
            ["Spring Web", "Controladores REST: GET, POST, PUT, DELETE.", "Base de casi cualquier backend moderno que expone APIs."],
            ["Spring Data JPA", "Repositorios y entidades conectadas a MySQL.", "Habilidad clave para trabajar con bases de datos desde Java sin escribir todo SQL manualmente."],
            ["MySQL 8.4", "Base de datos relacional de cada servicio.", "SQL es transversal: se usa en backend, analisis, soporte, BI y administracion de datos."],
            ["Eureka Server", "Registro donde los servicios se anuncian.", "Introduce conceptos de descubrimiento de servicios usados en sistemas distribuidos."],
            ["Spring Cloud Gateway", "Entrada unica al sistema en el puerto 8090.", "Competencia valiosa para arquitecturas cloud, APIs y microservicios."],
            ["OpenFeign", "Llamadas entre microservicios por nombre.", "Ensenya integracion entre servicios y reduce dependencia de URLs fijas."],
            ["Swagger/OpenAPI", "Documentacion interactiva de endpoints.", "Muy valorado porque facilita documentar, probar y consumir APIs profesionalmente."],
            ["JUnit 5", "Ejecucion de pruebas unitarias.", "Las empresas valoran pruebas automatizadas porque reducen errores antes de produccion."],
            ["Mockito", "Mocks para probar servicios sin depender de BD real.", "Habilidad importante en testing backend y buenas practicas."],
            ["Docker", "Contenedores para empaquetar servicios.", "Tecnologia base de DevOps; permite ejecutar igual en desarrollo, QA y produccion."],
            ["Docker Compose", "Levanta todos los contenedores juntos.", "Muy util para demostrar ambientes locales reproducibles."],
            ["Maven", "Dependencias, build y empaquetado.", "Herramienta estandar en proyectos Java profesionales."],
            ["Git/GitHub", "Versionamiento, ramas y respaldo.", "Obligatorio en equipos de desarrollo reales."],
        ],
        widths=[1.35, 2.25, 3.0],
    )

    heading(doc, "4. Arquitectura general", 1)
    body(doc, "El flujo principal de ejecucion es:")
    code(
        doc,
        """Usuario / Navegador / Swagger / Postman
        |
        v
API Gateway (localhost:8090)
        |
        v
Eureka Server (localhost:8761) registra y permite descubrir servicios
        |
        v
Microservicios: 8080 - 8089
        |
        v
MySQL (localhost:3306 en Docker)""",
    )
    body(
        doc,
        "El Gateway no contiene la logica del negocio. Su trabajo es recibir la peticion, identificar a que microservicio corresponde y enrutarla. Eureka permite que el Gateway use nombres como lb://spartan-planes en vez de depender de IPs fijas.",
    )

    heading(doc, "5. Microservicios existentes", 1)
    table(
        doc,
        ["Servicio", "Puerto", "Responsabilidad", "Ejemplo de endpoint"],
        [
            ["eureka-server", "8761", "Registro y descubrimiento de servicios.", "http://localhost:8761"],
            ["api-gateway", "8090", "Entrada principal y Swagger centralizado.", "/swagger-ui.html"],
            ["autentificacion", "8080", "Usuarios, login, registro y roles.", "/api/v1/auth/**"],
            ["clase", "8081", "Clases, horarios y disponibilidad.", "/api/v1/clases/**"],
            ["inventario", "8082", "Productos, equipos y mantenciones.", "/api/v1/productos/**"],
            ["finanzas", "8083", "Pagos, boletas y deudas.", "/api/v1/pagos/**"],
            ["planes", "8084", "Planes y membresias.", "/api/v1/planes/**"],
            ["rutinas", "8085", "Rutinas, ejercicios y asignaciones.", "/api/v1/rutinas/**"],
            ["asistencia", "8086", "Check-in, check-out y asistencias.", "/api/v1/asistencias/**"],
            ["reservas", "8087", "Reservas de clases.", "/api/v1/reservas/**"],
            ["notificaciones", "8088", "Envio y consulta de notificaciones.", "/api/v1/notificaciones/**"],
            ["resenas", "8089", "Opiniones de usuarios sobre clases.", "/api/v1/resenas/**"],
        ],
        widths=[1.35, 0.65, 2.8, 1.8],
    )

    heading(doc, "6. Codigo clave explicado", 1)
    heading(doc, "6.1 API Gateway", 2)
    body(doc, "Este codigo dice: si llega una peticion a /api/v1/asistencias/**, enviala al microservicio spartan-asistencia registrado en Eureka.")
    code(
        doc,
        """spring.cloud.gateway.routes[6].id=asistencia
spring.cloud.gateway.routes[6].uri=lb://spartan-asistencia
spring.cloud.gateway.routes[6].predicates[0]=Path=/api/v1/asistencias/**""",
    )
    body(doc, "Para Swagger se hizo algo parecido, pero con /openapi/asistencia. Asi se evita el error de CORS.")
    code(
        doc,
        """spring.cloud.gateway.routes[16].id=openapi-asistencia
spring.cloud.gateway.routes[16].uri=lb://spartan-asistencia
spring.cloud.gateway.routes[16].predicates[0]=Path=/openapi/asistencia
spring.cloud.gateway.routes[16].filters[0]=SetPath=/v3/api-docs

springdoc.swagger-ui.urls[6].name=asistencia
springdoc.swagger-ui.urls[6].url=/openapi/asistencia""",
    )

    heading(doc, "6.2 Feign Client", 2)
    body(doc, "Feign permite que un servicio llame a otro por nombre. En este ejemplo, asistencia consulta planes para saber si un usuario tiene membresia vigente.")
    code(
        doc,
        """@FeignClient(name = "spartan-planes")
public interface PlanesClient {

    @GetMapping("/api/v1/membresias/usuario/{usuarioId}/vigente")
    MembresiaVigenteDTO buscarMembresiaVigente(@PathVariable Integer usuarioId);
}""",
    )

    heading(doc, "6.3 OpenAPI por microservicio", 2)
    body(doc, "Cada microservicio declara su propia documentacion. Swagger la muestra de forma visual.")
    code(
        doc,
        """@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI asistenciaOpenAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("SpartanGym - Asistencia API")
                        .description("Documentacion de endpoints del microservicio de asistencia.")
                        .version("1.0.0"));
    }
}""",
    )

    heading(doc, "6.4 Docker Compose", 2)
    body(doc, "Docker Compose declara todos los servicios. Cada microservicio recibe variables de entorno para conectarse a MySQL y Eureka dentro de la red Docker.")
    code(
        doc,
        """asistencia:
  build:
    context: ./asistencia
  container_name: spartangym-asistencia
  environment:
    DB_HOST: mysql
    DB_PORT: 3306
    DB_USERNAME: root
    DB_PASSWORD: ""
    EUREKA_URL: http://eureka-server:8761/eureka/
  depends_on:
    mysql:
      condition: service_healthy
    eureka-server:
      condition: service_started
  ports:
    - "8086:8086"
  networks:
    - spartangym-net""",
    )

    heading(doc, "6.5 JUnit y Mockito", 2)
    body(doc, "La prueba valida reglas de negocio sin usar una base de datos real. Mockito simula el repository.")
    code(
        doc,
        """@ExtendWith(MockitoExtension.class)
class NotificacionServiceTest {

    @Mock
    private NotificacionRepository repository;

    @InjectMocks
    private NotificacionService service;

    @Test
    void crearGuardaNotificacionPendienteConCanalEnMayusculas() {
        when(repository.save(any(Notificacion.class))).thenAnswer(invocation -> {
            Notificacion notificacion = invocation.getArgument(0);
            notificacion.setId(1);
            return notificacion;
        });

        NotificacionDTO resultado = service.crear(dto);

        assertEquals(1, resultado.getId());
        assertEquals("EMAIL", resultado.getCanal());
        assertEquals("PENDIENTE", resultado.getEstado());
        verify(repository).save(captor.capture());
    }
}""",
    )

    heading(doc, "7. Bases de datos", 1)
    body(
        doc,
        "El proyecto usa MySQL. En Docker se crea un contenedor mysql:8.4 y un volumen llamado spartangym-mysql-data. El volumen permite que los datos no se pierdan cada vez que se reinicia el contenedor.",
    )
    body(
        doc,
        "Cada microservicio apunta a su base de datos usando variables como DB_HOST, DB_PORT, DB_USERNAME y DB_PASSWORD. En local DB_HOST puede ser localhost; en Docker debe ser mysql porque ese es el nombre del servicio dentro de la red Docker.",
    )

    heading(doc, "8. Documentacion de APIs con Swagger", 1)
    body(
        doc,
        "Swagger UI se abre desde http://localhost:8090/swagger-ui.html. En esa pagina se puede seleccionar cada microservicio y probar endpoints. Para el profesor, esto es muy util porque muestra que el sistema no solo compila, sino que expone una API documentada.",
    )
    for item in [
        "Permite ver rutas, parametros y respuestas esperadas.",
        "Ayuda a probar endpoints sin Postman.",
        "Sirve como documentacion viva para otros desarrolladores.",
        "Demuestra profesionalismo porque las APIs no quedan escondidas en el codigo.",
    ]:
        bullet(doc, item)

    heading(doc, "9. Errores encontrados y como se resolvieron", 1)
    table(
        doc,
        ["Problema", "Explicacion tecnica", "Solucion"],
        [
            ["Carpetas duplicadas", "El repo tenia rutas anidadas como asistencia/asistencia/asistencia.", "Se reorganizo cada microservicio en una carpeta limpia."],
            ["Faltaba notificaciones", "Algunos servicios necesitaban enviar avisos pero no existia servicio dedicado.", "Se creo el microservicio notificaciones en el puerto 8088."],
            ["Java 17 vs Java 21", "El proyecto estaba preparado para Java 21 y la maquina tenia Java 17.", "Se instalo JDK 21 para compilar correctamente."],
            ["Swagger con CORS", "Swagger desde 8090 intentaba leer api-docs en 8086 directo.", "Se enruto /openapi/... por el Gateway para mantener el mismo origen."],
            ["Puerto MySQL ocupado", "Laragon usaba 3306 y Docker tambien necesitaba 3306.", "Se detuvo MySQL local para usar MySQL de Docker."],
            ["Rutas entre servicios con localhost", "Dentro de Docker localhost apunta al contenedor actual, no a otro servicio.", "Se uso Eureka + Feign + nombres de servicio."],
            ["Gateway 503 al arrancar", "Los servicios aun no se habian registrado en Eureka.", "Se espero el registro y se verifico Eureka antes de probar rutas."],
            ["Permisos Docker", "Windows bloqueo acceso al motor de Docker.", "Se ejecuto con permisos adecuados y se verifico docker compose ps."],
        ],
        widths=[1.6, 2.55, 2.4],
    )

    heading(doc, "10. Como demostrar que sabes el proyecto", 1)
    for step in [
        "Abrir Docker Desktop y explicar que Docker ejecuta contenedores aislados.",
        "En terminal, ejecutar docker compose ps para mostrar que todos los servicios estan arriba.",
        "Abrir http://localhost:8761 y explicar que Eureka muestra servicios registrados.",
        "Abrir http://localhost:8090/swagger-ui.html y explicar que el Gateway centraliza Swagger.",
        "Seleccionar asistencia, planes o reservas y mostrar endpoints.",
        "Probar un GET sencillo desde Swagger.",
        "Abrir docker-compose.yml y explicar MySQL, redes, puertos, depends_on y variables.",
        "Abrir application.properties del Gateway y explicar rutas lb://spartan-servicio.",
        "Abrir un FeignClient y explicar comunicacion interna.",
        "Abrir una prueba con Mockito y explicar que no necesita BD real.",
    ]:
        number(doc, step)

    heading(doc, "11. Guion breve para defensa oral", 1)
    body(
        doc,
        "Mi proyecto se llama SpartanGym. Es un sistema backend para administrar un gimnasio. Lo hice con arquitectura de microservicios, porque cada modulo del negocio tiene responsabilidades separadas. Por ejemplo, autenticacion maneja usuarios, planes maneja membresias, reservas maneja reservas de clases, asistencia controla check-in y check-out, y notificaciones centraliza avisos.",
    )
    body(
        doc,
        "La entrada principal es el API Gateway en el puerto 8090. Los microservicios se registran en Eureka, que funciona como registro de servicios. Cuando una peticion llega al Gateway, este busca el servicio correspondiente por nombre y la enruta. Para comunicacion entre microservicios uso Feign, porque evita depender de URLs fijas.",
    )
    body(
        doc,
        "Todo corre con Docker Compose. Eso permite levantar MySQL, Eureka, Gateway y todos los microservicios con una sola instruccion. Tambien agregue Swagger/OpenAPI para documentar endpoints y JUnit/Mockito para pruebas unitarias.",
    )

    heading(doc, "12. Preguntas que podria hacer el profesor", 1)
    qa_rows = [
        ["Por que microservicios?", "Porque separan responsabilidades, hacen el sistema mas mantenible y permiten escalar partes por separado."],
        ["Para que sirve Eureka?", "Para que los servicios se registren y puedan encontrarse por nombre."],
        ["Para que sirve Gateway?", "Para centralizar entrada, rutas, Swagger y evitar que el cliente conozca todos los puertos."],
        ["Por que Docker?", "Para ejecutar el sistema igual en otra maquina, sin instalar cada servicio manualmente."],
        ["Que problema resuelve Feign?", "Permite llamadas HTTP entre servicios usando interfaces Java y nombres registrados en Eureka."],
        ["Que es Swagger?", "Una interfaz visual generada desde OpenAPI para ver y probar endpoints REST."],
        ["Que es Mockito?", "Una herramienta para simular dependencias, por ejemplo un repository, durante pruebas unitarias."],
        ["Que mejora faltaria?", "Seguridad JWT completa en Gateway, validaciones mas profundas, CI/CD, logs centralizados y pruebas de integracion."],
    ]
    table(doc, ["Pregunta", "Respuesta sugerida"], qa_rows, widths=[2.0, 4.5])

    heading(doc, "13. Mejoras futuras profesionales", 1)
    for item in [
        "Agregar autenticacion JWT centralizada en el Gateway.",
        "Proteger endpoints por roles: ADMIN, ENTRENADOR, CLIENTE.",
        "Agregar Spring Boot Actuator para health checks por servicio.",
        "Agregar Testcontainers para pruebas de integracion con MySQL real en contenedor.",
        "Agregar GitHub Actions para compilar y probar automaticamente cada push.",
        "Usar variables de entorno seguras para contrasenas en vez de valores vacios.",
        "Agregar observabilidad: logs centralizados, metricas y trazas distribuidas.",
        "Agregar versionado de API: /api/v1, /api/v2.",
    ]:
        bullet(doc, item)

    heading(doc, "14. Comandos importantes", 1)
    table(
        doc,
        ["Comando", "Uso"],
        [
            ["docker compose up --build -d", "Construye y levanta todo el sistema."],
            ["docker compose ps", "Verifica contenedores activos."],
            ["docker compose logs --tail 80 api-gateway", "Mira logs recientes del Gateway."],
            ["docker compose down", "Detiene contenedores."],
            ["mvn clean test", "Ejecuta pruebas."],
            ["mvn clean package -DskipTests", "Compila los jars sin pruebas."],
            ["git status", "Muestra cambios del repositorio."],
            ["git log --oneline -5", "Muestra commits recientes."],
        ],
        widths=[2.6, 3.9],
    )

    heading(doc, "15. Valor academico y profesional", 1)
    body(
        doc,
        "Academicamente, el proyecto demuestra backend, arquitectura distribuida, bases de datos, APIs REST, documentacion, pruebas y despliegue local. Profesionalmente, estas tecnologias aparecen en perfiles de backend Java, desarrollador full stack, DevOps junior, QA automation y soporte tecnico avanzado.",
    )
    body(
        doc,
        "El valor no esta solo en que el proyecto funcione, sino en poder explicar por que cada tecnologia existe: Java da estructura, Spring Boot acelera APIs, MySQL persiste datos, Docker hace reproducible el entorno, Eureka y Gateway ordenan la arquitectura, Swagger comunica la API, y JUnit/Mockito prueban el comportamiento.",
    )

    heading(doc, "16. Referencias consultadas", 1)
    refs = [
        "Spring Boot Reference: https://docs.spring.io/spring-boot/reference/index.html",
        "Docker Overview: https://docs.docker.com/get-started/docker-overview/",
        "Spring Cloud Netflix: https://docs.spring.io/spring-cloud-netflix/reference/spring-cloud-netflix.html",
        "Spring Cloud OpenFeign: https://docs.spring.io/spring-cloud-openfeign/reference/",
        "JUnit User Guide: https://docs.junit.org/6.1.0/overview.html",
        "Mockito: https://site.mockito.org/",
        "MySQL Documentation: https://dev.mysql.com/doc/",
        "OpenAPI Specification: https://spec.openapis.org/oas/latest.html",
    ]
    for ref in refs:
        bullet(doc, ref)

    doc.save(OUTPUT)


if __name__ == "__main__":
    build()
