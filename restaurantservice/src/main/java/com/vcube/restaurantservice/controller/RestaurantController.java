package com.vcube.restaurantservice.controller;


import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.vcube.restaurantservice.model.FoodItems;
import com.vcube.restaurantservice.model.Restaurant;
import com.vcube.restaurantservice.service.FoodItemsService;
import com.vcube.restaurantservice.service.RestaurantService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/v1")
@RequiredArgsConstructor
public class RestaurantController {
	
	@Autowired
	RestaurantService restaurantService;
	@Autowired
	FoodItemsService  foodItemsService ;
	
	
	@PostMapping("/addRes")
	public Restaurant createRestaurantInfo(@RequestBody Restaurant restaurant){
		return restaurantService.createRestaurant(restaurant);
	}
	
//	@PostMapping("/additems")
//	public ResponseEntity<FoodItems> createFoodItem(@RequestBody FoodItems foodItems){
//		Restaurant restaurant = restaurantService.findById(foodItems.getRestaurant().getId())
//				.orElseThrow(()->new RuntimeException("Restaurant not found"));
//		
//		foodItems.setRestaurant(restaurant);
//		FoodItems savedFoodItem = foodItemsService.save(foodItems);
//		return ResponseEntity.status(HttpStatus.CREATED).body(savedFoodItem);
//	}
	
	@GetMapping("/getRes/{id}")
	public Restaurant getRestaurantInfo(@PathVariable Long id){
		return restaurantService.getRestaurantInfo(id);
	}

	@PostMapping("addItems")
	public FoodItems addFoodItems(@RequestBody FoodItems foodItems){
		return foodItemsService.createFoodItems(foodItems);
	}

	@GetMapping("getItems/{id}")
	public List<FoodItems> getFoodItems(@PathVariable Long id){
		return foodItemsService.findByRestaurantId(id);
	}
}
