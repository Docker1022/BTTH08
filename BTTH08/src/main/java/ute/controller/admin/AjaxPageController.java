package ute.controller.admin;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class AjaxPageController {

    @GetMapping("/admin/categories/ajax")
    public String categoriesAjaxPage() {
        return "admin/categories/ajax"; // templates/admin/categories/ajax.html
    }

    @GetMapping("/admin/products/ajax")
    public String productsAjaxPage() {
        return "admin/products/ajax"; // templates/admin/products/ajax.html
    }
}