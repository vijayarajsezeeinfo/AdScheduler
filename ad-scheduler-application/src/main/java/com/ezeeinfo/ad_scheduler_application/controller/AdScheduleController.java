package com.ezeeinfo.ad_scheduler_application.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

import com.ezeeinfo.ad_scheduler_application.Service.AdSchedulerService3;
import com.ezeeinfo.ad_scheduler_application.dto.ShowResponse;

@RestController
public class AdScheduleController {

	@Autowired
	AdSchedulerService3 adSchedulerService3;
	
	@GetMapping("/show/{min}")
	public ShowResponse getResponse(@PathVariable("min") int minutes) {
		return adSchedulerService3.createSchedule(minutes);
	}
}
