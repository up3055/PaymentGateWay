package com.PayWal.PaymentGateWay.Utility;

import java.util.UUID;

public class Ids {
    private Ids() {}

    public static UUID uuid() { return UUID.randomUUID(); }
}
