package com.gkedu.loans.service;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.gkedu.loans.entity.Enquiry;
import com.gkedu.loans.repository.EnquiryRepository;

@Service
public class EnquiryService {

    @Autowired
    private EnquiryRepository enquiryRepository;

    // Save enquiry
    public Enquiry saveEnquiry(Enquiry enquiry) {
        enquiry.setCreatedAt(LocalDateTime.now());
        return enquiryRepository.save(enquiry);
    }

    // Get all enquiries
    public List<Enquiry> getAllEnquiries() {
        return enquiryRepository.findAll();
    }

    // Get enquiry by ID
    public Enquiry getEnquiryById(Long id) {
        return enquiryRepository.findById(id).orElse(null);
    }

    // Delete enquiry
    public void deleteEnquiry(Long id) {
        enquiryRepository.deleteById(id);
    }
}