package com.vishnu.bank.aspect;

import org.springframework.stereotype.Component;

@Aspect
@Component
public class LoggingAspect {


    @Pointcut("execution(* com.example.service.*.*(..))")
    public void allServiceMethods() {}

    @Before("allServiceMethods()")
    public void logExecution(JoinPoint joinPoint) {
        System.out.println("1. Executing service method: " + joinPoint.getSignature().getName());
    }


    @Pointcut("within(com.example.service..*)")
    public void servicePackageMethods() {}

    @Before("servicePackageMethods()")
    public void logWithin(JoinPoint joinPoint) {
        System.out.println("2. Method inside service package invoked: " + joinPoint.getSignature().getName());
    }


    @Pointcut("@within(org.springframework.stereotype.Service)")
    public void serviceAnnotatedClasses() {}

    @Before("serviceAnnotatedClasses()")
    public void logAtWithin(JoinPoint joinPoint) {
        System.out.println("3. Class annotated with @Service executed: " + joinPoint.getSignature().getName());
    }


    @Pointcut("target(com.example.service.BankService)")
    public void bankServiceOnly() {}

    @Before("bankServiceOnly()")
    public void logTarget(JoinPoint joinPoint) {
        System.out.println("4. Target object is BankService: " + joinPoint.getSignature().getName());
    }


    @Pointcut("@annotation(com.example.annotation.TrackExecution)")
    public void trackedMethods() {}

    @Before("trackedMethods()")
    public void logAnnotation(JoinPoint joinPoint) {
        System.out.println("5. Tracked method executed: " + joinPoint.getSignature().getName());
    }
}
