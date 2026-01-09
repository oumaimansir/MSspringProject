package com.example.demo.repositories;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.example.demo.entities.Sensor;
import java.util.List;

@Repository
public interface SensorRepository extends JpaRepository<Sensor, Long>{
	

}
