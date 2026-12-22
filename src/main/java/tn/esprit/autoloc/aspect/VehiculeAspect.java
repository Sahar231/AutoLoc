package tn.esprit.autoloc.aspect;

import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.After;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.stereotype.Component;

@Aspect
@Component
@Slf4j
public class VehiculeAspect {

    @After("execution(* tn.esprit.autoloc.service.VehiculeServiceImpl.*(..))")
    public void logMethodEntry(JoinPoint joinPoint) {
        log.info("Method {} has completed", joinPoint.getSignature().getName());
    }

    @Around("execution(* tn.esprit.autoloc.service.VehiculeServiceImpl.findAll(..))")
    public Object profileVehicleListing(ProceedingJoinPoint joinPoint) throws Throwable {
        long start = System.currentTimeMillis();
        try {
            return joinPoint.proceed();
        } finally {
            long elapsedTime = System.currentTimeMillis() - start;
            log.info("Method {} execution time: {} milliseconds",
                    joinPoint.getSignature().getName(), elapsedTime);
        }
    }
}
