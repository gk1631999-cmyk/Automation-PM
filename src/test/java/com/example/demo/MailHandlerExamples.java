package com.example.demo;

/**
 * Example Code for Future Mail Handler Enhancements
 * 
 * This file contains example implementations for integrating
 * real email services to extract OTP codes dynamically.
 */

/*
 * EXAMPLE 1: Using JavaMail API (IMAP)
 * 
 * Add dependency to pom.xml:
 * <dependency>
 *     <groupId>javax.mail</groupId>
 *     <artifactId>javax.mail-api</artifactId>
 *     <version>1.6.2</version>
 * </dependency>
 * <dependency>
 *     <groupId>com.sun.mail</groupId>
 *     <artifactId>javax.mail</artifactId>
 *     <version>1.6.2</version>
 * </dependency>
 * 
 * Example implementation:
 * 
 * public static String getOTPFromGmail(String email, String password) {
 *     Properties props = new Properties();
 *     props.put("mail.imap.host", "imap.gmail.com");
 *     props.put("mail.imap.port", "993");
 *     props.put("mail.imap.starttls.enable", "true");
 *     
 *     Session session = Session.getInstance(props);
 *     
 *     try {
 *         IMAPStore store = (IMAPStore) session.getStore("imaps");
 *         store.connect("imap.gmail.com", email, password);
 *         
 *         Folder inbox = store.getFolder("INBOX");
 *         inbox.open(Folder.READ_ONLY);
 *         
 *         Message[] messages = inbox.getMessages();
 *         Message latestEmail = messages[messages.length - 1];
 *         
 *         String content = latestEmail.getContent().toString();
 *         String otp = extractOTPFromContent(content);
 *         
 *         inbox.close(false);
 *         store.close();
 *         
 *         return otp;
 *     } catch (Exception e) {
 *         throw new RuntimeException("Failed to fetch OTP from email", e);
 *     }
 * }
 * 
 * private static String extractOTPFromContent(String content) {
 *     // Use regex to extract 6-digit code
 *     Pattern pattern = Pattern.compile("\\b\\d{6}\\b");
 *     Matcher matcher = pattern.matcher(content);
 *     if (matcher.find()) {
 *         return matcher.group();
 *     }
 *     throw new RuntimeException("OTP not found in email");
 * }
 */

/*
 * EXAMPLE 2: Using Gmail API (REST)
 * 
 * Add dependency to pom.xml:
 * <dependency>
 *     <groupId>com.google.api-client</groupId>
 *     <artifactId>google-api-client</artifactId>
 *     <version>1.32.1</version>
 * </dependency>
 * <dependency>
 *     <groupId>com.google.oauth-client</groupId>
 *     <artifactId>google-oauth-client-jetty</artifactId>
 *     <version>1.32.1</version>
 * </dependency>
 * <dependency>
 *     <groupId>com.google.apis</groupId>
 *     <artifactId>google-api-services-gmail</artifactId>
 *     <version>v1-rev110-1.25.0</version>
 * </dependency>
 * 
 * Example implementation:
 * 
 * public static String getOTPFromGmailAPI(String accessToken) {
 *     Gmail gmail = new Gmail.Builder(
 *         new NetHttpTransport(),
 *         new JacksonFactory(),
 *         request -> request.getHeaders().setAuthorization("Bearer " + accessToken)
 *     ).build();
 *     
 *     try {
 *         ListMessagesResponse response = gmail.users()
 *             .messages()
 *             .list("me")
 *             .setQ("from:noreply@wealthmax.local")
 *             .execute();
 *         
 *         if (response.getMessages() != null && !response.getMessages().isEmpty()) {
 *             Message message = gmail.users()
 *                 .messages()
 *                 .get("me", response.getMessages().get(0).getId())
 *                 .execute();
 *             
 *             String content = getMessageContent(message);
 *             return extractOTPFromContent(content);
 *         }
 *     } catch (IOException e) {
 *         throw new RuntimeException("Failed to fetch OTP from Gmail API", e);
 *     }
 *     
 *     return null;
 * }
 */

/*
 * EXAMPLE 3: Using REST API (Custom Email Service)
 * 
 * Add dependency to pom.xml:
 * <dependency>
 *     <groupId>org.apache.httpcomponents</groupId>
 *     <artifactId>httpclient</artifactId>
 *     <version>4.5.13</version>
 * </dependency>
 * <dependency>
 *     <groupId>com.google.code.gson</groupId>
 *     <artifactId>gson</artifactId>
 *     <version>2.8.9</version>
 * </dependency>
 * 
 * Example implementation:
 * 
 * public static String getOTPFromEmailAPI(String email) {
 *     String apiUrl = "https://api.emailservice.com/otp";
 *     
 *     try {
 *         HttpClient httpClient = HttpClients.createDefault();
 *         HttpGet request = new HttpGet(apiUrl + "?email=" + email);
 *         request.setHeader("Authorization", "Bearer YOUR_API_KEY");
 *         
 *         HttpResponse response = httpClient.execute(request);
 *         HttpEntity entity = response.getEntity();
 *         
 *         String responseBody = EntityUtils.toString(entity);
 *         JsonObject jsonResponse = JsonParser.parseString(responseBody).getAsJsonObject();
 *         
 *         return jsonResponse.get("otp").getAsString();
 *     } catch (IOException e) {
 *         throw new RuntimeException("Failed to fetch OTP from API", e);
 *     }
 * }
 */

