package com.csv.service.impl;


import com.csv.dto.CustomerDTO;
import com.csv.entity.Customer;
import com.csv.mapper.CustomerMapper;
import com.csv.repository.CustomerRepository;
import com.csv.service.CustomerService;
import com.opencsv.CSVReader;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;

@Service

public class CustomerServiceImpl implements CustomerService {
    private final CustomerRepository repository;
    private final CustomerMapper mapper;

    public CustomerServiceImpl(CustomerRepository repository, CustomerMapper mapper) {
        this.repository = repository;
        this.mapper = mapper;
    }

    @Override
    public List<CustomerDTO> uploadCsv(MultipartFile file) {
        List<CustomerDTO> customers = new ArrayList<>();

        try (CSVReader reader = new CSVReader(new InputStreamReader(file.getInputStream()))) {
            String[] line;
            reader.readNext(); // skip header
            while ((line = reader.readNext()) != null) {
                Customer customer = new Customer();
                customer.setCustomerId(line[0]);
                customer.setName(line[1]);
                customer.setEmail(line[2]);

                Customer saved = repository.save(customer);
                customers.add(mapper.toDTO(saved));
            }
        } catch (Exception e) {
            throw new RuntimeException("Error while reading CSV file", e);
        }
        return customers;
    }

}
