package com.patterns.friend.adapter;

public class WeChatPayAdapter implements MobilePaymentProcessor {
    private final WeChatPayGateway weChatPayGateway;

    public WeChatPayAdapter(WeChatPayGateway weChatPayGateway) {
        this.weChatPayGateway = weChatPayGateway;
    }

    @Override
    public void pay(double sum) {
        weChatPayGateway.sendWeChatPayment(sum);
    }
}
