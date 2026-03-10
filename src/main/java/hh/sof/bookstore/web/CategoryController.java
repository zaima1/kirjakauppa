package hh.sof.bookstore.web;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

import hh.sof.bookstore.domain.CategoryRepository;
import hh.sof.bookstore.domain.Category;

@Controller
public class CategoryController {

    private final CategoryRepository categoryRepository;

    CategoryController (CategoryRepository categoryRepository){
        this.categoryRepository = categoryRepository;
    }

    @GetMapping("/categorylist")
    public String categoryList(Model model){
         model.addAttribute("category", categoryRepository.findAll());
        return "categorylist"; // categorylist.html
    }
    
    @GetMapping("/newcategory")
    public String newCategory(Model model){
        model.addAttribute("category", new Category());
        return"addcategory";
    }

    @PostMapping("/savecategory")
    public String saveCategory(@ModelAttribute Category category, Model model){
         categoryRepository.save(category);
          model.addAttribute("category", category);
            return "redirect:/categorylist"; 
        }
}
