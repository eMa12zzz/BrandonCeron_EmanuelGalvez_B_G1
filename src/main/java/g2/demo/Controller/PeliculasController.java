package g2.demo.Controller;

import g2.demo.Models.DTO.PeliculasDTO;
import g2.demo.Service.PeliculasService;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/peliculas")
@CrossOrigin("*")
@RequiredArgsConstructor
public class PeliculasController {

    @Autowired
    private final PeliculasService peliculasService;

    @GetMapping("/get")
    public ResponseEntity<List<PeliculasDTO>>getAll(){
        try {
            List<PeliculasDTO>peliculas = peliculasService.fidAll();
            return ResponseEntity.ok(peliculas);
        }catch (Exception e){
            return ResponseEntity.internalServerError().build();
        }
    }

    @PostMapping("/new")
    public ResponseEntity<PeliculasDTO>crearPelicula(@RequestBody PeliculasDTO peliculasDTO){
        try {
            PeliculasDTO nuevaPelicula = peliculasService.crear(peliculasDTO);
            return ResponseEntity.ok(nuevaPelicula);
        }catch (Exception e){
            return ResponseEntity.badRequest().build();
        }
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<PeliculasDTO>actualizar(@PathVariable Long id, @RequestBody PeliculasDTO peliculasDTO){
        try {
            return peliculasService.actualizar(id, peliculasDTO)
                    .map(ResponseEntity::ok)
                    .orElse(ResponseEntity.notFound().build());
        }catch (Exception e){
            return ResponseEntity.badRequest().build();
        }
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<Void>eliminar(@PathVariable Long id){
        try {
            boolean eliminado = peliculasService.eliminar(id);
            return eliminado ? ResponseEntity.noContent().build():ResponseEntity.notFound().build();
        }catch (Exception e){
            return ResponseEntity.internalServerError().build();
        }
    }

}
