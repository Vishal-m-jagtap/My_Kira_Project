package com.tp.controller;

import com.tp.constants.Constant;
import com.tp.model.dto.OrderDto;
import com.tp.model.dto.OrderResponseDto;
import com.tp.model.dto.ResponseDto;
import com.tp.service.OrderService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.io.Console;
import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/order")
public class OrderController {
    private final OrderService orderService;
    @PostMapping("/createOder")
    public ResponseEntity<ResponseDto>createOrder(@Valid @RequestBody OrderDto orderDto){
        OrderResponseDto orderDto1=orderService.createOrder(orderDto);
        return ResponseEntity.status(HttpStatus.OK).body(new ResponseDto(HttpStatus.OK.value(), Constant.YOUR_ORDER_CREATED_SUCCESS,orderDto1));
    }
    @PostMapping("/updateOrderStatus")
    public ResponseEntity<ResponseDto>updateOrderStatus(@RequestParam int orderId,@RequestParam String status){
        OrderResponseDto orderResponseDto= orderService.updateOrderStatus(orderId,status);
        return ResponseEntity.status(HttpStatus.OK).body(new ResponseDto(HttpStatus.OK.value(),Constant.ORDER_STATUS_UPDATED_SUCCESS,orderResponseDto));
    }
    @PostMapping("/cancelOrder")
    public ResponseEntity<ResponseDto> cancelOrder(@RequestParam int orderId) {
        OrderResponseDto orderResponseDto = orderService.cancelOrder(orderId);
        return ResponseEntity.status(HttpStatus.OK)
                .body(new ResponseDto(HttpStatus.OK.value(), Constant.ORDER_CANCELLED_SUCCESS, orderResponseDto));
    }
    @PostMapping("/updateOrderAddress")
    public ResponseEntity<ResponseDto> updateOrderAddress(@RequestParam int orderId, @RequestParam int newAddressId) {
        OrderResponseDto orderResponseDto = orderService.updateOrderAddress(orderId, newAddressId);
        return ResponseEntity.status(HttpStatus.OK)
                .body(new ResponseDto(HttpStatus.OK.value(), Constant.UPDATE_ORDER_ADDRESS_SUCCESS, orderResponseDto));
    }
    @GetMapping("/getOrdersByUserId")
    public ResponseEntity<ResponseDto> getOrdersByUserId(@RequestParam int userId) {
        List<OrderResponseDto> orders = orderService.getOrdersByUserId(userId);
        return ResponseEntity.status(HttpStatus.OK)
                .body(new ResponseDto(HttpStatus.OK.value(), Constant.ORDERS_FETCH_SUCCESS, orders));
    }
}

