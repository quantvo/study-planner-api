package no.quantv.study_planner_api;

import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.GetMapping;

@RestController // Denne annotasjonen forteller Spring Boot at denne klassen er en REST-kontroller som håndterer HTTP-forespørsler. 

public class NoteController {
    
    @GetMapping("/ping") // Denne annotasjonen forteller Spring Boot at metoden getNote() skal håndtere HTTP GET-forespørsler til URL-en "/ping".
    public String getNote() { // Denne metoden returnerer en enkel tekststreng som svar på forespørselen.
        return "Hei, API-et fungerer!";
    }
}
