package com.sandwitch.network;

import com.jcraft.jsch.JSch;
import com.jcraft.jsch.JSchException;
import com.jcraft.jsch.Session;

/**
 * SSH manager for executing shutdown commands on remote machines
 */
public class SshManager {
    
    private static final int SSH_PORT = 22;
    private static final int TIMEOUT_MS = 10000;
    private static final String SSH_KEY_TYPE = "RSA";

    /**
     * Execute shutdown command on a remote Linux machine via SSH
     * 
     * @param hostname Hostname or IP address of the target machine
     * @param username SSH username
     * @param password SSH password (or null if using key authentication)
     * @param privateKeyPath Path to private key file (or null if using password)
     * @throws JSchException if SSH connection fails
     */
    public static void shutdownLinux(String hostname, String username, String password, String privateKeyPath) 
            throws JSchException {
        String shutdownCommand = "sudo shutdown -h now";
        executeRemoteCommand(hostname, username, password, privateKeyPath, shutdownCommand);
    }

    /**
     * Execute shutdown command on a remote Windows machine via SSH
     * Assumes Windows OpenSSH Server is installed
     * 
     * @param hostname Hostname or IP address of the target machine
     * @param username SSH username
     * @param password SSH password (or null if using key authentication)
     * @param privateKeyPath Path to private key file (or null if using password)
     * @throws JSchException if SSH connection fails
     */
    public static void shutdownWindows(String hostname, String username, String password, String privateKeyPath) 
            throws JSchException {
        String shutdownCommand = "shutdown /s /t 30 /c \"Remote shutdown via Sandwitch\"";
        executeRemoteCommand(hostname, username, password, privateKeyPath, shutdownCommand);
    }

    /**
     * Test SSH connection to a remote machine
     * 
     * @param hostname Hostname or IP address
     * @param username SSH username
     * @param password SSH password
     * @param privateKeyPath Path to private key file
     * @return true if connection is successful, false otherwise
     */
    public static boolean testConnection(String hostname, String username, String password, String privateKeyPath) {
        try {
            String result = executeRemoteCommand(hostname, username, password, privateKeyPath, "echo 'SSH Connection Successful'");
            return result != null && !result.isEmpty();
        } catch (JSchException e) {
            return false;
        }
    }

    /**
     * Execute an arbitrary command on a remote machine
     * 
     * @param hostname Hostname or IP address
     * @param username SSH username
     * @param password SSH password (or null if using key authentication)
     * @param privateKeyPath Path to private key file (or null if using password)
     * @param command Command to execute
     * @return Output from the command
     * @throws JSchException if SSH operations fail
     */
    public static String executeRemoteCommand(String hostname, String username, String password, 
                                               String privateKeyPath, String command) throws JSchException {
        JSch jsch = new JSch();
        Session session = null;
        
        try {
            // Configure private key if provided
            if (privateKeyPath != null && !privateKeyPath.isEmpty()) {
                jsch.addIdentity(privateKeyPath);
            }
            
            // Create session
            session = jsch.getSession(username, hostname, SSH_PORT);
            
            // Set password if provided
            if (password != null && !password.isEmpty()) {
                session.setPassword(password);
            }
            
            // Configure session properties
            session.setConfig("StrictHostKeyChecking", "no");
            session.setConfig("PreferredAuthentications", "publickey,password");
            session.setTimeout(TIMEOUT_MS);
            
            // Connect
            session.connect();
            
            // Execute command
            com.jcraft.jsch.ChannelExec channel = (com.jcraft.jsch.ChannelExec) session.openChannel("exec");
            channel.setCommand(command);
            channel.setInputStream(null);
            
            java.io.InputStream in = channel.getInputStream();
            channel.connect();
            
            // Read response
            StringBuilder response = new StringBuilder();
            byte[] tmp = new byte[1024];
            while (true) {
                while (in.available() > 0) {
                    int i = in.read(tmp, 0, 1024);
                    if (i < 0) break;
                    response.append(new String(tmp, 0, i));
                }
                if (channel.isClosed()) {
                    break;
                }
                try {
                    Thread.sleep(100);
                } catch (Exception ignored) {}
            }
            
            channel.disconnect();
            return response.toString();
            
        } finally {
            if (session != null) {
                session.disconnect();
            }
        }
    }
}
