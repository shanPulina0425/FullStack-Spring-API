package edu.icet.service;

import edu.icet.model.dto.CustomerDTO;
import edu.icet.model.entity.Customer;
import edu.icet.repository.CustomerRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class CustomerService {

    final CustomerRepository customerRepository;

    public void addCustomer(CustomerDTO customerDTO) {
        Customer customer=new Customer(
                "C0001",
                customerDTO.getName(),
                customerDTO.getAddress(),
                customerDTO.getPhoneNumber());

        customerRepository.save(customer);
    }
}
