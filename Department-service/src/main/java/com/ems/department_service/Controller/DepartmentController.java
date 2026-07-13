package com.ems.department_service.Controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class DepartmentController
{
    @GetMapping("/greet")
    public String greet()
    {
        return "Hello World";
    }
}
