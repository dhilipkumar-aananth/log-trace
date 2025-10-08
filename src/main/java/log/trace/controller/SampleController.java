package log.trace.controller;

import log.trace.dto.UserInfo;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class SampleController {

    @GetMapping("/info")
    public UserInfo getUserInfo() {
        return new UserInfo("Dhilip Kumar", "Velachery", "Backend Developer");
    }
}
