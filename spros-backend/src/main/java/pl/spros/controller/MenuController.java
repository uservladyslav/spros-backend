package pl.spros.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import pl.spros.entity.Category;
import pl.spros.entity.Product;
import pl.spros.service.MenuService;

import java.util.Calendar;
import java.util.List;

@RestController
@RequestMapping("/api/menu")
public class MenuController {
    private final MenuService menuService;
    public MenuController(MenuService menuService){
        this.menuService = menuService;
    }

    @GetMapping("/categories")
    public List<Category> categories(){
        return menuService.allCategories();
    }
    @GetMapping("/categories/{categoryId}/products")
    public List<Product> products(@PathVariable Long categoryId){
        return menuService.productsByCategories(categoryId);
    }
}
