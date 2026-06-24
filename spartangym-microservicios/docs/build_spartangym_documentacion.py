from docx import Document
from docx.enum.text import WD_ALIGN_PARAGRAPH
from docx.enum.table import WD_TABLE_ALIGNMENT, WD_CELL_VERTICAL_ALIGNMENT
from docx.shared import Inches, Pt, RGBColor
from docx.oxml import OxmlElement
from docx.oxml.ns import qn


OUTPUT = "docs/SpartanGym_Documentacion_Paso_a_Paso.docx"


def set_cell_shading(cell, fill):
    tc_pr = cell._tc.get_or_add_tcPr()
    shd = OxmlElement("w:shd")
    shd.set(qn("w:fill"), fill)
    tc_pr.append(shd)


def set_cell_text(cell, text, bold=False):
    cell.text = ""
    paragraph = cell.paragraphs[0]
    run = paragraph.add_run(text)
    run.bold = bold
    run.font.name = "Calibri"
    run.font.size = Pt(10)
    cell.vertical_alignment = WD_CELL_VERTICAL_ALIGNMENT.CENTER


def add_heading(doc, text, level=1):
    paragraph = doc.add_heading(text, level=level)
    for run in paragraph.runs:
        run.font.name = "Calibri"
        run.font.color.rgb = RGBColor(46, 116, 181) if level <= 2 else RGBColor(31, 77, 120)
    return paragraph


def add_body(doc, text):
    paragraph = doc.add_paragraph()
    paragraph.paragraph_format.space_after = Pt(6)
    paragraph.paragraph_format.line_spacing = 1.10
    run = paragraph.add_run(text)
    run.font.name = "Calibri"
    run.font.size = Pt(11)
    return paragraph


def add_bullet(doc, text):
    paragraph = doc.add_paragraph(style="List Bullet")
    paragraph.paragraph_format.space_after = Pt(4)
    run = paragraph.add_run(text)
    run.font.name = "Calibri"
    run.font.size = Pt(11)
    return paragraph


def add_number(doc, text):
    paragraph = doc.add_paragraph(style="List Number")
    paragraph.paragraph_format.space_after = Pt(4)
    run = paragraph.add_run(text)
    run.font.name = "Calibri"
    run.font.size = Pt(11)
    return paragraph


def add_code(doc, text):
    paragraph = doc.add_paragraph()
    paragraph.paragraph_format.space_before = Pt(3)
    paragraph.paragraph_format.space_after = Pt(8)
    run = paragraph.add_run(text)
    run.font.name = "Consolas"
    run.font.size = Pt(9)
    return paragraph


def add_table(doc, headers, rows, widths=None):
    table = doc.add_table(rows=1, cols=len(headers))
    table.alignment = WD_TABLE_ALIGNMENT.CENTER
    table.style = "Table Grid"
    hdr_cells = table.rows[0].cells
    for index, header in enumerate(headers):
        set_cell_text(hdr_cells[index], header, bold=True)
        set_cell_shading(hdr_cells[index], "F2F4F7")
        if widths:
            hdr_cells[index].width = Inches(widths[index])
    for row in rows:
        cells = table.add_row().cells
        for index, value in enumerate(row):
            set_cell_text(cells[index], value)
            if widths:
                cells[index].width = Inches(widths[index])
    doc.add_paragraph()
    return table


