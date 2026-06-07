package com.ijse.hdse.AAD.service.impl;

import com.ijse.hdse.AAD.dto.SaveOrderDTO;
import com.ijse.hdse.AAD.entity.Customer;
import com.ijse.hdse.AAD.entity.Order;
import com.ijse.hdse.AAD.repository.CustomerRepository;
import com.ijse.hdse.AAD.repository.OrderRepository;
import com.ijse.hdse.AAD.service.OrderService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
@Slf4j
public class OrderServiceImpl implements OrderService {

    private final OrderRepository orderRepository;
    private final CustomerRepository customerRepository;

    public OrderServiceImpl(OrderRepository orderRepository, CustomerRepository customerRepository) {
        this.orderRepository = orderRepository;
        this.customerRepository = customerRepository;
    }

    @Override
    public void saveOrder(SaveOrderDTO saveOrderDTO) {

        Order order = new Order();
        order.setTotal(saveOrderDTO.getTotal());
        order.setDescription(saveOrderDTO.getDescription());

        Optional<Customer> optionalCustomer = customerRepository.findById(saveOrderDTO.getCustomerId());
        if(!optionalCustomer.isPresent())
            throw new RuntimeException("Sorry, related customer is not found.");

        Customer customer = optionalCustomer.get();

        order.setCustomer(customer);
        orderRepository.save(order);
    }
}
