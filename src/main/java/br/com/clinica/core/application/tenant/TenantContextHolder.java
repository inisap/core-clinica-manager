package br.com.clinica.core.application.tenant;

import java.util.UUID;

public final class TenantContextHolder {

    private static final ThreadLocal<UUID> TENANT = new ThreadLocal<>();

    private TenantContextHolder() {
    }

    public static void setTenantId(UUID tenantId) {
        TENANT.set(tenantId);
    }

    public static UUID getTenantId() {
        UUID tenantId = TENANT.get();
        if (tenantId == null) {
            throw new IllegalStateException("Tenant não encontrado no contexto da requisição");
        }
        return tenantId;
    }

    public static void clear() {
        TENANT.remove();
    }
}
