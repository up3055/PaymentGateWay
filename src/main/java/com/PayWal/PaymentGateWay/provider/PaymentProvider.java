package com.PayWal.PaymentGateWay.provider;

import com.PayWal.PaymentGateWay.entity.PaymentTransaction;

public interface PaymentProvider {

    String initiate(PaymentTransaction tx);
}
