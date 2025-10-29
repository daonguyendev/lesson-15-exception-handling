package com.codegym.exception.exception_examples;

// Simulate API calls - if API is down or too slow 
// => throw custom exception
class NetworkException extends Exception {
    public NetworkException(String message) {
        super(message);
    }
}

public class HandleNetworkException {
    public static void main(String[] args) {
        try {
            callExternalAPI();
        } catch (NetworkException e) {
            System.out.println("Unable to call API: " + e.getMessage());
        }
    }

    static void callExternalAPI() throws NetworkException {
        boolean apiDown = true; // error simulation
        if (apiDown) {
            throw new NetworkException("API is currently unresponsive. Please try again later!");
        }
        System.out.println("API call successful!");
    }
}
