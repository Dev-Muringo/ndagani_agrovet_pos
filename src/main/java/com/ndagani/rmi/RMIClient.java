package com.ndagani.rmi;

import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;

public class RMIClient {

    public static HeadOfficeService connect() throws Exception {

        // Connect to the RMI Registry on port 1099
        Registry registry = LocateRegistry.getRegistry("localhost", 1099);

        // Find the registered Head Office service
        return (HeadOfficeService) registry.lookup("HeadOfficeService");
    }
}