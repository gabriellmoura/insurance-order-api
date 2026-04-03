package com.ensurance.order.converters;

import com.ensurance.order.enums.InsuranceTypesEnum;
import org.springframework.core.convert.converter.Converter;

public class InsuranceTypesEnumConverter implements Converter<String, InsuranceTypesEnum> {

    @Override
    public InsuranceTypesEnum convert(String source) {
        return InsuranceTypesEnum.fromString(source.toUpperCase());
    }
}
