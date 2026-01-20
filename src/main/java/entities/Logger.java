package entities;

import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.aspectj.lang.annotation.Pointcut;

@Aspect
public class Logger {
	
	//business logic method selection
	@Pointcut("execution(String entities.Emp.toString() )")
	public void selectTostring() {}   //empty method - pointcut identifier
	
	@Pointcut("execution(* entities.Emp.*(..) )")
	public void selectAll() {}
	
	//extra task
	@Before("selectTostring()")
	public void logMessage() {
		System.out.println("gets called before business logic method");
	}
	

}
