package com.letterboxd.authentication_service.controller;
import org.thymeleaf.context.Context;
import org.thymeleaf.spring6.SpringTemplateEngine;
import org.springframework.security.core.Authentication;

import java.time.LocalDateTime;
import java.time.temporal.ChronoUnit;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

import org.quartz.DateBuilder;
import org.quartz.JobBuilder;
import org.quartz.JobDetail;
import org.quartz.Trigger;
import org.quartz.TriggerBuilder;
import org.quartz.impl.StdSchedulerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.letterboxd.authentication_service.Security.JwtTokenGenerate;
import com.letterboxd.authentication_service.emailservice.EmailService;
import com.letterboxd.authentication_service.models.Credentails;
import com.letterboxd.authentication_service.models.jwtResponse;
import com.letterboxd.authentication_service.models.myUser;
import com.letterboxd.authentication_service.quartz.myJob;
import com.letterboxd.authentication_service.quartz.mySchedule;
import com.letterboxd.authentication_service.repos.myUserRepo;
import com.netflix.spectator.impl.Scheduler;

import io.jsonwebtoken.io.IOException;

import org.thymeleaf.context.Context;

import jakarta.mail.MessagingException;
import jakarta.mail.internet.MimeMessage;
import jakarta.servlet.http.HttpServletResponse;

@RestController
@RequestMapping("api/auth")
public class myUserController {

   myUserRepo myUserRepo;
   
   PasswordEncoder passwordEncoder;

   AuthenticationManager authenticationManager;
   JwtTokenGenerate jwtTokenGenerate;   
   mySchedule mySchedule;
   
   EmailService emailService;
public myUserController(com.letterboxd.authentication_service.repos.myUserRepo myUserRepo,
		PasswordEncoder passwordEncoder, AuthenticationManager authenticationManager, JwtTokenGenerate jwtTokenGenerate,
		com.letterboxd.authentication_service.quartz.mySchedule mySchedule, EmailService emailService) {
	super();
	this.myUserRepo = myUserRepo;
	this.passwordEncoder = passwordEncoder;
	this.authenticationManager = authenticationManager;
	this.jwtTokenGenerate = jwtTokenGenerate;
	this.mySchedule = mySchedule;
	this.emailService = emailService;
}


@GetMapping("/getdetails")
   public ResponseEntity<String> getUserDetails(@RequestParam String email) {
	   System.out.println(email);
       Optional<myUser> myUser = myUserRepo.findByemail(email);
       if (myUser.isEmpty()) return ResponseEntity.badRequest().body("user Not found");
       return ResponseEntity.ok(myUser.get().getRole());
   }


   @PostMapping("/create")
   public ResponseEntity<?> createUser(@RequestBody myUser myUser) {
	    if(myUserRepo.existsByemail(myUser.getEmail())) {
	    	return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("This email is already exist");
	    }else if (myUserRepo.existsByuserName(myUser.getUserName())) {
			return ResponseEntity.status(HttpStatus.CONFLICT).body("This username is not available try anotherone");
		}
       try {
           myUser.setPassword(passwordEncoder.encode(myUser.getPassword()));
           myUser.setRole("USER");
           myUser.setAccess(true);
           myUser.setTimeanddate(LocalDateTime.now().truncatedTo(ChronoUnit.MINUTES));
        myUser savedUser=   myUserRepo.save(myUser);
//       mySchedule.createMyschedule(savedUser.getId());
//         
//        emailService.sendEmail(savedUser);
      
           return ResponseEntity.status(HttpStatus.CREATED).body("sucess");

       } catch (Exception e) {
           return ResponseEntity.internalServerError().body("something went wrong");
       }
   }


 
   @PostMapping("/login")
   public ResponseEntity<?> login(@RequestBody Credentails credentails){
	   try {
		
		   UsernamePasswordAuthenticationToken token =
                   new UsernamePasswordAuthenticationToken(
                           credentails.getEmail(),
                           credentails.getPassword()
                   );

           Authentication authentication = authenticationManager.authenticate(token);
           Map<String, String> clamis = new HashMap<>();
           clamis.put("role", "USER");
           
           clamis.put("userId", String.valueOf(myUserRepo.findByemail(credentails.getEmail()).get().getId()));
           String tokens = jwtTokenGenerate.GenerateToken(clamis, credentails.getEmail());
           Optional<myUser> existMyUser = myUserRepo.findByemail(credentails.getEmail());
             jwtResponse jwtResponse = new jwtResponse(existMyUser.get().getId(), tokens);
		   return ResponseEntity.status(HttpStatus.CREATED).body(jwtResponse);
		
		   
	}catch (UsernameNotFoundException e) {
		return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("email didn't exist");
		}
	   catch (Exception e) {
		return ResponseEntity.badRequest().body("Password is wrong");
	}
   }


 
    @GetMapping("/existbyid/{id}")
    public boolean existById(@PathVariable int id) {
    	System.err.println("hello");
    
    	return myUserRepo.existsById(id);
    }
    
    @GetMapping("/validate/{username}")
    public void validate(@PathVariable String username, HttpServletResponse response) throws IOException, java.io.IOException {
        Optional<myUser> exist = myUserRepo.findByuserName(username);
        
        if (exist.isEmpty()) {
           response.setContentType("text/plain");
            response.setStatus(HttpServletResponse.SC_NOT_FOUND);
            response.getWriter().write("Something went wrong: user not found");
            return;
        }

        // Activate and redirect if user exists
        exist.get().setAccess(true);
        myUserRepo.save(exist.get());
        response.sendRedirect("http://localhost:5173");
    }

}
