package co.devskills.springbootboilerplate;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class PingController {

    @GetMapping(value = "/ping")
    @ResponseStatus(HttpStatus.OK)
    public String healthCheck(){
        return "Välkommen till min Java-app! Testa att gå till /ping eller /hello";
    }

    @GetMapping(value = "/trainee-info")
    public Trainee getInfo() {
    return new Trainee("Mohamed", "Redo för nästa steg!");
}
}
