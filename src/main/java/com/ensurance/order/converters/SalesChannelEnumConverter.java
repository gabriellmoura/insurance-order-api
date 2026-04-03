package com.ensurance.order.converters;

import com.ensurance.order.enums.SalesChannelEnum;
import org.springframework.core.convert.converter.Converter;

public class SalesChannelEnumConverter implements Converter<String, SalesChannelEnum> {

    @Override
    public SalesChannelEnum convert(String source) {
        return SalesChannelEnum.fromString(source.toUpperCase());
    }
}
