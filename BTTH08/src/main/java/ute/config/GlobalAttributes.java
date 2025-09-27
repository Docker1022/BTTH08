package ute.config;

import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ModelAttribute;

@ControllerAdvice
public class GlobalAttributes {

    @ModelAttribute
    public void putStudentInfo(Model model) {
        model.addAttribute("studentName", "Trương Tấn Sang");
        model.addAttribute("studentId",   "23110300");
    }
}
