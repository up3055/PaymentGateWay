package com.PayWal.PaymentGateWay.Service;

import com.PayWal.PaymentGateWay.DTOs.InitiatePaymentRequest;
import com.PayWal.PaymentGateWay.DTOs.InitiatePaymentResponse;
import com.PayWal.PaymentGateWay.DTOs.PaymentStatusResponse;
import com.PayWal.PaymentGateWay.DTOs.ProviderCallbackRequest;
import com.PayWal.PaymentGateWay.Enums.PaymentStatus;
import com.PayWal.PaymentGateWay.Repo.PaymentTransactionRepository;
import com.PayWal.PaymentGateWay.Utility.Ids;
import com.PayWal.PaymentGateWay.entity.PaymentTransaction;
import com.PayWal.PaymentGateWay.provider.PaymentProvider;
import com.PayWal.PaymentGateWay.provider.ProviderFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.UUID;
@Service
public class PaymentService {

private final PaymentTransactionRepository repo;
private  final ProviderFactory providers;

@Autowired
public PaymentService(PaymentTransactionRepository repo , ProviderFactory providers){
    this.repo = repo;
    this.providers = providers;
}

@Transactional
   public InitiatePaymentResponse initiate(InitiatePaymentRequest req){
    PaymentTransaction tx = PaymentTransaction.builder()
            .id(Ids.uuid())
            .walletUserID(req.walletUserId())
            .amount(req.amount())
            .currency(req.currency())
            .provider(req.provider())
            .status(PaymentStatus.INITIATED)
            .description(req.description())
            .build();

    repo.save(tx);

    PaymentProvider  provider = providers.get(req.provider());
    String redirectUrl = provider.initiate(tx);
    tx.setStatus(PaymentStatus.PROCESSING);

    repo.save(tx);

    return new InitiatePaymentResponse(tx.getId() , tx.getStatus() ,tx.getProvider() , tx.getAmount(),tx.getCurrency() , redirectUrl);
}

@Transactional(readOnly = true)
public PaymentStatusResponse status(UUID txId){
    PaymentTransaction tx = repo.findById(txId).orElseThrow(() -> new IllegalArgumentException("Transaction not found:" + txId));
    return new PaymentStatusResponse(tx.getId() ,tx.getStatus(),tx.getProviderReference(),tx.getAmount(),tx.getCurrency());
}

@Transactional
    public void applyCallback(ProviderCallbackRequest callbackRequest){
    UUID txId = UUID.fromString(callbackRequest.transactionId());
    PaymentTransaction tx = repo.findById(txId).orElseThrow(() -> new IllegalArgumentException("Transaction not found:" + txId));
    tx.setProviderReference(callbackRequest.providerReference());
    tx.setStatus(callbackRequest.status());
    repo.save(tx);
    // TODO: Optionally publish event to eWallet via REST/Kafka
}

}
