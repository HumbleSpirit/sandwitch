package com.sandwitch.model;

/**
 * Machine model representing a remote machine (Linux or Windows)
 */
public class Machine {
    
    public enum MachineType {
        LINUX,
        WINDOWS
    }
    
    private String id;
    private String name;
    private String ipAddress;
    private String macAddress;
    private MachineType type;
    private String sshUsername;
    private String sshPassword;
    private String privateKeyPath;
    private boolean isDefault;
    
    public Machine(String id, String name, String ipAddress, String macAddress, 
                   MachineType type, String sshUsername) {
        this.id = id;
        this.name = name;
        this.ipAddress = ipAddress;
        this.macAddress = macAddress;
        this.type = type;
        this.sshUsername = sshUsername;
        this.isDefault = false;
    }
    
    // Getters
    public String getId() {
        return id;
    }
    
    public String getName() {
        return name;
    }
    
    public String getIpAddress() {
        return ipAddress;
    }
    
    public String getMacAddress() {
        return macAddress;
    }
    
    public MachineType getType() {
        return type;
    }
    
    public String getSshUsername() {
        return sshUsername;
    }
    
    public String getSshPassword() {
        return sshPassword;
    }
    
    public String getPrivateKeyPath() {
        return privateKeyPath;
    }
    
    public boolean isDefault() {
        return isDefault;
    }
    
    // Setters
    public void setName(String name) {
        this.name = name;
    }
    
    public void setIpAddress(String ipAddress) {
        this.ipAddress = ipAddress;
    }
    
    public void setMacAddress(String macAddress) {
        this.macAddress = macAddress;
    }
    
    public void setType(MachineType type) {
        this.type = type;
    }
    
    public void setSshUsername(String sshUsername) {
        this.sshUsername = sshUsername;
    }
    
    public void setSshPassword(String sshPassword) {
        this.sshPassword = sshPassword;
    }
    
    public void setPrivateKeyPath(String privateKeyPath) {
        this.privateKeyPath = privateKeyPath;
    }
    
    public void setDefault(boolean isDefault) {
        this.isDefault = isDefault;
    }
    
    public String getBroadcastAddress() {
        String[] parts = ipAddress.split("\\.");
        if (parts.length == 4) {
            return parts[0] + "." + parts[1] + "." + parts[2] + ".255";
        }
        return "255.255.255.255";
    }
    
    @Override
    public String toString() {
        return name + " (" + ipAddress + ") [" + type + "]";
    }
}
