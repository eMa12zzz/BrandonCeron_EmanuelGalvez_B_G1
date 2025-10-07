package g2.demo.Entities;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.*;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

@Entity
@Table(name = "PELICULAS")
@Getter @Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class PeliculasEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "SEQ_PELICULAS")
    @SequenceGenerator(name = "SEQ_PELICULAS", sequenceName = "SEQ_PELICULAS", allocationSize = 1)
    @Column(name = "ID_PELICULA")
    private Long idPelicula;

    @Column(name = "TITULO", nullable = false, unique = true)
    private String tituloPelicula;

    @Column(name = "DIRECTOR")
    private String directorPelicula;

    @Column(name = "GENERO")
    private String generoPelicula;

    @Column(name = "ANO_ESTRENO", unique = true)
    private int anoEstrenoPelicula;

    @Column(name = "DURACION_MIN")
    private int duracionMinPelicula;

    @Column(name = "FECHA_CREACION", nullable = false)
    private Date fechaCreacionPelicula;

    @JsonIgnore
    @OneToMany(mappedBy = "pelicula", cascade = CascadeType.ALL)
    private List<CriticasEntity> peliculaC = new ArrayList<>();

    @JsonIgnore
    @OneToMany(mappedBy = "pelicula", cascade = CascadeType.ALL)
    private List<PremiosEntity> peliculaP = new ArrayList<>();
}
