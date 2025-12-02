package com.tiburcio.bicycles.controllers;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.tiburcio.bicycles.entities.Bicycle;
import com.tiburcio.bicycles.services.BicycleService;

@RestController
public class BicycleController {

	@Autowired
	BicycleService bicycleService;

	@GetMapping("/api/bicycles")
	public ResponseEntity<List<Bicycle>> getAllBicycles(@RequestParam(required = false) String brand) {
		try {
			
			if(brand != null) {
				List<Bicycle> bicycles = bicycleService.findByBrandContaining(brand);
				
				if(bicycles.isEmpty()) return new ResponseEntity<>(bicycles, HttpStatus.NO_CONTENT);
				return new ResponseEntity<>(bicycles, HttpStatus.OK);
			}
			
			List<Bicycle> bicycles = bicycleService.findAll();
			if(bicycles.isEmpty()) return new ResponseEntity<>(bicycles, HttpStatus.NO_CONTENT);
			return new ResponseEntity<>(bicycles, HttpStatus.OK);
			
		} catch (Exception e) {
			return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
		}
	}

	@GetMapping("/api/bicycles/{id}")
	public ResponseEntity<Bicycle> getBicycleById(@PathVariable("id") long id) {
		Optional<Bicycle> bicycleData = bicycleService.findById(id);

		if (bicycleData.isPresent()) {
			return new ResponseEntity<>(bicycleData.get(), HttpStatus.OK);
		} else {
			return new ResponseEntity<>(HttpStatus.NOT_FOUND);
		}
	}
	
	@PostMapping("/api/bicycles")
	public ResponseEntity<Bicycle> addBicycle(@RequestBody Bicycle bicycle) {
		Bicycle newBicycle = bicycleService.save(bicycle);

		if (newBicycle != null) {
			return new ResponseEntity<>(newBicycle, HttpStatus.CREATED);
		} else {
			return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
		}
	}

	@PutMapping("/api/bicycles/{id}")
	public ResponseEntity<Bicycle> updateBicycle(@PathVariable("id") long id, @RequestBody Bicycle bicycle) {
		Optional<Bicycle> bicycleData = bicycleService.findById(id);

		if (bicycleData.isPresent()) {
			return new ResponseEntity<>(bicycleService.save(bicycle), HttpStatus.OK);
		} else {
			return new ResponseEntity<>(HttpStatus.NOT_FOUND);
		}
	}

	@DeleteMapping("/api/bicycles/{id}")
	public ResponseEntity<HttpStatus> deleteBicycle(@PathVariable("id") long id) {
		try {
			bicycleService.deleteById(id);
			return new ResponseEntity<>(HttpStatus.NO_CONTENT);
		} catch (Exception e) {
			return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
		}
	}

	@DeleteMapping("/api/bicycles")
	public ResponseEntity<HttpStatus> deleteAllBicycles() {
		try {
			bicycleService.deleteAll();
			return new ResponseEntity<>(HttpStatus.NO_CONTENT);
		} catch (Exception e) {
			return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
		}
	}
}
