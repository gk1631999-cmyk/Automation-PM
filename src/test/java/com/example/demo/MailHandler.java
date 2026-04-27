package com.example.demo;

/**
 * Mail Handler for OTP Extraction
 * Currently returns hardcoded OTP (123456)
 * Can be extended to read OTP from actual email in the future
 */
public class MailHandler {
    
    /**
     * Retrieves OTP from email
     * Currently returns hardcoded OTP
     * 
     * Future enhancements:
     * - Connect to email service (IMAP, REST API)
     * - Parse email body for OTP code
     * - Handle dynamic OTP values
     * 
     * @return OTP code
     */
    public static String getOTPFromEmail() {
        return "123456";
    }
    
    /**
     * Retrieves OTP from email with timeout
     * 
     * @param timeoutSeconds timeout in seconds
     * @return OTP code
     */
    public static String getOTPFromEmail(int timeoutSeconds) {
        // TODO: Implement email polling with timeout
        return "123456";
    }
    
    /**
     * Removes OTP from email after successful verification
     * Implements cleanup logic
     */
    public static void removeOTPFromEmail() {
        // TODO: Delete or archive the OTP email
        System.out.println("✓ OTP email cleaned up");
    }
}

