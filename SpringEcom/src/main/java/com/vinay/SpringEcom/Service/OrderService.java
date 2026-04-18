package com.vinay.SpringEcom.Service;

import com.vinay.SpringEcom.Model.Order;
import com.vinay.SpringEcom.Model.OrderItem;
import com.vinay.SpringEcom.Model.Product;
import com.vinay.SpringEcom.Model.dto.OrderItemRequest;
import com.vinay.SpringEcom.Model.dto.OrderItemResponse;
import com.vinay.SpringEcom.Model.dto.OrderRequest;
import com.vinay.SpringEcom.Model.dto.OrderResponse;
import com.vinay.SpringEcom.Repo.OrderRepo;
import com.vinay.SpringEcom.Repo.ProductRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Service
public class OrderService {
@Autowired
private ProductRepo productRepo;
    @Autowired
    private OrderRepo orderRepo;

    public OrderResponse placeOrder(OrderRequest orderRequest) {
        Order order = new Order();
        String id = UUID.randomUUID().toString().substring(0,8).toUpperCase();
        order.setOrderId(id);
        order.setCustomerName(orderRequest.customerName());
        order.setEmail(orderRequest.email());
        order.setStatus("PLACED");
        order.setOrderDate(LocalDate.now());
        List<OrderItem> orderItems = new ArrayList<>();
        for(OrderItemRequest Oitem : orderRequest.items()){
            Product product = productRepo.findById(Oitem.productId()).orElseThrow(()-> new NullPointerException("Product not found"));
            product.setStockQuantity(product.getStockQuantity()-Oitem.quantity());
            productRepo.save(product);
            OrderItem orderItem = new OrderItem();
            orderItem.setProduct(product);
            orderItem.setQuantity(Oitem.quantity());
            orderItem.setTotalprice(product.getPrice().multiply(BigDecimal.valueOf(Oitem.quantity())));
            orderItem.setOrder(order);
            orderItem.setProductName(product.getName());
            orderItem.setProductPrice(product.getPrice());
            orderItem.setProductBrand(product.getBrand());
            orderItems.add(orderItem);
        }
        order.setItems(orderItems);
        Order savedOrder = orderRepo.save(order);
        List<OrderItemResponse> orderItemResponses = new ArrayList<>();
        for (OrderItem Ores : order.getItems()) {// order or saved order both refres same object when you used this --> orderRepo.save(order);
            OrderItemResponse orderItemResponse = new OrderItemResponse(
                    Ores.getProduct().getName(),
                    Ores.getQuantity(),
                    Ores.getTotalprice()
            );
            orderItemResponses.add(orderItemResponse);
        }
        OrderResponse orderResponse = new OrderResponse(
                savedOrder.getOrderId(),
                savedOrder.getCustomerName(),
                savedOrder.getEmail(),
                savedOrder.getStatus(),
                savedOrder.getOrderDate(),
                orderItemResponses
        );
        return orderResponse;
    }

    public List<OrderResponse> getAllOrderResponse() {
        List<Order> orders = orderRepo.findAll();
        List<OrderResponse> orderResponses = new ArrayList<>();

        for(Order order : orders){

            List<OrderItemResponse> orderItemResponses = new ArrayList<>();
            for(OrderItem item: order.getItems()){
                String ProductName = (item.getProduct() != null)? item.getProduct().getName() :"Deleted Product";
                OrderItemResponse orderItemResponse = new OrderItemResponse(
                        ProductName,
                        item.getQuantity(),
                        item.getTotalprice()

                );
                orderItemResponses.add(orderItemResponse);
            }

            OrderResponse orderResponse = new OrderResponse(
                    order.getOrderId(),
                    order.getCustomerName(),
                    order.getEmail(),
                    order.getStatus(),
                    order.getOrderDate(),
                    orderItemResponses
            );

            orderResponses.add(orderResponse);
        }


        return orderResponses;
    }
}
