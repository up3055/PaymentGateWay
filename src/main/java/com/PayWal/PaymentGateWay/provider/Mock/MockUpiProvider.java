package com.PayWal.PaymentGateWay.provider.Mock;

import com.PayWal.PaymentGateWay.entity.PaymentTransaction;
import com.PayWal.PaymentGateWay.provider.PaymentProvider;
import org.springframework.stereotype.Component;

import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;

@Component
public class MockUpiProvider  implements PaymentProvider {

    @Override
    public String initiate(PaymentTransaction tx){
        String params = "txId =" + tx.getId() + "&amount=" + tx.getAmount();

        return "/mock/upi/pay?" + URLEncoder.encode(params , StandardCharsets.UTF_8);
    }
}
