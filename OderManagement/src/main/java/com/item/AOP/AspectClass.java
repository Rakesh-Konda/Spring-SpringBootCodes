package com.item.AOP;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.After;
import org.aspectj.lang.annotation.AfterReturning;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.aspectj.lang.annotation.Pointcut;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

import com.item.controller.ItemController;

@Aspect
@Component
public class AspectClass {
	
	private static final Logger logger = LoggerFactory.getLogger(ItemController.class);
	
	@Before("execution(* com.item.controller.ItemController.getItemById(..))")
	public void beforeGetById(JoinPoint joinPoint) {
		logger.info("Before the method {}", joinPoint.getSignature().getName());
	}

	@After("execution(* com.item.controller.ItemController.getItemById(..))")
	public void afterGetById(JoinPoint joinPoint) {
		logger.info("After the method {}", joinPoint.getSignature().getName());
	}
	
	@org.aspectj.lang.annotation.AfterThrowing(
			pointcut= "execution (* com.item.service.impl.*.*(..))",
			throwing ="ex"
			)
	public void AfterThrowing(Exception ex) {
		logger.info("Exception occured {}", ex.getMessage());
	}
	
	@Around("execution (* com.item.controller.ItemController.getItemsStartingWithName(..))")
	public void AroungCall(JoinPoint joinPoint) {
		logger.info("Before the method {}", joinPoint.getSignature().getName());
		logger.info("After the method {}", joinPoint.getSignature().getName());
	}
}
