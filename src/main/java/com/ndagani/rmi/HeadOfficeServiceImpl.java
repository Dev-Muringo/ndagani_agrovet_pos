package com.ndagani.rmi;

import java.math.BigDecimal;
import java.rmi.RemoteException;
import java.rmi.server.UnicastRemoteObject;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class HeadOfficeServiceImpl extends UnicastRemoteObject
        implements HeadOfficeService {

    private final List<PriceUpdate> priceUpdates = new ArrayList<>();

    public HeadOfficeServiceImpl() throws RemoteException {
        super();
    }

    @Override
    public List<PriceUpdate> getPriceUpdates() throws RemoteException {
        return new ArrayList<>(priceUpdates);
    }

    @Override
    public void submitDailyTotal(
            String branchCode,
            LocalDate date,
            double total) throws RemoteException {

        System.out.println("Daily Sales Received");
        System.out.println("Branch: " + branchCode);
        System.out.println("Date: " + date);
        System.out.println("Total Sales: KES " + total);
    }

    // Add a price update at Head Office
    public void addPriceUpdate(int productId, BigDecimal newPrice) {

        priceUpdates.add(new PriceUpdate(productId, newPrice));
    }
}