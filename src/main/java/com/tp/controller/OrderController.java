//package com.tp.controller;
//
//import com.tp.constants.Constant;
//import com.tp.model.dto.OrderDto;
//import com.tp.model.dto.ProductDto;
//import com.tp.model.dto.OrderResponseDto;
//import com.tp.model.dto.ResponseDto;
//import com.tp.service.OrderService;
//import lombok.RequiredArgsConstructor;
//import org.springframework.data.domain.Page;
//import org.springframework.http.HttpStatus;
//import org.springframework.http.HttpStatusCode;
//import org.springframework.http.ResponseEntity;
//import org.springframework.web.bind.annotation.*;
//
//import java.util.List;
//
//import java.io.Console;
//import java.util.List;
//
//@RestController
//@RequestMapping("/order")
//@RequiredArgsConstructor
//public class OrderController {
//    private final OrderService orderService;
//    @GetMapping("/user/{userId}")
//    public ResponseEntity<?> getOrdersByUserId(@PathVariable Integer userId) {
//        List<OrderDto> orders = orderService.getOrdersByUserId(userId);
//        return ResponseEntity.ok(
//                new ResponseDto<>(HttpStatus.OK.value(), Constant.ORDER_FETCHED_SUCCESSFULLY, orders)
//        );
//    }
//    @PostMapping("/createOder")
//    public ResponseEntity<ResponseDto>createOrder(@RequestBody OrderDto orderDto){
//        OrderResponseDto orderDto1=orderService.createOrder(orderDto);
//        return ResponseEntity.status(HttpStatus.OK).body(new ResponseDto(HttpStatus.OK.value(), Constant.YOUR_ORDER_CREATED_SUCCESS,orderDto1));
//    }
//    @PostMapping("/updateOrderStatus")
//    public ResponseEntity<ResponseDto>updateOrderStatus(@RequestParam int orderId,@RequestParam String status){
//        OrderResponseDto orderResponseDto= orderService.updateOrderStatus(orderId,status);
//        return ResponseEntity.status(HttpStatus.OK).body(new ResponseDto(HttpStatus.OK.value(),Constant.ORDER_STATUS_UPDATED_SUCCESS,orderResponseDto));
//    }
//    }
//
