package com.application.demo.model;

import lombok.Data;

@Data
public class ComplaintRequest {

    private String issue;
    private String tone;
    private String format;
}
