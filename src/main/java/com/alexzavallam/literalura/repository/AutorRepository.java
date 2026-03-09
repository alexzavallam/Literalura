
package com.alexzavallam.literalura.repository;

import com.alexzavallam.literalura.model.Autor;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface AutorRepository extends JpaRepository<Autor,Long> {

 List<Autor> findByNacimientoLessThanEqualAndFallecimientoGreaterThanEqual(Integer year1,Integer year2);

}
