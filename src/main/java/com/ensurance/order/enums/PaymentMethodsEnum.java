package com.ensurance.order.enums;

public enum PaymentMethodsEnum {
    CREDIT_CARD("CREDITO"), DEBIT_CARD("DEBITO"), DIRECT_DEBIT("CONTA"), BANK_TICKET("BOLETO");

    private String name;

    PaymentMethodsEnum(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public static PaymentMethodsEnum fromString(String name) {
        for(PaymentMethodsEnum paymentMethodsEnum: PaymentMethodsEnum.values()) {
            if(paymentMethodsEnum.getName().equalsIgnoreCase(name)) {
                return paymentMethodsEnum;
            }
        }
        throw new IllegalArgumentException("Invalid paymentMethod: " + name);
    }
}
