package pl.spros.service;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import pl.spros.entity.Restaurant;
import pl.spros.repository.RestaurantRepository;

import java.util.List;

@Service
public class RestaurantService {
    private final RestaurantRepository restaurantRepository;
    public RestaurantService(RestaurantRepository restaurantRepository){
        this.restaurantRepository = restaurantRepository;
    }
    @Transactional(readOnly = true)
    public List<Restaurant> findAll(){
        return restaurantRepository.findAll();
    }

}