/*
 * EXAMPLE 4: OTP Extraction with Regex
 * 
 * Utility method to extract OTP from email content:
 * 
 * public static String extractOTPFromContent(String content) {
 *     // Pattern 1: 6-digit code
 *     Pattern pattern1 = Pattern.compile("\\b\\d{6}\\b");
 *     
 *     // Pattern 2: Code: XXXXXX
 *     Pattern pattern2 = Pattern.compile("(?i)code[:\\s]+([\\d]{6})");
 *     
 *     // Pattern 3: OTP = XXXXXX
 *     Pattern pattern3 = Pattern.compile("(?i)otp[:\\s]*([\\d]{6})");
 *     
 *     Matcher matcher = pattern1.matcher(content);
 *     if (matcher.find()) {
 *         return matcher.group();
 *     }
 *     
 *     matcher = pattern2.matcher(content);
 *     if (matcher.find()) {
 *         return matcher.group(1);
 *     }
 *     
 *     matcher = pattern3.matcher(content);
 *     if (matcher.find()) {
 *         return matcher.group(1);
 *     }
 *     
 *     throw new RuntimeException("Could not extract OTP from content");
 * }
 */

/*
 * EXAMPLE 5: With Retry Logic
 * 
 * public static String getOTPFromEmailWithRetry(String email, int maxAttempts, int delaySeconds) {
 *     for (int attempt = 1; attempt <= maxAttempts; attempt++) {
 *         try {
 *             System.out.println("Fetching OTP... Attempt " + attempt + "/" + maxAttempts);
 *             
 *             String otp = getOTPFromEmail(email);
 *             System.out.println("✓ OTP fetched successfully: " + otp);
 *             return otp;
 *             
 *         } catch (Exception e) {
 *             System.out.println("✗ Attempt " + attempt + " failed: " + e.getMessage());
 *             
 *             if (attempt < maxAttempts) {
 *                 System.out.println("  Retrying in " + delaySeconds + " seconds...");
 *                 try {
 *                     Thread.sleep(delaySeconds * 1000);
 *                 } catch (InterruptedException ie) {
 *                     Thread.currentThread().interrupt();
 *                     throw new RuntimeException("Interrupted while waiting for retry", ie);
 *                 }
 *             }
 *         }
 *     }
 *     
 *     throw new RuntimeException("Failed to fetch OTP after " + maxAttempts + " attempts");
 * }
 * 
 * // Usage:
 * String otp = getOTPFromEmailWithRetry("admin@wealthmax.local", 3, 5);
 */

/*
 * EXAMPLE 6: Email Cleanup After OTP Verification
 * 
 * public static void removeOTPEmails(String email, String password) {
 *     Properties props = new Properties();
 *     props.put("mail.imap.host", "imap.gmail.com");
 *     props.put("mail.imap.port", "993");
 *     props.put("mail.imap.starttls.enable", "true");
 *     
 *     Session session = Session.getInstance(props);
 *     
 *     try {
 *         IMAPStore store = (IMAPStore) session.getStore("imaps");
 *         store.connect("imap.gmail.com", email, password);
 *         
 *         Folder inbox = store.getFolder("INBOX");
 *         inbox.open(Folder.READ_WRITE);
 *         
 *         // Search for OTP emails
 *         SearchTerm searchTerm = new SubjectTerm("verification code");
 *         Message[] messages = inbox.search(searchTerm);
 *         
 *         // Mark as deleted
 *         for (Message message : messages) {
 *             message.setFlag(Flags.Flag.DELETED, true);
 *         }
 *         
 *         inbox.expunge();
 *         inbox.close(true);
 *         store.close();
 *         
 *         System.out.println("✓ OTP emails cleaned up");
 *     } catch (Exception e) {
 *         throw new RuntimeException("Failed to clean up emails", e);
 *     }
 * }
 */

/*
 * EXAMPLE 7: Integration with UserManagement Test
 * 
 * Update UserManagement.java testSuccessfulLoginWithOTP():
 * 
 * @Test
 * public void testSuccessfulLoginWithOTP() {
 *     try {
 *         // ... existing steps ...
 *         
 *         // Step 5: Enter OTP (from actual email)
 *         System.out.println("\n--- Step 5: Enter OTP ---");
 *         String otp = MailHandler.getOTPFromEmailWithRetry(TEST_EMAIL, 3, 5);
 *         enterOTP(otp);
 *         
 *         // Step 6: Click Verify
 *         System.out.println("\n--- Step 6: Click Verify ---");
 *         clickVerifyButton();
 *         
 *         // Step 7: Verify Dashboard
 *         System.out.println("\n--- Step 7: Verify Dashboard Access ---");
 *         verifyDashboardAccess();
 *         
 *         // Step 8: Cleanup emails
 *         System.out.println("\n--- Step 8: Cleanup ---");
 *         MailHandler.removeOTPEmails(TEST_EMAIL, TEST_EMAIL_PASSWORD);
 *         
 *         System.out.println("\n✓✓✓ LOGIN TEST PASSED ✓✓✓\n");
 *     } catch (Exception e) {
 *         System.out.println("\n✗✗✗ LOGIN TEST FAILED ✗✗✗");
 *         e.printStackTrace();
 *         throw e;
 *     }
 * }
 */

/*
 * EXAMPLE 8: Configuration File (application.properties)
 * 
 * # Email Configuration
 * mail.provider=gmail
 * mail.smtp.host=smtp.gmail.com
 * mail.smtp.port=587
 * mail.smtp.auth=true
 * mail.smtp.starttls.enable=true
 * 
 * # Gmail IMAP
 * mail.imap.host=imap.gmail.com
 * mail.imap.port=993
 * mail.imap.starttls.enable=true
 * 
 * # API Configuration
 * mail.api.url=https://api.emailservice.com
 * mail.api.key=YOUR_API_KEY
 * mail.api.timeout=30
 * 
 * # OTP Configuration
 * otp.length=6
 * otp.retry.attempts=3
 * otp.retry.delay=5
 * otp.email.subject=verification code
 */

public class MailHandlerExamples {
    // This file contains examples only - do not execute directly
}

