package com.sibsutis.devices;

public class Phone extends Device {
    
    public Phone(int ip, int price) {
        super(ip, price, null);
    }
    
    public Phone(int ip, int price, String id) {
        super(ip, price, id);
    }

    @Override
    public String getDeviceType() {
        return "Phone";
    }
}