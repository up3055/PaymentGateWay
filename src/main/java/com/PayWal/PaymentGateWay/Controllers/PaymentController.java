package com.PayWal.PaymentGateWay.Controllers;

import com.PayWal.PaymentGateWay.DTOs.InitiatePaymentRequest;
import com.PayWal.PaymentGateWay.DTOs.InitiatePaymentResponse;
import com.PayWal.PaymentGateWay.DTOs.PaymentStatusResponse;
import com.PayWal.PaymentGateWay.Service.PaymentService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/payments")
public class PaymentController {

    private final PaymentService service;

    @Autowired
    public PaymentController(PaymentService service){
        this.service = service;
    }
    @PostMapping("initiate")
    public ResponseEntity<InitiatePaymentResponse> initiate(@Valid @RequestBody InitiatePaymentRequest req){
        return ResponseEntity.ok(service.initiate(req));
    }

    @GetMapping("{id}")
    public ResponseEntity<PaymentStatusResponse> status(@PathVariable("id")UUID id){
        return ResponseEntity.ok(service.status(id));
    }


}
