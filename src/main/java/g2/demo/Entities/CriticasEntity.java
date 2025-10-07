package g2.demo.Entities;

import jakarta.persistence.*;
import lombok.*;

import java.util.Date;

@Entity
@Table(name = "CRITICAS")
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CriticasEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "SEQ_CRITICAS")
    @SequenceGenerator(name = "SEQ_CRITICAS", sequenceName = "SEQ_CRITICAS", allocationSize = 1)
    @Column(name = "ID_CRITICA")
    private Long idCritica;

    @ManyToOne
    @JoinColumn(name = "ID_PELICULA", nullable = false)
    private PeliculasEntity pelicula;

    @Column(name = "AUTOR_CRITICA", nullable = false)
    private String autorCritica;

    @Column(name = "MEDIO_PUBLICACION")
    private String medioPublicacionCritica;

    @Column(name = "CALIFICACION", nullable = false)
    private int calificacionCritica;

    @Column(name = "COMENTARIO")
    private String comentarioCritica;

    @Column(name = "FECHA_CRITICA", nullable = false)
    private Date fechaCritica;
}
