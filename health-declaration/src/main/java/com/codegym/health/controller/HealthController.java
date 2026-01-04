package com.codegym.health.controller;

import com.codegym.health.model.HealthForm;
import com.codegym.health.service.IHealthService;
import com.codegym.health.service.HealthService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@Controller
public class HealthController {

    private final IHealthService healthService = new HealthService();

    @GetMapping("/form")
    public String showForm(Model model) {
        model.addAttribute("healthForm", new HealthForm());

        model.addAttribute("years", generateYears());
        model.addAttribute("genders", List.of("Nam", "Nữ", "Khác"));
        model.addAttribute("nationalities", List.of("Việt Nam", "Japan", "China", "USA"));

        model.addAttribute("symptomsList", List.of(
                "Sốt", "Ho", "Khó thở", "Đau họng",
                "Buồn nôn", "Tiêu chảy", "Xuất huyết", "Nổi ban ngoài da"
        ));

        model.addAttribute("exposureList", List.of(
                "Trang trại chăn nuôi / chợ động vật",
                "Tiếp xúc F0 (gần < 2m)"
        ));

        return "form";
    }

    @PostMapping("/submit")
    public String submit(
            @ModelAttribute HealthForm healthForm,
            BindingResult result,
            Model model
    ) {
        List<String> errors = validateForm(healthForm);

        if (!errors.isEmpty()) {
            model.addAttribute("errors", errors);
            return "form";
        }

        healthService.save(healthForm);
        return "redirect:/result";
    }

    @GetMapping("/result")
    public String result(Model model) {
        model.addAttribute("data", healthService.get());
        return "result";
    }

    private List<Integer> generateYears() {
        List<Integer> years = new ArrayList<>();
        for (int i = 1940; i <= 2021; i++) years.add(i);
        return years;
    }

    private List<String> validateForm(HealthForm f) {
        List<String> errors = new ArrayList<>();
        if (f.getFullName() == null || f.getFullName().isEmpty())
            errors.add("Họ tên là bắt buộc");
        if (f.getBirthYear() == null)
            errors.add("Năm sinh là bắt buộc");
        if (f.getGender() == null)
            errors.add("Giới tính là bắt buộc");
        if (f.getNationality() == null)
            errors.add("Quốc tịch là bắt buộc");
        if (f.getIdNumber() == null || f.getIdNumber().isEmpty())
            errors.add("Số CMND/Hộ chiếu bắt buộc");

        return errors;
    }
}
