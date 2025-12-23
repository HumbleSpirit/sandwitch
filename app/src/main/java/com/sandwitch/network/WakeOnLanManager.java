package com.sandwitch.network;

import java.io.IOException;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;

/**
 * Wake-on-LAN utility to send magic packets
 */
public class WakeOnLanManager {
    
    private static final int WOL_PORT = 9;
    private static final int MAC_ADDRESS_LENGTH = 6;
    private static final int PACKET_LENGTH = 102;
    private static final byte MAGIC_PATTERN = (byte) 0xFF;

    /**
     * Send a Wake-on-LAN packet to a target machine
     * 
     * @param macAddress MAC address in format "00:11:22:33:44:55"
     * @param broadcastAddress Broadcast address (e.g., "192.168.1.255")
     * @throws IOException if socket operations fail
     */
    public static void sendWolPacket(String macAddress, String broadcastAddress) throws IOException {
        byte[] magicPacket = createMagicPacket(macAddress);
        
        InetAddress address = InetAddress.getByName(broadcastAddress);
        DatagramSocket socket = new DatagramSocket();
        socket.setBroadcast(true);
        
        DatagramPacket packet = new DatagramPacket(
            magicPacket,
            magicPacket.length,
            address,
            WOL_PORT
        );
        
        socket.send(packet);
        socket.close();
    }

    /**
     * Create a magic packet for Wake-on-LAN
     * Magic packet format: 6 bytes of 0xFF followed by 16 repetitions of the MAC address
     * 
     * @param macAddress MAC address in format "00:11:22:33:44:55"
     * @return byte array representing the magic packet
     */
    private static byte[] createMagicPacket(String macAddress) throws IllegalArgumentException {
        byte[] magicPacket = new byte[PACKET_LENGTH];
        
        // Fill first 6 bytes with 0xFF
        for (int i = 0; i < 6; i++) {
            magicPacket[i] = MAGIC_PATTERN;
        }
        
        // Parse MAC address
        byte[] macBytes = getMacBytes(macAddress);
        
        // Repeat MAC address 16 times
        for (int i = 0; i < 16; i++) {
            System.arraycopy(macBytes, 0, magicPacket, 6 + (i * MAC_ADDRESS_LENGTH), MAC_ADDRESS_LENGTH);
        }
        
        return magicPacket;
    }

    /**
     * Convert MAC address string to bytes
     * 
     * @param macAddress MAC address in format "00:11:22:33:44:55"
     * @return 6-byte array representing the MAC address
     */
    private static byte[] getMacBytes(String macAddress) throws IllegalArgumentException {
        String[] hex = macAddress.split(":");
        
        if (hex.length != MAC_ADDRESS_LENGTH) {
            throw new IllegalArgumentException("Invalid MAC address format. Use XX:XX:XX:XX:XX:XX");
        }
        
        byte[] macBytes = new byte[MAC_ADDRESS_LENGTH];
        for (int i = 0; i < MAC_ADDRESS_LENGTH; i++) {
            try {
                macBytes[i] = (byte) Integer.parseInt(hex[i], 16);
            } catch (NumberFormatException e) {
                throw new IllegalArgumentException("Invalid MAC address hex value: " + hex[i]);
            }
        }
        
        return macBytes;
    }
}
