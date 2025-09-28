package com.letterboxd.authentication_service.quartz;

import org.quartz.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.quartz.SchedulerFactoryBean;
import org.springframework.stereotype.Component;

import java.util.Date;

@Component
public class mySchedule {

    @Autowired
    private SchedulerFactoryBean schedulerFactoryBean;

    public void createMyschedule(int userId) throws SchedulerException {
        JobDetail jobDetail = JobBuilder.newJob(myJob.class)
                .usingJobData("userId", userId)
                .withIdentity("job_" + userId)
                .build();

        Date startTime = DateBuilder.futureDate(5, DateBuilder.IntervalUnit.MINUTE);

        Trigger trigger = TriggerBuilder.newTrigger()
                .startAt(startTime)
                .withIdentity("trigger_" + userId)
                .build();

        schedulerFactoryBean.getScheduler().scheduleJob(jobDetail, trigger);
    }
}
