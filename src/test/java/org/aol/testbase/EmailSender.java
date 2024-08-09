package org.aol.testbase;

import java.io.File;
import java.util.Properties;
import javax.activation.DataHandler;
import javax.activation.DataSource;
import javax.activation.FileDataSource;
import javax.mail.*;
import javax.mail.internet.*;

public class EmailSender 
{
	public static void sendEmail(String filePath, String senderEmail, String recipientEmail,
			String subject, String body, String smtpHost, int smtpPort,
			String username, String password) 
	{
		// SMTP server configuration
		Properties props = new Properties();
		props.put("mail.smtp.auth", "true");
		props.put("mail.smtp.starttls.enable", "true");
		props.put("mail.smtp.host", smtpHost);
		props.put("mail.smtp.port", smtpPort);

		// Create a session with authentication
		Session session = Session.getInstance(props, new Authenticator() 
		{
			@Override
			protected PasswordAuthentication getPasswordAuthentication() 
			{
				return new PasswordAuthentication(username, password);
			}
		});

		try {
			// Create a default MimeMessage object
			MimeMessage message = new MimeMessage(session);

			// Set From: header field of the header
			message.setFrom(new InternetAddress(senderEmail));

			// Set To: header field of the header
			message.addRecipient(Message.RecipientType.TO, new InternetAddress(recipientEmail));

			// Set Subject: header field
			message.setSubject(subject);

			// Create the message body part
			BodyPart messageBodyPart = new MimeBodyPart();

			// Now set the actual message
			messageBodyPart.setText(body);

			// Create a multi part message
			Multipart multipart = new MimeMultipart();

			// Set text message part
			multipart.addBodyPart(messageBodyPart);

			// Part two is attachment
			messageBodyPart = new MimeBodyPart();
			DataSource source = new FileDataSource(filePath);
			messageBodyPart.setDataHandler(new DataHandler(source));
			messageBodyPart.setFileName(filePath);
			multipart.addBodyPart(messageBodyPart);

			// Send the complete message parts
			message.setContent(multipart);

			// Send message
			Transport.send(message);
			System.out.println("Email sent successfully.");
		} 
		catch (MessagingException e) 
		{
			throw new RuntimeException(e);
		}
	}

	public static void sendReportByEmail() 
	{
		String rootPath = System.getProperty("user.dir");
		File latestFile = getLatestFileFromFolder(rootPath);

		if (latestFile != null) 
		{
			// Call the email sending logic
			sendEmail(latestFile.getAbsolutePath(),"nilesh.dashpute@artofliving.org", "nd00783471@techmahindra.com"
					, "Selenium Test Report", "Please find attached the Selenium test report.",
					"smtp.sendgrid.net", 587, "apikey", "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");
		} else 
		{
			System.out.println("No report files found in the specified folder.");
		}
	}

	private static File getLatestFileFromFolder(String rootPath) 
	{
		String folderPath = rootPath + File.separator + "reports";
		File dir = new File(folderPath);
		File[] files = dir.listFiles((dir1, name) -> name.endsWith(".html") || name.endsWith(".txt"));

		if (files == null || files.length == 0) 
		{
			return null;
		}

		// Find the latest file based on last modified time
		File latestFile = files[0];
		for (int i = 1; i < files.length; i++) 
		{
			if (files[i].lastModified() > latestFile.lastModified()) 
			{
				latestFile = files[i];
			}
		}
		return latestFile;
	}
}
