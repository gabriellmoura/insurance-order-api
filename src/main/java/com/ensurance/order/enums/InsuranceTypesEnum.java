package com.ensurance.order.enums;

public enum InsuranceTypesEnum {
    RESIDENTIAL("RESIDÊNCIAL"),
    AUTO("AUTO"),
    LIFE("VIDA"),
    BUSINESS("NEGÓCIOS"),
    OTHER("OUTROS");

    private String name;

    InsuranceTypesEnum(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public static InsuranceTypesEnum fromString(String name) {
        for (InsuranceTypesEnum insuranceTypesEnum : InsuranceTypesEnum.values()) {
            if (insuranceTypesEnum.getName().equalsIgnoreCase(name)){
                return insuranceTypesEnum;
            }
        }
        throw new IllegalArgumentException("Invalid paymentMethod: " + name);
    }

}
