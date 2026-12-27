package pl.spros.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import pl.spros.entity.Restaurant;
import pl.spros.repository.RestaurantRepository;
import pl.spros.service.RestaurantService;

import java.util.List;

@RestController
@RequestMapping("/api/restaurants")
public class RestaurantController {
    private final RestaurantService restaurantService;
    public RestaurantController(RestaurantService restaurantService){
        this.restaurantService = restaurantService;
    }

    @GetMapping
    public List<Restaurant> all(){
        return restaurantService.findAll();
    }

    @GetMapping("/{slug}")
    public Restaurant bySlug(@PathVariable String slug){
        return restaurantService.bySlug(slug);
    }
}
