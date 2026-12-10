package com.ndagani.rmi;

import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;
import java.rmi.server.ExportException;
import java.rmi.NotBoundException;

public class RMIServer {

    private static Registry registry;
    private static boolean started = false;

    public static synchronized void startServer() {

        if (started) {
            return;
        }

        try {

            // Create the RMI registry
            try {
                registry = LocateRegistry.createRegistry(1099);

                System.out.println("RMI Registry created.");

            } catch (ExportException e) {

                // Registry may already be running
                registry = LocateRegistry.getRegistry("localhost", 1099);

                System.out.println("Using existing RMI Registry.");
            }

            // Check whether the service is already registered
            try {

                registry.lookup("HeadOfficeService");

                System.out.println("Head Office Service is already running.");

                started = true;
                return;

            } catch (NotBoundException e) {

                // Service is not registered yet.
            }

            // Create and register the service
            HeadOfficeServiceImpl service =
                    new HeadOfficeServiceImpl();

            registry.rebind("HeadOfficeService", service);

            started = true;

            System.out.println("Head Office Server started successfully.");
            System.out.println("Waiting for POS connections...");

        } catch (Exception e) {

            System.out.println("Failed to start Head Office Server.");
            e.printStackTrace();
        }
    }

    public static void main(String[] args) {

        startServer();
    }
}