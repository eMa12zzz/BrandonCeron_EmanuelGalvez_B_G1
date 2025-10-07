package g2.demo.Service;

import g2.demo.Entities.PeliculasEntity;
import g2.demo.Models.DTO.PeliculasDTO;
import g2.demo.Repositories.PeliculasRepo;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class PeliculasService {

    private final PeliculasRepo peliculasRepo;

    public List<PeliculasDTO>fidAll(){
        return peliculasRepo.findAll().stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    public PeliculasDTO crear(PeliculasDTO dto){
        PeliculasEntity entity = PeliculasEntity.builder()
                .idPelicula(dto.getIdPelicula())
                .tituloPelicula(dto.getTituloPelicula())
                .directorPelicula(dto.getDirectorPelicula())
                .generoPelicula(dto.getGeneroPelicula())
                .anoEstrenoPelicula(dto.getAnoEstrenoPelicula())
                .duracionMinPelicula(dto.getDuracionMinPelicula())
                .fechaCreacionPelicula(dto.getFechaCreacionPelicula())
                .build();
        PeliculasEntity guardado = peliculasRepo.save(entity);
        return convertToDTO(guardado);
    }

    public Optional<PeliculasDTO>actualizar(Long id, PeliculasDTO dto){
        return peliculasRepo.findById(id).map(entity -> {
           if (dto.getTituloPelicula()!=null){
               entity.setTituloPelicula(dto.getTituloPelicula());
           }
           if (dto.getDirectorPelicula()!=null){
               entity.setDirectorPelicula(dto.getDirectorPelicula());
           }
           if (dto.getGeneroPelicula()!=null){
               entity.setGeneroPelicula(dto.getGeneroPelicula());
           }
           if (dto.getAnoEstrenoPelicula()>0){
               entity.setAnoEstrenoPelicula(dto.getAnoEstrenoPelicula());
           }
            if (dto.getDuracionMinPelicula()>0){
                entity.setDuracionMinPelicula(dto.getDuracionMinPelicula());
            }
            if (dto.getFechaCreacionPelicula()!=null){
                entity.setFechaCreacionPelicula(dto.getFechaCreacionPelicula());
            }
            PeliculasEntity actualizado = peliculasRepo.save(entity);
            return convertToDTO(actualizado);
        });
    }

    public boolean eliminar(Long id){
        if (peliculasRepo.existsById(id)){
            peliculasRepo.deleteById(id);
            return true;
        }
        return false;
    }

    private PeliculasDTO convertToDTO(PeliculasEntity entity){
        return PeliculasDTO.builder()
                .idPelicula(entity.getIdPelicula())
                .tituloPelicula(entity.getTituloPelicula())
                .generoPelicula(entity.getGeneroPelicula())
                .anoEstrenoPelicula(entity.getAnoEstrenoPelicula())
                .duracionMinPelicula(entity.getDuracionMinPelicula())
                .fechaCreacionPelicula(entity.getFechaCreacionPelicula())
                .build();
    }
}
