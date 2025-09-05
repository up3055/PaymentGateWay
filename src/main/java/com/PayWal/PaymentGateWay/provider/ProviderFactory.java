package com.PayWal.PaymentGateWay.provider;

import com.PayWal.PaymentGateWay.Enums.PaymentProviderType;
import com.PayWal.PaymentGateWay.provider.Mock.MockCardProvider;
import com.PayWal.PaymentGateWay.provider.Mock.MockUpiProvider;
import org.springframework.stereotype.Component;

@Component
public class ProviderFactory {

  private final MockUpiProvider upi;
  private final MockCardProvider card;

  public ProviderFactory(MockCardProvider card , MockUpiProvider upi){
      this.upi = upi;
      this.card = card;
  }

  public PaymentProvider get(PaymentProviderType type){
      return switch (type){
          case UPI -> upi;
          case CARD -> card;
      };
  }
}
