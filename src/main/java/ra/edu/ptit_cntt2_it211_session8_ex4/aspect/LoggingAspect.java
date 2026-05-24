package ra.edu.ptit_cntt2_it211_session8_ex4.aspect;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.*;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class LoggingAspect {

    @AfterThrowing(
            pointcut =
                    "execution(* ra.edu.ptit_cntt2_it211_session8_ex4.service.*.*(..))",
            throwing = "ex"
    )
    public void logException(JoinPoint joinPoint, Exception ex) {
        String className = joinPoint.getTarget().getClass().getSimpleName();
        String methodName = joinPoint.getSignature().getName();
        System.out.println("[SECURITY LOG] " + "Class: " + className + " | Method: " + methodName + " | Error: " + ex.getMessage()
        );
    }
}
