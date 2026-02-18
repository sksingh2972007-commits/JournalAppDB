package net.engineering.JornalApp.schedular;


import net.engineering.JornalApp.Repository.userRepositoryImpl;
import net.engineering.JornalApp.entity.User;
import net.engineering.JornalApp.entity.journalEntry;
import net.engineering.JornalApp.enums.Sentiment;
import net.engineering.JornalApp.service.EmailService;
import net.engineering.JornalApp.service.sentimentAnalysisService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.mongodb.core.aggregation.ArrayOperators;
import org.springframework.data.mongodb.core.annotation.Collation;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.time.temporal.ChronoUnit;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Component
public class UserSchedular {

    @Autowired
    private EmailService emailService;


    @Autowired
    private userRepositoryImpl userRepository;

    @Autowired
    private sentimentAnalysisService service;

    @Scheduled(cron = "0 0 9 * * SUN")         // sec min hour dayOfTheMonth month dayoftheWeek  == for scheduling this code for the sunday at 9 am
    public void fetchUsersAndSendMail(){
        List<User> users=userRepository.getUserForSA();
        for (User user:users){
            List<journalEntry> journalEntries=user.getJournalEntries();
            List<Sentiment> sentiments=journalEntries.stream().filter(x->x.getDate().isAfter(LocalDateTime.now().minus(7,ChronoUnit.DAYS))).map(x->x.getSentiment()).collect(Collectors.toList());
            Map<Sentiment,Integer> sentimentCounts=new HashMap<>();
            for (Sentiment sentiment:sentiments){
                sentimentCounts.put(sentiment,sentimentCounts.getOrDefault(sentiment,0)+1);
            }
            Sentiment mostFrequentSentiment=null;
            int maxCount=0;
            for (Map.Entry<Sentiment,Integer>entry:sentimentCounts.entrySet()){
                if(entry.getValue()>maxCount){
                    maxCount=entry.getValue();
                    mostFrequentSentiment=entry.getKey();
                }
            }
            if(mostFrequentSentiment!=null){
                emailService.sendEmail(user.getEmail(),"Sentiment for last 7 days",mostFrequentSentiment.toString());
            }
//            List<String> filteredEntries=journalEntries.stream()
//                    .filter(x->x.getDate().isAfter(LocalDateTime.now().minusDays(7)))
//                    .map(x->x.getContent())
//                    .collect(Collectors.toList());
//            String entry =String.join(" ",filteredEntries);
//            String sentiment=service.getSentiment(entry);
//            emailService.sendEmail(user.getEmail(),"sentiment for last 7 days", sentiment);
        }
    }

}
