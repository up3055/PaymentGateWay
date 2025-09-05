package com.PayWal.PaymentGateWay.Controllers;

import com.PayWal.PaymentGateWay.DTOs.ProviderCallbackRequest;
import com.PayWal.PaymentGateWay.Service.PaymentService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/callbacks")
public class CallbackController {

    private  final PaymentService service;

    @Autowired
    public CallbackController(PaymentService service){
        this.service = service;
    }

    @PostMapping("/provider")

    public ResponseEntity<Void> providerCallback(@Valid @RequestBody ProviderCallbackRequest callbackRequest){
        service.applyCallback(callbackRequest);
        return  ResponseEntity.ok().build();
    }
}
