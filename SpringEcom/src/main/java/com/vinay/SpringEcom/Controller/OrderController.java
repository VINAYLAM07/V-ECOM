package com.vinay.SpringEcom.Controller;

import com.vinay.SpringEcom.Model.dto.OrderItemResponse;
import com.vinay.SpringEcom.Model.dto.OrderRequest;
import com.vinay.SpringEcom.Model.dto.OrderResponse;
import com.vinay.SpringEcom.Service.OrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
@CrossOrigin("*")
public class OrderController {
    @Autowired
    private OrderService orderService;

    @PostMapping("/orders/place")
    public ResponseEntity<OrderResponse> placeorder(@RequestBody OrderRequest orderRequest){

        OrderResponse orderResponse = orderService.placeOrder(orderRequest);
        return new ResponseEntity<>(orderResponse, HttpStatus.CREATED);

    }

    @GetMapping("/orders")
    public ResponseEntity<List<OrderResponse>> getAllorders(){
        List<OrderResponse> orderResponse = orderService.getAllOrderResponse();
        return  new ResponseEntity<>(orderResponse, HttpStatus.OK);
    }

}
