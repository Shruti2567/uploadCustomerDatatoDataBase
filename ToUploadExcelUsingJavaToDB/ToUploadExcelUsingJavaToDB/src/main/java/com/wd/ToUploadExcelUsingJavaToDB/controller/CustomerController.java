package com.wd.ToUploadExcelUsingJavaToDB.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.multipart.MultipartFile;

import com.wd.ToUploadExcelUsingJavaToDB.service.CustomerService;

@Controller
public class CustomerController {

    @Autowired
    private CustomerService customerService;

    // Load Upload Page
    @GetMapping("/")
    public String loadUploadPage() {
        return "upload";   // upload.html
    }

    // Handle File Upload
    @PostMapping("/upload-customer-data")
    public String uploadCustomersData(@RequestParam("file") MultipartFile file, Model model) {

        try {
            if (file.isEmpty()) {
                model.addAttribute("message", "Please select a file!");
                model.addAttribute("messageType", "error");
                return "upload";
            }

            customerService.saveCustomersToDB(file);

            model.addAttribute("message", "Uploaded Successfully ✅");
            model.addAttribute("messageType", "success");

        } catch (Exception e) {

            model.addAttribute("message", "Unable to upload ❌");
            model.addAttribute("messageType", "error");
        }

        return "upload";
    }
}