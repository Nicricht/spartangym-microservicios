package com.spartangym.resenas.config;

import com.spartangym.resenas.model.Resena;
import com.spartangym.resenas.repository.ResenaRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.time.LocalDateTime;
import java.util.List;

@Configuration
public class ResenaDataLoader {

    @Bean
    public CommandLineRunner cargarDatosInicialesResenas(ResenaRepository repository) {
        return args -> {

            if (repository.count() > 0) {
                System.out.println("MS Reseñas: ya existen datos cargados. No se insertan reseñas duplicadas.");
                return;
            }

            LocalDateTime ahora = LocalDateTime.now();

            Resena resena1 = new Resena();
            resena1.setUsuarioId(1);
            resena1.setClaseId(null);
            resena1.setProfesorId(null);
            resena1.setTipoResena("GIMNASIO");
            resena1.setCalificacion(5);
            resena1.setComentario("Excelente gimnasio, buen ambiente y máquinas completas.");
            resena1.setEstado("PUBLICADA");
            resena1.setFechaCreacion(ahora.minusDays(10));
            resena1.setFechaActualizacion(ahora.minusDays(9));

            Resena resena2 = new Resena();
            resena2.setUsuarioId(2);
            resena2.setClaseId(null);
            resena2.setProfesorId(null);
            resena2.setTipoResena("GIMNASIO");
            resena2.setCalificacion(4);
            resena2.setComentario("El gimnasio es bueno, pero faltan más máquinas para piernas.");
            resena2.setEstado("PENDIENTE");
            resena2.setFechaCreacion(ahora.minusDays(8));
            resena2.setFechaActualizacion(null);

            Resena resena3 = new Resena();
            resena3.setUsuarioId(1);
            resena3.setClaseId(1);
            resena3.setProfesorId(null);
            resena3.setTipoResena("CLASE");
            resena3.setCalificacion(5);
            resena3.setComentario("La clase de Spinning fue intensa, ordenada y muy motivadora.");
            resena3.setEstado("PUBLICADA");
            resena3.setFechaCreacion(ahora.minusDays(7));
            resena3.setFechaActualizacion(ahora.minusDays(6));

            Resena resena4 = new Resena();
            resena4.setUsuarioId(2);
            resena4.setClaseId(2);
            resena4.setProfesorId(null);
            resena4.setTipoResena("CLASE");
            resena4.setCalificacion(4);
            resena4.setComentario("La clase de Yoga estuvo bien explicada y el ambiente fue tranquilo.");
            resena4.setEstado("PENDIENTE");
            resena4.setFechaCreacion(ahora.minusDays(6));
            resena4.setFechaActualizacion(null);

            Resena resena5 = new Resena();
            resena5.setUsuarioId(3);
            resena5.setClaseId(3);
            resena5.setProfesorId(null);
            resena5.setTipoResena("CLASE");
            resena5.setCalificacion(2);
            resena5.setComentario("La clase de Boxeo empezó tarde y faltó organización.");
            resena5.setEstado("OCULTA");
            resena5.setFechaCreacion(ahora.minusDays(5));
            resena5.setFechaActualizacion(ahora.minusDays(4));

            Resena resena6 = new Resena();
            resena6.setUsuarioId(1);
            resena6.setClaseId(null);
            resena6.setProfesorId(4);
            resena6.setTipoResena("PROFESOR");
            resena6.setCalificacion(5);
            resena6.setComentario("El profesor explica muy bien y corrige la técnica con paciencia.");
            resena6.setEstado("PUBLICADA");
            resena6.setFechaCreacion(ahora.minusDays(4));
            resena6.setFechaActualizacion(ahora.minusDays(3));

            Resena resena7 = new Resena();
            resena7.setUsuarioId(2);
            resena7.setClaseId(null);
            resena7.setProfesorId(5);
            resena7.setTipoResena("PROFESOR");
            resena7.setCalificacion(3);
            resena7.setComentario("El profesor domina el tema, pero podría explicar más lento.");
            resena7.setEstado("PENDIENTE");
            resena7.setFechaCreacion(ahora.minusDays(3));
            resena7.setFechaActualizacion(null);

            Resena resena8 = new Resena();
            resena8.setUsuarioId(3);
            resena8.setClaseId(null);
            resena8.setProfesorId(4);
            resena8.setTipoResena("PROFESOR");
            resena8.setCalificacion(1);
            resena8.setComentario("Comentario oculto por moderación administrativa.");
            resena8.setEstado("OCULTA");
            resena8.setFechaCreacion(ahora.minusDays(2));
            resena8.setFechaActualizacion(ahora.minusDays(1));

            repository.saveAll(List.of(
                    resena1,
                    resena2,
                    resena3,
                    resena4,
                    resena5,
                    resena6,
                    resena7,
                    resena8
            ));

            System.out.println("MS Reseñas: datos iniciales cargados correctamente.");
        };
    }
}