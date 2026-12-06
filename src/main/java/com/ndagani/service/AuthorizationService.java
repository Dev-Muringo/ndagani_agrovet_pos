package com.ndagani.service;
import com.ndagani.model.User;

public class AuthorizationService {
    public boolean hasRole(User user, String requiredRole) {

    if (user == null || requiredRole == null) {
        return false;
    }

    return user.getRole().equals(requiredRole);
}


public boolean canManageProducts(User user) {

    return hasRole(user, "ADMIN");
}


public boolean canManageUsers(User user) {

    return hasRole(user, "ADMIN");
}


public boolean canViewSales(User user) {

    return hasRole(user, "ADMIN");
}

public boolean canViewStockLevels(User user) {

    return hasRole(user, "SUPERVISOR") ||
           hasRole(user, "ADMIN");
}

public boolean canSynchronizeWithHeadOffice(User user) {

    return hasRole(user, "SUPERVISOR") ||
           hasRole(user, "ADMIN");
}

public boolean canOpenBackOffice(User user) {

    return hasRole(user, "ADMIN");
}

public boolean canProcessSales(User user) {

    return hasRole(user, "ADMIN") ||
           hasRole(user, "SUPERVISOR") ||
           hasRole(user, "CASHIER");
}
}

