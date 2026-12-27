package pl.spros.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import pl.spros.entity.Restaurant;
import pl.spros.repository.RestaurantRepository;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class RestaurantServiceTest {

    @Mock
    private RestaurantRepository restaurantRepository;

    @InjectMocks
    private RestaurantService restaurantService;

    @Test
    void findAllReturnsRestaurantsFromRepository(){
        when(restaurantRepository.findAll()).thenReturn(List.of(new Restaurant()));
        List<Restaurant> result = restaurantService.findAll();
        assertEquals(1, result.size());
    }

}
