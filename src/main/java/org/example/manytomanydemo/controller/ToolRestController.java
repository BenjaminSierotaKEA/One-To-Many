package org.example.manytomanydemo.controller;

import org.example.manytomanydemo.model.Kommune;
import org.example.manytomanydemo.model.Region;
import org.example.manytomanydemo.service.ApiServiceGetKommuner;
import org.example.manytomanydemo.service.ApiServiceGetRegioner;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/tool")
public class ToolRestController {

    @Autowired
    ApiServiceGetRegioner apiServiceRegioner;

    @Autowired
    ApiServiceGetKommuner apiServiceKommuner;

    @GetMapping("getRegioner")
    public List<Region> getRegioner(){
        List<Region> lstRegioner = apiServiceRegioner.getRegioner();
        return lstRegioner;
    }

    @GetMapping("getKommuner")
    public List<Kommune> getKommuner(){
        List<Kommune> lstKommuner = apiServiceKommuner.getKommuner();
        return lstKommuner;
    }

}
