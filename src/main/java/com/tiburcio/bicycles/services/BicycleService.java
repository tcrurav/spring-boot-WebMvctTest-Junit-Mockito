package com.tiburcio.bicycles.services;

import java.util.List;
import java.util.Optional;

import com.tiburcio.bicycles.entities.Bicycle;

public interface BicycleService {
	List<Bicycle> findAll();
	List<Bicycle> findByBrandContaining(String brand);
	Optional<Bicycle> findById(long idBicycle);
	Bicycle save(Bicycle bicycle);
	void deleteById(long idBicycle);
	void deleteAll();
	void update(Bicycle bicycle, long idBicycle);
}
