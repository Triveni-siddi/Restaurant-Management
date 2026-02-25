package com.vcube.restaurantservice.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.vcube.restaurantservice.model.FoodItems;
import com.vcube.restaurantservice.repo.FoodItemsRepo;
import com.vcube.restaurantservice.repo.RestaurantRepo;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class FoodItemsService {
	
	//Business Logic without boiler plate code
	
	@Autowired
	 FoodItemsRepo  foodItemsRepo ;
	

	@Autowired
	RestaurantRepo restaurantRepo;
	public FoodItems createFoodItems(FoodItems foodItems){
		return foodItemsRepo.save(foodItems);
	}
	
	public List<FoodItems> findByRestaurantId(long rId){
		return foodItemsRepo.findByRestaurantId(rId);
	}

	
	
}
