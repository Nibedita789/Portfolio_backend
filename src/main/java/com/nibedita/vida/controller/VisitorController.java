package com.nibedita.vida.controller;

import com.nibedita.vida.entity.Visitor;
import com.nibedita.vida.service.VisitorService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/visitors")
@CrossOrigin(origins = "https://nibedita789.github.io", allowCredentials = "true")
public class VisitorController {

    private final VisitorService visitorService;

    public VisitorController(VisitorService visitorService) {
        this.visitorService = visitorService;
    }

    @PostMapping
    public Visitor registerVisitor(@RequestBody Visitor visitor) {
        return visitorService.saveVisitor(visitor);
    }
}
