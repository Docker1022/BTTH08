package ute.controller.admin;

import jakarta.validation.Valid;
import org.springframework.beans.BeanUtils;
import org.springframework.data.domain.*;
import org.springframework.stereotype.Controller;
import org.springframework.ui.ModelMap;
import org.springframework.util.StringUtils;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.ModelAndView;
import ute.entity.CategoryEntity;
import ute.service.ICategoryService;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

@Controller
@RequestMapping("admin/categories")
public class CategoryController {

    private final ICategoryService categoryService;
    public CategoryController(ICategoryService categoryService) { this.categoryService = categoryService; }

    // GET /admin/categories/add
    @GetMapping("add")
    public String add(ModelMap model) {
        model.addAttribute("category", new CategoryEntity());
        model.addAttribute("isEdit", false);
        return "admin/categories/addOrEdit";
    }

    // POST /admin/categories/saveOrUpdate
    @PostMapping("saveOrUpdate")
    public ModelAndView saveOrUpdate(ModelMap model,
                                     @Valid @ModelAttribute("category") CategoryEntity form) {
        CategoryEntity entity = new CategoryEntity();
        BeanUtils.copyProperties(form, entity);
        categoryService.save(entity);

        model.addAttribute("message", "Category is " + (form.getCategoryId() != null ? "edited!" : "saved!"));
        return new ModelAndView("forward:/admin/categories/searchpaginated", model);
    }

    // GET /admin/categories
    @GetMapping("")
    public String list(ModelMap model) {
        List<CategoryEntity> list = categoryService.findAll();
        model.addAttribute("categories", list);
        return "admin/categories/list";
    }

    // GET /admin/categories/edit/{categoryId}
    @GetMapping("edit/{categoryId}")
    public ModelAndView edit(ModelMap model, @PathVariable("categoryId") Long categoryId) {
        Optional<CategoryEntity> opt = categoryService.findById(categoryId);
        if (opt.isPresent()) {
            model.addAttribute("category", opt.get());
            model.addAttribute("isEdit", true);
            return new ModelAndView("admin/categories/addOrEdit", model);
        }
        model.addAttribute("message", "Category is not existed!");
        return new ModelAndView("forward:/admin/categories/searchpaginated", model);
    }

    // GET /admin/categories/delete/{categoryId}
    @GetMapping("delete/{categoryId}")
    public ModelAndView delete(ModelMap model, @PathVariable("categoryId") Long categoryId) {
        categoryService.deleteById(categoryId);
        model.addAttribute("message", "Category is deleted!");
        return new ModelAndView("forward:/admin/categories/searchpaginated", model);
    }

    // GET /admin/categories/search?name=...
    @GetMapping("search")
    public String search(ModelMap model, @RequestParam(name="name", required=false) String name) {
        List<CategoryEntity> list = StringUtils.hasText(name)
                ? categoryService.findByNameContaining(name)
                : categoryService.findAll();
        model.addAttribute("categories", list);
        return "admin/categories/search";
    }
    @ModelAttribute
    public void addStudentInfo(ModelMap model) {
      model.addAttribute("studentName",  "Trương Tấn Sang");
      model.addAttribute("studentId",    "23110300");
    }


    // GET /admin/categories/searchpaginated?name=&page=&size=
    @RequestMapping("searchpaginated")
    public String searchPaginated(ModelMap model,
                                  @RequestParam(name="name", required=false) String name,
                                  @RequestParam("page") Optional<Integer> page,
                                  @RequestParam("size") Optional<Integer> size) {

        int currentPage = page.orElse(1);
        int pageSize = size.orElse(3);

        Pageable pageable = PageRequest.of(currentPage-1, pageSize, Sort.by("name"));
        Page<CategoryEntity> resultPage = StringUtils.hasText(name)
                ? categoryService.findByNameContaining(name, pageable)
                : categoryService.findAll(pageable);

        int totalPages = resultPage.getTotalPages();
        if (totalPages > 0) {
            int start = Math.max(1, currentPage - 2);
            int end = Math.min(currentPage + 2, totalPages);
            if (totalPages > 5) {
                if (end == totalPages) start = end - 4;
                else if (start == 1) end = start + 4;
            }
            List<Integer> pageNumbers = IntStream.rangeClosed(start, end).boxed().collect(Collectors.toList());
            model.addAttribute("pageNumbers", pageNumbers);
        }

        model.addAttribute("categoryPage", resultPage);
        model.addAttribute("name", name);

        return "admin/categories/searchpaging";
    }
}
