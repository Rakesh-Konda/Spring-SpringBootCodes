package com.rock.configs;

import org.springframework.cloud.client.loadbalancer.LoadBalanced;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Scope;
import org.springframework.web.client.RestClient;

@Configuration
public class RestClientConfig {

	@Bean
	@LoadBalanced
	@Scope("prototype")
	public RestClient.Builder loadBalancerClient(){
		return RestClient.builder();
	}
	
}
