package com.example.demo.config;

import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.reflect.MethodSignature;
import org.springframework.stereotype.Component;

import java.lang.reflect.Method;

@Aspect
@Component
public class TargetDataSourceAspect {
    @Around("@annotation(com.example.demo.config.TargetDataSource) || @within(com.example.demo.config.TargetDataSource)")
    public Object switchDataSource(ProceedingJoinPoint joinPoint) throws Throwable {
        MethodSignature signature = (MethodSignature) joinPoint.getSignature();
        Method method = signature.getMethod();
        TargetDataSource target = method.getAnnotation(TargetDataSource.class);
        if (target == null) {
            target = joinPoint.getTarget().getClass().getAnnotation(TargetDataSource.class);
        }
        if (target != null) {
            DataSourceContextHolder.set(target.value());
        }
        try {
            return joinPoint.proceed();
        } finally {
            DataSourceContextHolder.clear();
        }
    }
}
