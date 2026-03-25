package com.application.demo.controller;

import com.application.demo.model.ComplaintRequest;
import com.application.demo.services.DemoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class DemoController {

    @Autowired
    private DemoService service;

    @PostMapping("/create")
    public String createMessage(@RequestBody ComplaintRequest request) {
        return service.draftComplaint(request);

    }

}
