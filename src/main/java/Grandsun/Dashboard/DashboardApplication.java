package Grandsun.Dashboard;

import groovy.util.logging.Slf4j;
import jakarta.annotation.PostConstruct;
import org.slf4j.LoggerFactory;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableAsync;
import org.springframework.scheduling.annotation.EnableScheduling;

import java.time.LocalDateTime;
import java.util.TimeZone;
import java.util.logging.Logger;

@EnableScheduling
@SpringBootApplication
//@EnableAsync
public class DashboardApplication {
//	private static final
//	public static final Logger log = (Logger) LoggerFactory.getLogger(Slf4j.class);

	@PostConstruct
	public void started() {
		TimeZone.setDefault(TimeZone.getTimeZone("Asia/Seoul"));
		System.out.println("STARTED CURRENT TIME : " + LocalDateTime.now());
	}

	public static void main(String[] args) {
		SpringApplication.run(DashboardApplication.class, args);
	}

}
