package device_registry_api.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.ui.Model;
import jakarta.servlet.http.HttpServletRequest;

@Controller
public class DevicePageController {

    @GetMapping("/devices")
    public String devicesPage(HttpServletRequest request, Model model) {
        model.addAttribute("isAdmin", request.isUserInRole("ADMIN"));
        return "devices";
    }
}