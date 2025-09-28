package com.letterboxd.authentication_service.emailservice;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.scheduling.annotation.Async;
import org.springframework.scheduling.annotation.EnableAsync;
import org.springframework.stereotype.Service;
import org.thymeleaf.context.Context;
import org.thymeleaf.spring6.SpringTemplateEngine;

import com.letterboxd.authentication_service.models.myUser;

import jakarta.mail.MessagingException;
import jakarta.mail.internet.MimeMessage;

@Service
@EnableAsync
public class EmailService {

	  @Autowired
	   JavaMailSender javaMailSender;
	   
	   @Autowired
	   SpringTemplateEngine springTemplateEngine;
	
	   @Async
	  public void sendEmail(myUser user) {
	       try {
	           // Create email message
	           MimeMessage message = javaMailSender.createMimeMessage();
	           MimeMessageHelper helper = new MimeMessageHelper(message, true, "UTF-8");

	           // Set email details
	           helper.setTo(user.getEmail());
	           helper.setFrom("kalyankola71@gmail.com");
	           helper.setSubject("CineMate - Email Verification");

	           // Prepare Thymeleaf context with dynamic variables
	           Context context = new Context();
	           context.setVariable("userName", user.getUserName());
	           context.setVariable("email", user.getEmail());
	           context.setVariable("activationUrl", "http://localhost:8080/api/auth/validate/" + user.getUserName());

	           // Process the email-verification.html template
	           String htmlContent = springTemplateEngine.process("email-verification", context);

	           // Set HTML content to email
	           helper.setText(htmlContent, true); // true enables HTML

	           // Send the email
	           javaMailSender.send(message);

	       } catch (MessagingException e) {
	           e.printStackTrace(); // log or handle the exception properly in production
	       }
	   }

}
