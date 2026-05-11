package co.develhope.diEsercizio.controllers;

import co.develhope.diEsercizio.services.MyService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@Slf4j
@RestController
public class MyController {

    private MyService myService;

    public MyController(MyService myService) {
        log.info("Costruttore di MyController chiamato");
        this.myService = myService;
    }

    @GetMapping("/getName")
    public String get() {
        log.info("Endpoint /getName del Controller chiamato");
        return myService.getName();
    }

    @GetMapping("/")
    public String welcome() {
        log.info("Endpoint default / del Controller chiamato");
        return "Welcome";
    }

}
