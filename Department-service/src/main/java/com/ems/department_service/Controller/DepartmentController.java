package com.ems.department_service.Controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/department")
public class DepartmentController
{
    @GetMapping("/v1/greet")
    public String greet()
    {
        return "Hello World";
    }
}
