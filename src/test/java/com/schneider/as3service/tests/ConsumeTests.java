package com.schneider.as3service.tests;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

import org.junit.jupiter.api.Test;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.reactive.function.client.WebClient;

import com.schneider.as3service.tests.model.User;

import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;


public class ConsumeTests {
    @Test
    void testRestTemplate() {
    	RestTemplate restTemplate = new RestTemplate();
        ResponseEntity<List<User>> response = restTemplate.exchange(
        		"http://localhost:8080/as3service/users", HttpMethod.GET, null,
          new ParameterizedTypeReference<List<User>>(){});
        List<User> result = response.getBody();
        result.forEach(tweet -> System.out.println(tweet.getName()));
        System.out.println("Exiting BLOCKING Controller!");
    }
    @Test
    void testWebClient() {
    	Flux<User> tweetFlux = WebClient.create()
    		      .get()
    		      .uri("http://localhost:8080/as3service/users")
    		      .retrieve()
    		      .bodyToFlux(User.class);

//    		    tweetFlux.subscribe();
    	tweetFlux.subscribe(tweet -> System.out.println(tweet.toString()));
    		    Mono<List<User>> s = tweetFlux.collectList();
    		    for(User u:s.block()) {
    		    	System.out.println(u.getName());
    		    }
    		    System.out.println("Exiting NON-BLOCKING Controller!");
    		    
    }
    
    @Test
    void testWebClient2() {
    	WebClient webClient = WebClient.create("http://localhost:8080/as3service/users");
    	Mono<String> result = webClient.get()
    	   .retrieve()
    	   .bodyToMono(String.class);
    	String response = result.block();
    	System.out.println(response);
    }
    
    @Test
    void testWebClient3() {
    	WebClient webClient = WebClient.create("http://localhost:8080/as3service/users");
    	Mono<User[]> result = webClient.get()
    			.retrieve()
    			.bodyToMono(User[].class);
    	User[] users = result.block();
//    	System.out.println(Arrays.stream(users).map(User::getName).collect(Collectors.toList()));
    	List<User> uu = Arrays.stream(users).collect(Collectors.toList());
    	for(User u : uu) {
    		System.out.println(u.getName());
    	}
    }
}
