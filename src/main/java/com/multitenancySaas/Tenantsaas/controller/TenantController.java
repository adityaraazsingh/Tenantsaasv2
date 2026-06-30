package com.multitenancySaas.Tenantsaas.controller;

import com.multitenancySaas.Tenantsaas.service.TenantService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/tenants")
public class TenantController {

    @Autowired
    private TenantService tenantService;

    @PostMapping("/{name}")
    public String createTenant(@PathVariable String name) {
        tenantService.createTenant(name);
        return "Tenant created: " + name;
    }
}