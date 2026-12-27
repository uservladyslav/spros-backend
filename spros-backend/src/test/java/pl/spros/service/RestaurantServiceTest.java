package pl.spros.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import pl.spros.entity.Restaurant;
import pl.spros.exception.NotFoundException;
import pl.spros.repository.RestaurantRepository;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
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

    @Test
    void bySlugThrowsWhenNotFound(){
        when(restaurantRepository.findBySlugAndActiveTrue("Unknown"))
                .thenReturn(Optional.empty());
        assertThrows(NotFoundException.class, () -> restaurantService.bySlug("Unknown"));
    }
}
