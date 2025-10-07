package g2.demo.Entities;

import jakarta.persistence.*;
import lombok.*;

import java.util.Date;

@Entity
@Table(name = "PREMIOS")
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class PremiosEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "SEQ_PREMIOS")
    @SequenceGenerator(name = "SEQ_PREMIOS", sequenceName = "SEQ_PREMIOS", allocationSize = 1)
    @Column(name = "ID_PREMIO")
    private Long idCritica;

    @ManyToOne
    @JoinColumn(name = "ID_PELICULA", nullable = false)
    private PeliculasEntity pelicula;

    @Column(name = "NOMBRE_PREMIO", nullable = false)
    private String nombrePremio;

    @Column(name = "CATEGORIA")
    private String categoriaPremio;

    @Column(name = "ANO_PREMIO", nullable = false)
    private int anoPremio;

    @Column(name = "RESULTADO", nullable = false)
    private String resultadoPremio;

    @Column(name = "FECHA_REGISTRO", nullable = false)
    private Date fechaRegistroPremio;
}
