package bike.store.spring.controllers;

import bike.store.spring.services.DashboardService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ResponseBody;

@Controller
public class DashboardController {

    private final DashboardService dashboardService;

    public DashboardController(DashboardService dashboardService) {
        this.dashboardService = dashboardService;
    }

    @GetMapping("/")
    public String showDashboard(Model model) {
        model.addAttribute("listaBicicletas", dashboardService.getBikesByBrandAndYear(1, 2016));
        // Devuelve el nombre de la plantilla HTML (index.html)
        return "index";
    }
}