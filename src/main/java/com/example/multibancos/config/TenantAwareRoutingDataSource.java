package com.example.multibancos.config;

import org.springframework.jdbc.datasource.lookup.AbstractRoutingDataSource;

import java.util.Optional;

public class TenantAwareRoutingDataSource extends AbstractRoutingDataSource {

    @Override
    protected Object determineCurrentLookupKey() {
        String tenant = Optional.ofNullable(TenantContext.getInstance().getCurrentTenant())
                .orElse(TenantContext.DEFAULT_TENANT);
        System.out.println("🎯 Tenant atual: " + tenant);
        return tenant;
    }
}
