package com.csv.service;

import com.csv.dto.CustomerDTO;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

public interface CustomerService {
    List<CustomerDTO> uploadCsv(MultipartFile file);
}
