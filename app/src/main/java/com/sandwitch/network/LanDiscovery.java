package com.sandwitch.network;

import java.io.IOException;
import java.net.InetAddress;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

/**
 * LAN discovery to find available machines on the network
 */
public class LanDiscovery {
    
    private static final int TIMEOUT_MS = 500;
    private static final int THREAD_POOL_SIZE = 20;
    
    public interface DiscoveryCallback {
        void onHostFound(String hostname, String ipAddress);
        void onDiscoveryComplete(List<String> foundHosts);
        void onDiscoveryError(String error);
    }

    /**
     * Discover hosts on the local network
     * 
     * @param ipRangeBase Base IP address (e.g., "192.168.1") - will scan .1 to .254
     * @param callback Callback for discovery events
     */
    public static void discoverHosts(String ipRangeBase, final DiscoveryCallback callback) {
        new Thread(() -> {
            ExecutorService executor = Executors.newFixedThreadPool(THREAD_POOL_SIZE);
            List<String> foundHosts = new ArrayList<>();
            
            String[] parts = ipRangeBase.split("\\.");
            if (parts.length != 3) {
                callback.onDiscoveryError("Invalid IP range format. Use xxx.xxx.xxx");
                return;
            }
            
            // Scan IP range
            for (int i = 1; i <= 254; i++) {
                String ipAddress = ipRangeBase + "." + i;
                executor.execute(() -> {
                    try {
                        InetAddress address = InetAddress.getByName(ipAddress);
                        if (address.isReachable(TIMEOUT_MS)) {
                            String hostname = address.getHostName();
                            foundHosts.add(hostname + " (" + ipAddress + ")");
                            callback.onHostFound(hostname, ipAddress);
                        }
                    } catch (IOException ignored) {
                    }
                });
            }
            
            // Wait for all tasks to complete
            executor.shutdown();
            try {
                executor.awaitTermination(5, TimeUnit.MINUTES);
            } catch (InterruptedException e) {
                callback.onDiscoveryError("Discovery interrupted: " + e.getMessage());
                return;
            }
            
            callback.onDiscoveryComplete(foundHosts);
        }).start();
    }

    /**
     * Get the local subnet base IP address (e.g., "192.168.1" from "192.168.1.100")
     * 
     * @return Base IP address for the local network
     */
    public static String getLocalNetworkRange() {
        try {
            InetAddress localHost = InetAddress.getLocalHost();
            String hostAddress = localHost.getHostAddress();
            String[] parts = hostAddress.split("\\.");
            if (parts.length == 4) {
                return parts[0] + "." + parts[1] + "." + parts[2];
            }
        } catch (Exception ignored) {
        }
        return null;
    }

    /**
     * Perform a simple ping to check if a host is reachable
     * 
     * @param hostname Hostname or IP address
     * @return true if host is reachable, false otherwise
     */
    public static boolean pingHost(String hostname) {
        try {
            InetAddress address = InetAddress.getByName(hostname);
            return address.isReachable(TIMEOUT_MS);
        } catch (IOException e) {
            return false;
        }
    }
}
