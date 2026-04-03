package com.ensurance.order.configurations;

import com.ensurance.order.converters.InsuranceTypesEnumConverter;
import com.ensurance.order.converters.PaymentMethodsEnumConverter;
import org.springframework.context.annotation.Configuration;
import org.springframework.format.FormatterRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration
public class WebConfig implements WebMvcConfigurer {


    @Override
    public void addFormatters(FormatterRegistry registry) {
        registry.addConverter(new PaymentMethodsEnumConverter());
        registry.addConverter(new InsuranceTypesEnumConverter());
    }
}