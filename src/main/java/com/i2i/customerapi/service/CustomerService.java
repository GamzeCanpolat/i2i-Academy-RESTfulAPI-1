package com.i2i.customerapi.service;

import com.i2i.customerapi.dto.CustomerDto;
import com.i2i.customerapi.entity.Customer;
import com.i2i.customerapi.repository.CustomerRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class CustomerService {

    private final CustomerRepository customerRepository;

    public CustomerService(CustomerRepository customerRepository) {
        this.customerRepository = customerRepository;
    }

    // Create
    public CustomerDto createCustomer(CustomerDto customerDto) {

        Customer customer = new Customer();

        customer.setName(customerDto.getName());
        customer.setEmail(customerDto.getEmail());
        customer.setPhone(customerDto.getPhone());

        Customer savedCustomer = customerRepository.save(customer);

        return convertToDto(savedCustomer);
    }

    // Get All
    public List<CustomerDto> getAllCustomers() {

        return customerRepository.findAll()
                .stream()
                .map(this::convertToDto)
                .collect(Collectors.toList());
    }

    // Get By Id
    public CustomerDto getCustomerById(Long id) {

        Optional<Customer> customer = customerRepository.findById(id);

        if (customer.isPresent()) {
            return convertToDto(customer.get());
        }

        return null;
    }

    // Update
    public CustomerDto updateCustomer(Long id, CustomerDto customerDto) {

        Optional<Customer> optionalCustomer = customerRepository.findById(id);

        if (optionalCustomer.isPresent()) {

            Customer customer = optionalCustomer.get();

            customer.setName(customerDto.getName());
            customer.setEmail(customerDto.getEmail());
            customer.setPhone(customerDto.getPhone());

            Customer updatedCustomer = customerRepository.save(customer);

            return convertToDto(updatedCustomer);
        }

        return null;
    }

    // Delete
    public void deleteCustomer(Long id) {
        customerRepository.deleteById(id);
    }

    // Entity -> DTO
    private CustomerDto convertToDto(Customer customer) {

        return new CustomerDto(
                customer.getId(),
                customer.getName(),
                customer.getEmail(),
                customer.getPhone()
        );
    }
}