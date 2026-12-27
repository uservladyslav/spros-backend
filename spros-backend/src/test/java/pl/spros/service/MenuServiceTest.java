package pl.spros.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import pl.spros.entity.Product;
import pl.spros.repository.CategoryRepository;
import pl.spros.repository.ProductRepository;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class MenuServiceTest {
    @Mock
    private CategoryRepository categoryRepository;

    @Mock
    private ProductRepository productRepository;

    @InjectMocks
    private MenuService menuService;

    @Test
    void productByCategoriesReturnsProductsFromRepository(){
        when(productRepository.findByCategoryIdAndAvailableTrue(1L))
                .thenReturn(List.of(new Product()));

        List<Product> result = menuService.productsByCategories(1L);

        assertEquals(1, result.size());
    }
}
