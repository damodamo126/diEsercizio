package co.develhope.diEsercizio.services;

import co.develhope.diEsercizio.utils.MyComponent;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Slf4j
@Service
public class MyService {

    private final MyComponent myComponent;

    public MyService(MyComponent myComponent) {
        log.info("Costruttore di MyService chiamato");
        this.myComponent = myComponent;
    }

    public String getName() {
        log.info("Metodo MyService.getName() chiamato");
        return myComponent.getMyComponentName();
    }
}
