package com.letterboxd.authentication_service.quartz;

import java.util.Optional;

import org.quartz.Job;
import org.quartz.JobDataMap;
import org.quartz.JobExecutionContext;
import org.quartz.JobExecutionException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.letterboxd.authentication_service.repos.myUserRepo;
import com.letterboxd.authentication_service.models.myUser;

@Component
public class myJob implements Job {

    @Autowired
    private myUserRepo myUserRepo;

    public myJob() {
      
    }

    @Override
    public void execute(JobExecutionContext context) throws JobExecutionException {
        JobDataMap jobDataMap = context.getMergedJobDataMap();
        int userId = jobDataMap.getInt("userId");

        Optional<myUser> existuser = myUserRepo.findById(userId);
        existuser.ifPresent(user -> {
            if(existuser.get().isAccess() == false) {
            	myUserRepo.delete(existuser.get());
            }
        });
    }
}
