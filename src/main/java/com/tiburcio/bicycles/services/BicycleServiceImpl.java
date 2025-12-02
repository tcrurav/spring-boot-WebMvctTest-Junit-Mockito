package com.tiburcio.bicycles.services;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.tiburcio.bicycles.entities.Bicycle;
import com.tiburcio.bicycles.repositories.BicycleRepository;

@Service
public class BicycleServiceImpl implements BicycleService{

	@Autowired
	BicycleRepository bicycleRepository;

	@Override
	public List<Bicycle> findAll() {
		return (List<Bicycle>) bicycleRepository.findAll();
	}

	@Override
	public Bicycle save(Bicycle bicycle) {
		return bicycleRepository.save(bicycle);
	}

	@Override
	public void deleteById(long idBicycle) {
		bicycleRepository.deleteById(idBicycle);
	}
	
	@Override
	public void deleteAll() {
		bicycleRepository.deleteAll();
	}

	@Override
	public void update(Bicycle bicycle, long idBicycle) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public Optional<Bicycle> findById(long idBicycle) {
		
		return bicycleRepository.findById(idBicycle);
	}

	@Override
	public List<Bicycle> findByBrandContaining(String brand) {
		return bicycleRepository.findByBrandContaining(brand);
	}

}
