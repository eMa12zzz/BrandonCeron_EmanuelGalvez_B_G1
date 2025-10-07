package g2.demo.Models.DTO;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Date;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class PeliculasDTO {

    private Long idPelicula;

    @NotBlank(message = "es obligatorio el titulo de la pelicula")
    private String tituloPelicula;

    private String directorPelicula;

    private String generoPelicula;

    private int anoEstrenoPelicula;

    private int duracionMinPelicula;

    @NotNull(message = "La fecha en la que fue creada es obligatoria")
    private Date fechaCreacionPelicula;
}
