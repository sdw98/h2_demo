package com.sdw98.h2_demo.model;

public enum ProductStatus {
    ACTIVE("활성"),
    INACTIVE("비활성"),
    DISCONTINUED("단종");

    private final String displayName;

    ProductStatus(String displayName) {
        this.displayName = displayName;
    }

    public String getDisplayName() {
        return displayName;
    }
}