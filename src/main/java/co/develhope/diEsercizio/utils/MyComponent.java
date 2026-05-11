package co.develhope.diEsercizio.utils;

import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

@Slf4j
@Component
public class MyComponent {
    private String myComponentName;


    public MyComponent() {
        log.info("Costruttore di MyComponent chiamato");
        this.myComponentName = "Fabio Tozzi";
        }

    public String getMyComponentName() {
        log.info("Metodo MyComponent.getMyComponentName() chiamato");
        return myComponentName;
        }
    }
