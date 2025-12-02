package com.tiburcio.bicycles.repositories;

import java.util.List;

import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import com.tiburcio.bicycles.entities.Bicycle;

@Repository
public interface BicycleRepository extends CrudRepository<Bicycle, Long>{
	List<Bicycle> findByBrandContaining(String brand);
}
