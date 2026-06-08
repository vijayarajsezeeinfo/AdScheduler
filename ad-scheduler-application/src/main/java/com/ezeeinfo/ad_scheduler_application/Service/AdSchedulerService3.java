package com.ezeeinfo.ad_scheduler_application.Service;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import org.springframework.stereotype.Service;

import com.ezeeinfo.ad_scheduler_application.dto.AdSession;
import com.ezeeinfo.ad_scheduler_application.dto.ShowResponse;
import com.ezeeinfo.ad_scheduler_application.model.Ad;
import com.ezeeinfo.ad_scheduler_application.model.Show;

@Service
public class AdSchedulerService3 {
	
	private final Map<String, Integer> adUsageMap=new LinkedHashMap<String, Integer>();
	
	public ShowResponse createSchedule(int showDurationMinutes) {
		List<Ad> availableAds=List.of(
				new Ad("ad1",10),
				new Ad("ad2",20),
				new Ad("ad3",30),
				new Ad("ad4",10),
				new Ad("ad5",20),
				new Ad("ad6",30));
		
		for(Ad ad: availableAds) {
			adUsageMap.put(ad.getName(), 0);
		}
		
		List<AdSession> sessions=new ArrayList<AdSession>();
		int[] sessionDurationsMinutes= {2,4,3};
		int trigger=20;
		int index=0;
		while(trigger<=showDurationMinutes) {
			int sessionDurationMinutes=sessionDurationsMinutes[index % sessionDurationsMinutes.length];
			
			AdSession session=new AdSession();
			session.setTriggerMinute(trigger);
			session.setSessionDurationSeconds(sessionDurationMinutes*60);
			
			fillAdsFairly(session,availableAds);
			sessions.add(session);
			
			trigger+=20;
			index++;
			
		}
		Show show=new Show();
		show.setName("Kalakapovathu yaaru");
		show.setAdSessions(sessions);
		show.setDurationMinutes(showDurationMinutes);
		
		Map<String , Double> percentageMap=new LinkedHashMap<String, Double>();
		percentageMap=calculateAdPercentage(show);
		
		ShowResponse showResponse=new ShowResponse();
		showResponse.setShow(show);
		showResponse.setAdPercentage(percentageMap);
		
		return showResponse;
	}
	
	public AdSession fillAdsFairly(AdSession session, List<Ad> availableAds) {
		int remaining=session.getSessionDurationSeconds();
		List<Ad> sortedAds=new ArrayList<Ad>(availableAds);
		
		
		while(remaining>0) {
			sortedAds.sort(Comparator
					.comparingInt(ad->adUsageMap.get(ad.getName())));

			boolean isAdAdded=false;
			
			for(Ad ad:sortedAds) {
				if(ad.getDurationSeconds()<=remaining) {
					session.getAds().add(ad);
					remaining-=ad.getDurationSeconds();
					adUsageMap.put(ad.getName(), adUsageMap.get(ad.getName())+ad.getDurationSeconds());
					isAdAdded=true;
					break;
				}
			}
			
			if(!isAdAdded) {
				break;
			}
		}
        return session;	
	}
	
	
	public Map<String, Double> calculateAdPercentage(Show show){
		Map<String, Integer> durationMap=new LinkedHashMap<String, Integer>();
		
		for(AdSession session: show.getAdSessions()) {
			for(Ad ad: session.getAds()) {
				durationMap.put(ad.getName(), 
						durationMap.getOrDefault(ad.getName(), 0)+ad.getDurationSeconds());
			}
		}
		
		Map<String, Double> adPercentageMap=new LinkedHashMap<String, Double>();
		
		for(Map.Entry<String,Integer> entry:durationMap.entrySet()) {
			double percentage=(entry.getValue()*100.0)/(show.getDurationMinutes()*60);
			adPercentageMap.put(entry.getKey(), 
					Math.round(percentage*100.0)/100.0);
		}
		return adPercentageMap;
	}
	

}
