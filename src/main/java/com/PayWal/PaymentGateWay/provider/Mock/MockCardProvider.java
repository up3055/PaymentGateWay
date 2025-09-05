package com.PayWal.PaymentGateWay.provider.Mock;

import com.PayWal.PaymentGateWay.entity.PaymentTransaction;
import com.PayWal.PaymentGateWay.provider.PaymentProvider;
import org.springframework.stereotype.Component;

@Component
public class MockCardProvider implements PaymentProvider {

    @Override
    public String initiate(PaymentTransaction tx) {
        return "/mock/card/checkout?txId=" + tx.getId();
    }
}
