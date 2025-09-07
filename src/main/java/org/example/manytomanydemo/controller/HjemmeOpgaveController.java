package org.example.manytomanydemo.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HjemmeOpgaveController {

    @GetMapping("/unicode/{i}")
    public String unicodeToChar(@PathVariable int i){
        char c = (char)i;

        return "unicode = " + i + " char = " + c;

    }

    @GetMapping("/reverse-unicode/{i}")
    public String charToUnicode(@PathVariable String i){

        char iFirst = i.charAt(0);
        int result = (int) iFirst;
        return "char:  " + iFirst + " unicode number: " + result + "";
    }


}
