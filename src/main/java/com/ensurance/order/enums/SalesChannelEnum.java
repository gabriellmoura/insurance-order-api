package com.ensurance.order.enums;

public enum SalesChannelEnum {
    MOBILE("MOBILE"),
    WHATSAPP("WHATSAPP"),
    INTERNET_BANKING("INTERNET_BANKING"),
    APP("APP");

    private String name;

    SalesChannelEnum(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public static SalesChannelEnum fromString(String name) {
        for(SalesChannelEnum salesChannelEnum : SalesChannelEnum.values()) {
            if (salesChannelEnum.getName().equalsIgnoreCase(name)) {
                return salesChannelEnum;
            }
        }
        throw new IllegalArgumentException("Invalid salesChannel: " + name);
    }
}
