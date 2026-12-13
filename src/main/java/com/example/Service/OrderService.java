package com.example.Service;

import com.example.Model.Order;
import com.example.Repository.OrderRepository;

import java.util.List;
import java.util.Optional;

public class OrderService {

    private final  OrderRepository orderRepository;

    public OrderService(OrderRepository orderRepository) {
        this.orderRepository = orderRepository;
    }

    public Order createOrder(Order order){
        if(order.getStatus()==null || order.getStatus().isBlank()){
            order.setStatus("PENDING");
        }
        return orderRepository.save(order);
    }

    public List<Order> getAllOrders(){
        List<Order> all = orderRepository.findAll();
        return all;
    }

    public Optional<Order> getOrderById(Long id){
        return orderRepository.findById(id);
    }

    public Optional<Order> updateOrder(Long id, Order updatedOrder) {
        return orderRepository.findById(id).map(existingOrder -> {
            existingOrder.setCustomerName(updatedOrder.getCustomerName());
            existingOrder.setProduct(updatedOrder.getProduct());
            existingOrder.setQuantity(updatedOrder.getQuantity());
            existingOrder.setTotalPrice(updatedOrder.getTotalPrice());
            existingOrder.setStatus(updatedOrder.getStatus());
            return orderRepository.save(existingOrder);
        });
    }

    public boolean deleteOrder(Long id) {
        if (!orderRepository.existsById(id)) {
            return false;
        }
        orderRepository.deleteById(id);
        return true;
    }

}
