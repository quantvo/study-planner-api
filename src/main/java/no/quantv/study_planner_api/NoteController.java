package no.quantv.study_planner_api;

import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.PathVariable;

import org.springframework.http.ResponseEntity;
import org.springframework.http.HttpStatus;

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

    private long nextId = 3L;

    List<Note> notes = new ArrayList<>(); // Oppretter en liste for å lagre notater.

    @GetMapping("/notes") // Denne annotasjonen forteller Spring Boot at metoden getNotes() skal håndtere HTTP GET-forespørsler til URL-en "/notes".
    public List<Note> getNotes() { // Denne metoden returnerer listen over notater som svar på forespørselen.
        return notes;
    }
    
    @PostMapping("/notes") // Denne annotasjonen forteller Spring Boot at metoden createNote() skal håndtere HTTP POST-forespørsler til URL-en "/notes".
    public ResponseEntity<Note> createNote(@RequestBody Note note) { // Denne metoden tar imot et Note-objekt som parameter og legger det til i listen over notater.
        if (note.title() == null || note.title().isBlank() || note.content() == null || note.content().isBlank()) { // Sjekker om tittelen eller innholdet til notatet er null.
            return ResponseEntity.badRequest().build(); // Returnerer en HTTP 400 Bad Request hvis tittelen eller innholdet er null.
        }
        Note newNote = new Note(nextId++, note.title(), note.content()); // Oppretter et nytt Note-objekt med en unik ID, tittelen og innholdet fra det mottatte notatet.
        notes.add(newNote); // Legger det nye notatet til i listen over notater.
        return ResponseEntity.status(HttpStatus.CREATED).body(newNote); // Returnerer en HTTP 201 Created-respons med det nye notatet som svar på forespørselen.
    }

    @GetMapping("/notes/{id}") // Denne annotasjonen forteller Spring Boot at metoden getNoteById() skal håndtere HTTP GET-forespørsler til URL-en "/notes/{id}".
    public ResponseEntity<Note> getNoteById(@PathVariable Long id) { // Denne metoden tar imot en Long-verdi som parameter og returnerer notatet med det spesifikke ID-en.
        for (Note note : notes) { // Itererer gjennom listen over notater.
            if (note.id().equals(id)) { // Sjekker om ID-en til notatet matcher den spesifikke ID-en som ble sendt inn.
                return ResponseEntity.ok(note); // Returnerer notatet hvis ID-en matcher.
            }
        }
        return ResponseEntity.notFound().build(); // Returnerer 404 NotFound hvis ingen notat med den spesifikke ID-en ble funnet.
    }

    @DeleteMapping("/notes/{id}") // Denne annotasjonen forteller Spring Boot at metoden deleteNoteById() skal håndtere HTTP DELETE-forespørsler til URL-en "/notes/{id}".
    public String deleteNoteById(@PathVariable Long id) { // Denne metoden tar imot en Long-verdi som parameter og sletter notatet med det spesifikke ID-en.
        notes.removeIf(note -> note.id().equals(id)); // Fjerner notatet fra listen hvis ID-en matcher den spesifikke ID-en som ble sendt inn.
        return "Notatet med ID " + id + " er slettet."; // Returnerer en bekreftelsesmelding om at notatet er slettet.
    }

    @PutMapping("/notes/{id}") // Denne annotasjonen forteller Spring Boot at metoden updateNoteById() skal håndtere HTTP PUT-forespørsler til URL-en "/notes/{id}".
    public ResponseEntity<Note> updateNoteById(@PathVariable Long id, @RequestBody Note note) { // Denne metoden tar imot en Long-verdi og et Note-objekt som parametere og oppdaterer notatet med det spesifikke ID-en.
        for (int i = 0; i < notes.size(); i++) { // Itererer gjennom listen over notater.
            if (notes.get(i).id().equals(id)) { // Sjekker om ID-en til notatet matcher den spesifikke ID-en som ble sendt inn.
                if (note.title() == null || note.title().isBlank() || note.content() == null || note.content().isBlank()) { // Sjekker om tittelen eller innholdet til notatet er null.
                    return ResponseEntity.badRequest().build(); // Returnerer en HTTP 400 Bad Request hvis tittelen eller innholdet er null.
                }
                Note updatedNote = new Note(id, note.title(), note.content()); // Oppretter et nytt Note-objekt med den spesifikke ID-en, tittelen og innholdet fra det mottatte notatet.
                notes.set(i, updatedNote); // Oppdaterer notatet i listen med det nye notatet.
                return ResponseEntity.ok(updatedNote); // Returnerer det oppdaterte notatet som svar på forespørselen.
            }
        }
        return ResponseEntity.notFound().build(); // Returnerer 404 NotFound hvis ingen notat med den spesifikke ID-en ble funnet.
    }
}
