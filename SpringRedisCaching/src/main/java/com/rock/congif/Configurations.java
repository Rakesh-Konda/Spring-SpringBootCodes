package com.rock.congif;

import java.time.Duration;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.redis.cache.RedisCacheConfiguration;
import org.springframework.data.redis.cache.RedisCacheManager;
import org.springframework.data.redis.connection.RedisConnectionFactory;
import org.springframework.data.redis.serializer.GenericJacksonJsonRedisSerializer;
import org.springframework.data.redis.serializer.RedisSerializationContext;
import org.springframework.data.redis.serializer.StringRedisSerializer;

import tools.jackson.databind.jsontype.BasicPolymorphicTypeValidator;

@Configuration
public class Configurations {
	
	@Bean
	public RedisCacheManager cacheManager(RedisConnectionFactory connectionFactory) {
		
		StringRedisSerializer keySerializer = new StringRedisSerializer();
		
		//selecting on which classes serializable has to be happen
		BasicPolymorphicTypeValidator validator = BasicPolymorphicTypeValidator.builder()
			.allowIfSubType("com.rock")
			.build();
		
		//Serializes Java objects to JSON and deserializes JSON back to Java objects
		GenericJacksonJsonRedisSerializer valueSerializer = GenericJacksonJsonRedisSerializer
																	.builder()
																	.enableDefaultTyping(validator)
																	.build();
		
		//Telling how key and values should be store in Redis cache
		RedisCacheConfiguration cacheConfiguration = RedisCacheConfiguration.defaultCacheConfig()
			.serializeKeysWith(RedisSerializationContext.SerializationPair.fromSerializer(keySerializer))
			.serializeValuesWith(RedisSerializationContext.SerializationPair.fromSerializer(valueSerializer))
			.entryTtl(Duration.ofMinutes(30)) //TimeToLive for cache in Redis
			.disableCachingNullValues(); //If data is not there in DB we get NullpointerException,in such cases we don't store that in cache
		
		return RedisCacheManager.builder(connectionFactory)
				.cacheDefaults(cacheConfiguration)
				.build();
	}

}