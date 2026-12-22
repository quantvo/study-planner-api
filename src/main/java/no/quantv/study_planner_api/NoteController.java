package no.quantv.study_planner_api;

import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;

import java.util.ArrayList;
import java.util.List;

import org.springframework.web.bind.annotation.RequestBody;

@RestController // Denne annotasjonen forteller Spring Boot at denne klassen er en REST-kontroller som håndterer HTTP-forespørsler. 

public class NoteController {

    public NoteController() { // Dette er konstruktøren for NoteController-klassen. Den brukes til å initialisere eventuelle nødvendige ressurser eller avhengigheter.
        notes.add(new Note(1L, "Første notat", "Lærer meg Spring Boot REST API"));
        notes.add(new Note(2L, "Handleliste", "Kaffe og brød"));
    }
    
    @GetMapping("/ping") // Denne annotasjonen forteller Spring Boot at metoden getNote() skal håndtere HTTP GET-forespørsler til URL-en "/ping".
    public String getNote() { // Denne metoden returnerer en enkel tekststreng som svar på forespørselen.
        return "Hei, API-et fungerer!";
    }

    List<Note> notes = new ArrayList<>(); // Oppretter en liste for å lagre notater.

    @GetMapping("/notes") // Denne annotasjonen forteller Spring Boot at metoden getNotes() skal håndtere HTTP GET-forespørsler til URL-en "/notes".
    public List<Note> getNotes() { // Denne metoden returnerer listen over notater som svar på forespørselen.
        return notes;
    }
    
    @PostMapping("/notes") // Denne annotasjonen forteller Spring Boot at metoden createNote() skal håndtere HTTP POST-forespørsler til URL-en "/notes".
    public Note createNote(@RequestBody Note note) { // Denne metoden tar imot et Note-objekt som parameter og legger det til i listen over notater.
        notes.add(note); // Legger til det nye notatet i listen.
        return note; // Returnerer det nylig opprettede notatet som svar på forespørselen.
    }
}
