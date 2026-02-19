package com.example.demo;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class GradeController {

    @GetMapping("/study")
    public String showStudyPage() {
        return "study";
    }

    @GetMapping("/form")
    public String showForm(@RequestParam String course, Model model) {
        model.addAttribute("course", course);
        return "gradeform";
    }

@PostMapping("/submit")
public String calculate(
        @RequestParam String name,
        @RequestParam int std,
        @RequestParam String course,
        @RequestParam(required=false) Integer maths,
        @RequestParam Integer phy,
        @RequestParam Integer che,
        @RequestParam(required=false) Integer bio,
        @RequestParam(required=false) Integer vo1,
        @RequestParam(required=false) Integer vo2,
        Model model) {

    // Step 1: Check standard
    if(std != 12){
        model.addAttribute("message", "Cutoff calculated only for 12th students!");
        return "error";
    }

    if(course.equals("engineering") && maths == null){
        model.addAttribute("message", "Maths marks required for Engineering!");
        return "error";
    }
    if(course.equals("veterinary") && bio == null){
        model.addAttribute("message", "Biology marks required for Veterinary!");
        return "error";
    }
    if(course.equals("agriculture") && (bio == null||maths==null)){
        model.addAttribute("message", "Biology and Maths marks required for Agriculture!");
        return "error";
    }
    if(course.equals("vocationalengineer") && (maths==null||vo1==null||vo2==null)){
        model.addAttribute("message", "Maths , VocationalTheory and VocationalPractical marks required for Vocational group Engineering!");
        return "error";
    }

    double cutoff = 0;
    if(course.equals("engineering")) {
        cutoff = maths + (phy / 2.0) + (che / 2.0);
    }
    else if(course.equals("veterinary")) {
        cutoff = bio + (phy / 2.0) + (che / 2.0);
    }
    else if(course.equals("agriculture")){
        cutoff=(bio+maths+phy+che)/2;
    }
    else if(course.equals("vocationalengineer")){
        cutoff=(maths/2)+((vo1+vo2)/2);
    }
    model.addAttribute("name", name);
    model.addAttribute("course", course);
    model.addAttribute("cutoff", cutoff);
    model.addAttribute("std", std);

    return "marksheet";
}

}
