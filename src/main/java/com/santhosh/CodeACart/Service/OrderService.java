package com.santhosh.CodeACart.Service;

import com.santhosh.CodeACart.Dto.CreateOrderRequest;
import com.santhosh.CodeACart.Dto.OrderCreated;
import com.santhosh.CodeACart.Dto.OrderItemDto;
import com.santhosh.CodeACart.Entity.Order;
import com.santhosh.CodeACart.Entity.OrderItem;
import com.santhosh.CodeACart.Entity.Product;
import com.santhosh.CodeACart.Repository.OrderRepository;
import com.santhosh.CodeACart.Repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.UUID;
import org.springframework.transaction.annotation.Transactional;

@Service
public class OrderService {
    @Autowired
    private ProductRepository prodRepo;

    @Autowired
    private OrderRepository orderRepo;

    @Transactional
    public OrderCreated createOrder(CreateOrderRequest orderRequest) {
        Order order = new Order();
        order.setStatus("PENDING");

        if(order.getOrderItems() == null) {
            order.setOrderItems(new ArrayList<>());
        }

        double totalItemsAmount = 0;

        for(OrderItemDto item: orderRequest.getOrderItems()) {
            OrderItem orderItem = new OrderItem();
            orderItem.setName(item.getName());
            orderItem.setPrice(item.getPrice());
            orderItem.setImage(item.getImage());
            orderItem.setQuantity(item.getQuantity());

            Product product = prodRepo.findById(item.getProductId())
                    .orElseThrow(() -> new RuntimeException("Product not found"));

            orderItem.setProduct(product);

            orderItem.setOrder(order);

            totalItemsAmount += item.getPrice() * item.getQuantity();

            order.getOrderItems().add(orderItem);
        }

        double taxRate = 0.1;
        double taxAmount = totalItemsAmount * taxRate;
        double totalAmount = totalItemsAmount + taxAmount;

        order.setTotalItemsAmount(totalItemsAmount);
        order.setTaxAmount(taxAmount);
        order.setTotalAmount(totalAmount);

        String refId = UUID.randomUUID().toString();
        order.setReferenceId(refId);

        orderRepo.save(order);

        return new OrderCreated(refId);
    }

    public Order getOrder(String referenceId) {
        return orderRepo.findByReferenceId(referenceId)
                .orElseThrow(() -> new RuntimeException("No order found with Ref Id"));
    }
}