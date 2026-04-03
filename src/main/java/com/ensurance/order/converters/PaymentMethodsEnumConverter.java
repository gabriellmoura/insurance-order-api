package com.ensurance.order.converters;

import com.ensurance.order.enums.PaymentMethodsEnum;
import org.springframework.core.convert.converter.Converter;

public class PaymentMethodsEnumConverter implements Converter<String, PaymentMethodsEnum> {

    @Override
    public PaymentMethodsEnum convert(String source) {
        return PaymentMethodsEnum.fromString(source.toUpperCase());
    }
}
