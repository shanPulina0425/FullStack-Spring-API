package edu.icet.controller;

import edu.icet.model.dto.CustomerDTO;
import edu.icet.service.CustomerService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/customer")
@RequiredArgsConstructor

public class CustomerController {

    final CustomerService customerService;

    @PostMapping("/add")
    public void addCustomer(@RequestBody  CustomerDTO customerDTO){

        customerService.addCustomer(customerDTO);

    }



}
