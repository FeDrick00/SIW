package com.cucina.cucina.spring.repository;
import java.util.List;

import org.springframework.data.repository.CrudRepository;
import com.cucina.cucina.spring.model.Recensione;

public interface RecensioneRepository extends CrudRepository<Recensione, Long>{
	
	List<Recensione> findByRicettaId(Long id);

}
