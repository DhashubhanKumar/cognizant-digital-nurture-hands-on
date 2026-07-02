package com.patterns.friend.adapter;

public class AlipayAdapter implements MobilePaymentProcessor {
    private final AlipayGateway alipayGateway;

    public AlipayAdapter(AlipayGateway alipayGateway) {
        this.alipayGateway = alipayGateway;
    }

    @Override
    public void pay(double sum) {
        alipayGateway.sendAlipayPayment(sum);
    }
}
