package tn.esprit.eyabendahmen4cce2.Aspect;

import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.*;
import org.springframework.stereotype.Component;

import java.lang.reflect.Array;
import java.util.Arrays;

@Slf4j
@Aspect
@Component
public class LoggingAspect {

    @Pointcut("execution(* tn.esprit.eyabendahmen4cce2..*Services.*(..))")
        public void coucheService(){

    }


    @Before("coucheService()")
        public void  logEntree(JoinPoint joinPoint){
        log.info(">> Appel de {} () avec argument = {}",
                joinPoint.getSignature().getName(),
                Arrays.toString(joinPoint.getArgs()));
    }
    @After("coucheService()")
    public void  logSortie(JoinPoint joinPoint) {
        log.info("<< Fin de l'exécution {} () avec argument = {}",
                joinPoint.getSignature().getName(),
                Arrays.toString(joinPoint.getArgs()));
    }

}
