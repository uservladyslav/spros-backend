package pl.spros.service;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import pl.spros.entity.Category;
import pl.spros.entity.Product;
import pl.spros.repository.CategoryRepository;
import pl.spros.repository.ProductRepository;

import java.util.List;

@Service
public class MenuService {
    private final CategoryRepository categoryRepository;
    private final ProductRepository productRepository;

    public MenuService(CategoryRepository categoryRepository, ProductRepository productRepository){
        this.categoryRepository=categoryRepository;
        this.productRepository = productRepository;
    }
    @Transactional(readOnly = true)
    public List<Category> allCategories(){
        return categoryRepository.findAll();
    }
    @Transactional(readOnly = true)
    public List<Product> productsByCategories(Long categoryId){
        return productRepository.findByCategoryIdAndAvailableTrue(categoryId);
    }
}