def build():
    doc = Document()
    section = doc.sections[0]
    section.top_margin = Inches(1)
    section.right_margin = Inches(1)
    section.bottom_margin = Inches(1)
    section.left_margin = Inches(1)

    styles = doc.styles
    styles["Normal"].font.name = "Calibri"
    styles["Normal"].font.size = Pt(11)

    title = doc.add_paragraph()
    title.alignment = WD_ALIGN_PARAGRAPH.CENTER
    run = title.add_run("SpartanGym Microservicios")
    run.bold = True
    run.font.name = "Calibri"
    run.font.size = Pt(24)
    run.font.color.rgb = RGBColor(11, 37, 69)

    subtitle = doc.add_paragraph()
    subtitle.alignment = WD_ALIGN_PARAGRAPH.CENTER
    run = subtitle.add_run("Documentacion paso a paso para estudiar, presentar y explicar el proyecto")
    run.font.name = "Calibri"
    run.font.size = Pt(12)
    run.font.color.rgb = RGBColor(85, 85, 85)

    meta = doc.add_paragraph()
    meta.alignment = WD_ALIGN_PARAGRAPH.CENTER
    run = meta.add_run("Proyecto: Sistema de gestion de gimnasio con microservicios Spring Boot")
    run.font.name = "Calibri"
    run.font.size = Pt(10)
    run.font.color.rgb = RGBColor(85, 85, 85)

    add_heading(doc, "1. Objetivo del documento", 1)
    add_body(
        doc,
        "Este documento explica como quedo organizado SpartanGym, que tecnologias usa, "
        "que hace cada microservicio, como se comunican, que errores aparecieron durante "
        "la configuracion y como se solucionaron. Tambien incluye comandos, configuraciones "
        "y prompts que puedes pegar en ChatGPT para pedir explicaciones mas detalladas.",
    )

    add_heading(doc, "2. Resumen general del proyecto", 1)
    add_body(
        doc,
        "SpartanGym es un backend distribuido para administrar un gimnasio. Esta dividido "
        "en microservicios, donde cada servicio tiene una responsabilidad concreta: usuarios, "
        "clases, inventario, finanzas, planes, rutinas, asistencia, reservas, notificaciones y resenas.",
    )
    add_body(
        doc,
        "La entrada principal del sistema es el API Gateway en el puerto 8090. Los servicios se "
        "registran en Eureka, usan MySQL como base de datos y pueden ejecutarse juntos con Docker Compose.",
    )

    add_heading(doc, "3. Tecnologias utilizadas", 1)
    add_table(
        doc,
        ["Tecnologia", "Uso en el proyecto"],
        [
            ["Java 21", "Lenguaje principal usado por los microservicios Spring Boot."],
            ["Spring Boot 3.5.15", "Framework para crear cada API REST."],
            ["Spring Web", "Permite crear controladores REST con endpoints HTTP."],
            ["Spring Data JPA", "Conecta las entidades Java con tablas de MySQL."],
            ["MySQL 8.4", "Base de datos relacional usada por los servicios."],
            ["Spring Cloud Netflix Eureka", "Registro y descubrimiento de microservicios."],
            ["Spring Cloud Gateway", "Puerta de entrada central para acceder a los servicios."],
            ["OpenFeign", "Cliente HTTP declarativo para comunicacion entre microservicios."],
            ["Swagger/OpenAPI", "Documentacion visual y prueba de endpoints."],
            ["JUnit 5", "Framework de pruebas unitarias."],
            ["Mockito", "Permite simular dependencias en pruebas unitarias."],
            ["Docker", "Empaqueta cada microservicio en contenedores."],
            ["Docker Compose", "Levanta MySQL, Eureka, Gateway y todos los microservicios juntos."],
            ["Maven", "Gestiona dependencias, compilacion y empaquetado."],
            ["Git/GitHub", "Control de versiones y respaldo del proyecto."],
        ],
        widths=[2.1, 4.2],
    )

    add_heading(doc, "4. Estructura principal", 1)
    add_code(
        doc,
        """SpartanGym/
  api-gateway/
  eureka-server/
  autentificacion/
  clase/
  inventario/
  finanzas/
  planes/
  rutinas/
  asistencia/
  reservas/
  notificaciones/
  resenas/
  scripts/
  docker-compose.yml
  README.txt
  .gitignore""",
    )

    add_heading(doc, "5. Microservicios y responsabilidades", 1)
    add_table(
        doc,
        ["Microservicio", "Puerto", "Responsabilidad"],
        [
            ["eureka-server", "8761", "Registro central donde los microservicios se anuncian."],
            ["api-gateway", "8090", "Entrada unica al sistema y Swagger centralizado."],
            ["autentificacion", "8080", "Usuarios, login, registro y roles."],
            ["clase", "8081", "Clases, horarios y disponibilidad."],
            ["inventario", "8082", "Productos, equipos y mantenciones."],
            ["finanzas", "8083", "Pagos, deudas, boletas y membresias."],
            ["planes", "8084", "Planes de gimnasio y membresias."],
            ["rutinas", "8085", "Rutinas, ejercicios y asignaciones."],
            ["asistencia", "8086", "Check-in, check-out y asistencia de usuarios."],
            ["reservas", "8087", "Reservas de clases y validaciones."],
            ["notificaciones", "8088", "Mensajes/notificaciones entre procesos."],
            ["resenas", "8089", "Resenas de usuarios sobre clases."],
        ],
        widths=[1.7, 0.8, 3.8],
    )

    add_heading(doc, "6. Como se comunican los servicios", 1)
    add_body(
        doc,
        "La comunicacion tiene dos niveles. Primero, el usuario entra por el API Gateway. "
        "Segundo, cuando un microservicio necesita datos de otro, usa Feign y Eureka para encontrarlo por nombre.",
    )
    add_code(
        doc,
        """Navegador/Postman/Swagger
        |
        v
API Gateway :8090
        |
        v
Eureka Server :8761  <-- servicios registrados
        |
        v
Microservicios :8080 - :8089
        |
        v
MySQL :3306""",
    )
    add_body(doc, "Ejemplos de comunicacion interna:")
    add_bullet(doc, "asistencia consulta planes y reservas para validar si una asistencia es posible.")
    add_bullet(doc, "reservas consulta planes, clase y notificaciones.")
    add_bullet(doc, "finanzas consulta planes y envia notificaciones.")
    add_bullet(doc, "rutinas consulta usuarios y envia notificaciones.")
    add_bullet(doc, "resenas consulta usuarios y clase.")

    add_heading(doc, "7. Codigo y configuraciones clave", 1)
    add_heading(doc, "7.1 Dependencias principales en Maven", 2)
    add_body(doc, "Estas dependencias aparecen repartidas entre los pom.xml segun el rol de cada servicio:")
    add_code(
        doc,
        """spring-boot-starter-web
spring-boot-starter-data-jpa
mysql-connector-j
spring-cloud-starter-netflix-eureka-client
spring-cloud-starter-openfeign
springdoc-openapi-starter-webmvc-ui
spring-boot-starter-test
mockito-core""",
    )
    add_body(doc, "En el Gateway se usa WebFlux porque Spring Cloud Gateway trabaja de forma reactiva:")
    add_code(
        doc,
        """spring-cloud-starter-gateway
spring-cloud-starter-netflix-eureka-client
springdoc-openapi-starter-webflux-ui""",
    )

    add_heading(doc, "7.2 Eureka Server", 2)
    add_code(
        doc,
        """@SpringBootApplication
@EnableEurekaServer
public class EurekaServerApplication {
    public static void main(String[] args) {
        SpringApplication.run(EurekaServerApplication.class, args);
    }
}""",
    )
    add_code(
        doc,
        """server.port=8761
spring.application.name=spartan-eureka-server
eureka.client.register-with-eureka=false
eureka.client.fetch-registry=false""",
    )

    add_heading(doc, "7.3 Cliente Eureka en un microservicio", 2)
    add_code(
        doc,
        """spring.application.name=spartan-planes
server.port=8084
eureka.client.service-url.defaultZone=${EUREKA_URL:http://localhost:8761/eureka/}""",
    )

    add_heading(doc, "7.4 Feign Client", 2)
    add_body(doc, "Feign permite llamar otro microservicio por nombre, sin escribir URLs fijas como localhost:8084.")
    add_code(
        doc,
        """@FeignClient(name = "spartan-planes")
public interface PlanesClient {
    @GetMapping("/api/v1/membresias/usuario/{usuarioId}/vigente")
    MembresiaVigenteDTO obtenerMembresiaVigente(@PathVariable Long usuarioId);
}""",
    )

    add_heading(doc, "7.5 Swagger/OpenAPI", 2)
    add_body(doc, "Cada servicio tiene una configuracion OpenAPI para mostrar titulo y descripcion.")
    add_code(
        doc,
        """@Configuration
public class OpenApiConfig {
    @Bean
    public OpenAPI customOpenAPI() {
        return new OpenAPI()
            .info(new Info()
                .title("SpartanGym - Asistencia API")
                .version("1.0.0")
                .description("Documentacion de endpoints del microservicio de asistencia."));
    }
}""",
    )

    add_heading(doc, "7.6 Gateway y Swagger centralizado", 2)
    add_body(
        doc,
        "El Gateway publica Swagger UI en el puerto 8090. Para evitar CORS, la documentacion se carga por rutas relativas del Gateway.",
    )
    add_code(
        doc,
        """springdoc.swagger-ui.urls[0].name=asistencia
springdoc.swagger-ui.urls[0].url=/openapi/asistencia

spring.cloud.gateway.routes[10].id=openapi-asistencia
spring.cloud.gateway.routes[10].uri=lb://spartan-asistencia
spring.cloud.gateway.routes[10].predicates[0]=Path=/openapi/asistencia
spring.cloud.gateway.routes[10].filters[0]=SetPath=/v3/api-docs""",
    )

    add_heading(doc, "7.7 Docker Compose", 2)
    add_body(doc, "Docker Compose levanta MySQL y todos los servicios con una sola orden.")
    add_code(
        doc,
        """docker compose up --build -d
docker compose ps
docker compose logs --tail 80 api-gateway""",
    )

    add_heading(doc, "8. Comandos importantes", 1)
    add_table(
        doc,
        ["Comando", "Para que sirve"],
        [
            ["docker compose up --build -d", "Construye y levanta todos los contenedores."],
            ["docker compose ps", "Muestra si los contenedores estan arriba."],
            ["docker compose logs --tail 80 api-gateway", "Revisa logs del Gateway."],
            ["docker compose down", "Detiene los contenedores."],
            ["mvn clean test", "Ejecuta pruebas unitarias."],
            ["mvn clean package -DskipTests", "Compila y genera el jar sin ejecutar pruebas."],
            ["git status", "Muestra cambios pendientes."],
            ["git add .", "Prepara cambios para commit."],
            ["git commit -m \"mensaje\"", "Guarda una version local."],
            ["git push origin rama", "Sube una rama a GitHub."],
        ],
        widths=[2.7, 3.6],
    )

    add_heading(doc, "9. Errores que aparecieron y solucion", 1)
    add_table(
        doc,
        ["Error o problema", "Causa", "Solucion aplicada"],
        [
            [
                "Proyecto duplicado en carpetas con nombres raros",
                "Los archivos se subieron desde carpetas anidadas y duplicadas.",
                "Se reorganizo la estructura para que cada microservicio quedara en una carpeta limpia.",
            ],
            [
                "Java 17 vs Java 21",
                "El proyecto estaba preparado para Java 21, pero la maquina tenia Java 17.",
                "Se instalo JDK 21 para compilar y ejecutar correctamente.",
            ],
            [
                "Spring Boot 4 y Swagger",
                "Springdoc/OpenAPI no era compatible con la configuracion usada.",
                "Se ajusto Spring Boot a 3.5.15 y se agrego springdoc compatible.",
            ],
            [
                "CORS en Swagger",
                "Swagger del Gateway intentaba leer api-docs en puertos directos como 8086.",
                "Se crearon rutas /openapi/... en el Gateway para cargar todo desde localhost:8090.",
            ],
            [
                "Notificaciones en puerto incorrecto",
                "Algunos servicios apuntaban a localhost:8082 en vez del servicio de notificaciones.",
                "Se reemplazo por Feign Client hacia spartan-notificaciones.",
            ],
            [
                "MySQL local ocupando 3306",
                "Laragon tenia MySQL usando el mismo puerto que Docker.",
                "Se detuvo MySQL local para permitir que Docker usara 3306.",
            ],
            [
                "Gateway 503 al inicio",
                "Eureka y los microservicios aun no terminaban de registrarse.",
                "Se espero el registro en Eureka y luego las rutas respondieron bien.",
            ],
            [
                "Permisos de Docker",
                "Docker no permitia acceder al motor sin permisos adecuados.",
                "Se ejecuto con permisos suficientes y se verifico docker compose ps.",
            ],
        ],
        widths=[1.8, 2.2, 2.3],
    )

    add_heading(doc, "10. Verificacion actual del sistema", 1)
    add_body(
        doc,
        "Se verifico que todos los contenedores estaban arriba: MySQL, Eureka, Gateway y los microservicios. "
        "Tambien se comprobo que Swagger/OpenAPI respondia con codigo 200 para todos los servicios.",
    )
    add_code(
        doc,
        """http://localhost:8090/swagger-ui.html
http://localhost:8090/openapi/autentificacion
http://localhost:8090/openapi/clase
http://localhost:8090/openapi/inventario
http://localhost:8090/openapi/finanzas
http://localhost:8090/openapi/planes
http://localhost:8090/openapi/rutinas
http://localhost:8090/openapi/asistencia
http://localhost:8090/openapi/reservas
http://localhost:8090/openapi/notificaciones
http://localhost:8090/openapi/resenas""",
    )

    add_heading(doc, "11. Como presentar el proyecto en clase", 1)
    steps = [
        "Abrir Docker Desktop y confirmar que este funcionando.",
        "Abrir una terminal en la carpeta del proyecto.",
        "Ejecutar docker compose up --build -d si los contenedores no estan activos.",
        "Abrir Eureka en http://localhost:8761 y mostrar los servicios registrados.",
        "Abrir Swagger en http://localhost:8090/swagger-ui.html.",
        "Explicar que el Gateway es la puerta principal del sistema.",
        "Seleccionar 2 o 3 microservicios en Swagger y mostrar sus endpoints.",
        "Probar una operacion GET sencilla, por ejemplo planes o clases.",
        "Explicar que cada servicio tiene su propia responsabilidad y base de datos.",
        "Cerrar diciendo que Docker permite levantar todo el sistema de forma ordenada.",
    ]
    for step in steps:
        add_number(doc, step)

    add_heading(doc, "12. Que debes aprender primero", 1)
    add_bullet(doc, "Java basico y programacion orientada a objetos: clases, objetos, metodos, interfaces.")
    add_bullet(doc, "Spring Boot: controladores, servicios, repositorios, DTOs y entidades.")
    add_bullet(doc, "APIs REST: GET, POST, PUT, DELETE, codigos HTTP y JSON.")
    add_bullet(doc, "Bases de datos MySQL y JPA: tablas, relaciones, repositories.")
    add_bullet(doc, "Microservicios: separacion por responsabilidades, Gateway y Eureka.")
    add_bullet(doc, "Docker: imagenes, contenedores, puertos y docker-compose.")
    add_bullet(doc, "Pruebas: JUnit y Mockito para probar servicios sin depender de todo el sistema.")
    add_bullet(doc, "Git/GitHub: ramas, commits, push y pull request.")

    add_heading(doc, "13. Prompts para pegar en ChatGPT", 1)
    add_body(doc, "Puedes pegar estos textos en ChatGPT para estudiar el proyecto por partes.")
    add_code(
        doc,
        """Prompt 1:
Estoy aprendiendo microservicios con Spring Boot. Explicame de forma simple que hace un API Gateway, Eureka Server y un microservicio cliente usando este proyecto SpartanGym como ejemplo.

Prompt 2:
Explicame este flujo: Swagger UI -> API Gateway -> Eureka -> microservicio -> MySQL. Usa ejemplos con los servicios asistencia, planes y reservas.

Prompt 3:
Ensenyame como funciona un controlador, un servicio, un repositorio, un DTO y una entidad en Spring Boot. Usa ejemplos de un sistema de gimnasio.

Prompt 4:
Explicame Docker Compose linea por linea para un proyecto con MySQL, Eureka, Gateway y varios microservicios Spring Boot.

Prompt 5:
Explicame que es CORS y por que Swagger fallo cuando intentaba cargar http://localhost:8086/v3/api-docs desde http://localhost:8090.

Prompt 6:
Explicame JUnit y Mockito con un ejemplo de prueba para un servicio de inventario o notificaciones.

Prompt 7:
Actua como profesor de Ingenieria Informatica y hazme preguntas para defender este proyecto SpartanGym en una presentacion oral.""",
    )

    add_heading(doc, "14. Resumen para defensa oral", 1)
    add_body(
        doc,
        "SpartanGym es un sistema backend de gestion de gimnasio basado en microservicios. "
        "Cada microservicio maneja un area del negocio. Eureka permite que los servicios se descubran, "
        "el Gateway centraliza el acceso, Swagger documenta los endpoints, MySQL guarda los datos y Docker "
        "permite ejecutar todo el sistema de forma reproducible.",
    )
    add_body(
        doc,
        "La mejora principal fue transformar un proyecto desordenado en una arquitectura mas clara: se agrego "
        "Eureka, Gateway, OpenAPI, Docker, pruebas con JUnit/Mockito, configuracion por variables de entorno y "
        "comunicacion interna con Feign.",
    )

    doc.save(OUTPUT)


if __name__ == "__main__":
    build()
