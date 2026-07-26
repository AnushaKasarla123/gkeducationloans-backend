package com.gkedu.loans.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;   // <-- Add this import
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.gkedu.loans.entity.Enquiry;
import com.gkedu.loans.service.EnquiryService;

@CrossOrigin(origins = {
    "http://localhost:5173",
    "https://gkeducationloans-frontend.vercel.app"
})
@RestController
@RequestMapping("/api/enquiries")
public class EnquiryController {

    @Autowired
    private EnquiryService enquiryService;

    @PostMapping
    public Enquiry saveEnquiry(@RequestBody Enquiry enquiry) {
        return enquiryService.saveEnquiry(enquiry);
    }

    @GetMapping
    public List<Enquiry> getAllEnquiries() {
        return enquiryService.getAllEnquiries();
    }

    @GetMapping("/test")
    public String test() {
        return "Backend Working";
    }

    @GetMapping("/{id}")
    public Enquiry getEnquiryById(@PathVariable Long id) {
        return enquiryService.getEnquiryById(id);
    }

    @DeleteMapping("/{id}")
    public String deleteEnquiry(@PathVariable Long id) {
        enquiryService.deleteEnquiry(id);
        return "Enquiry deleted successfully!";
    }
}git add .