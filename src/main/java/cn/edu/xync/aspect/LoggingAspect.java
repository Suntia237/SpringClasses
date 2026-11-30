package cn.edu.xync.aspect;

import org.aspectj.lang.annotation.After;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.aspectj.lang.annotation.Pointcut;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class LoggingAspect {
    @Pointcut("execution(* cn.edu.xync.mapper.OrderMapperImpl.*(..))")
    private void pointCut() {
    }

    @Pointcut("execution(* cn.edu.xync.mapper.OrderMapperImpl.add(..))")
    private void pointCut2() {
    }

    @Before("pointCut()")
    public void logBefore() {
        System.out.println("the name of method: ");
        System.out.println("the parameter: ");
    }

    @After("pointCut()")
    public void logAfter() {
        System.out.println("the name of method: ");
    }
}
