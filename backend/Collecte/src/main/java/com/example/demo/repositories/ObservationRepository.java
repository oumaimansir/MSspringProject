package com.example.demo.repositories;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.example.demo.entities.Observation;
import java.time.Instant;
import java.util.List;

@Repository
public interface ObservationRepository extends JpaRepository<Observation, Long>{
	List<Observation> findTop10ByCapteurIdOrderByDateDesc(Long capteurId);
	 //List<Observation> findByDateAfter(Instant since);
}
