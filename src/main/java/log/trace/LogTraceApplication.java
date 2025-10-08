package log.trace;

import lombok.extern.slf4j.Slf4j;
import org.slf4j.MDC;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.web.servlet.ServletContextInitializer;
import org.springframework.context.annotation.Bean;

import java.util.UUID;

@SpringBootApplication
@Slf4j
public class LogTraceApplication {
    public static void main(String[] args) {
        String traceId = UUID.randomUUID().toString();
        MDC.put("traceId", traceId);
        SpringApplication.run(LogTraceApplication.class, args);
        MDC.clear();
    }

    @Bean
    public ServletContextInitializer traceIdInitializer() {
        return servletContext -> {
            String traceId = UUID.randomUUID().toString();
            MDC.put("traceId", traceId);
        };
    }
}
