package g2.demo.Repositories;

import g2.demo.Entities.PeliculasEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PeliculasRepo extends JpaRepository<PeliculasEntity, Long> {

}
