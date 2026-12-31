package no.quantv.study_planner_api;

import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.PathVariable;

import org.springframework.http.ResponseEntity;
import org.springframework.http.HttpStatus;

import java.util.List;

import org.springframework.web.bind.annotation.RequestBody;

@RestController // Denne annotasjonen forteller Spring Boot at denne klassen er en REST-kontroller som håndterer HTTP-forespørsler. 

public class NoteController {
    private final NoteService noteService; // Dette er en privat variabel som holder en referanse til NoteService-objektet. Den brukes til å få tilgang til tjenestemetodene for å håndtere notater.

    public NoteController(NoteService noteService) { // Dette er konstruktøren for NoteController-klassen. Den brukes til å initialisere eventuelle nødvendige ressurser eller avhengigheter.
        this.noteService = noteService; // Setter noteService-variabelen til det mottatte NoteService-objektet.
    }
    
    @GetMapping("/ping") // Denne annotasjonen forteller Spring Boot at metoden getNote() skal håndtere HTTP GET-forespørsler til URL-en "/ping".
    public String getNote() { // Denne metoden returnerer en enkel tekststreng som svar på forespørselen.
        return "Hei, API-et fungerer!";
    }


    @GetMapping("/notes") // Denne annotasjonen forteller Spring Boot at metoden getNotes() skal håndtere HTTP GET-forespørsler til URL-en "/notes".
    public List<Note> getNotes() { // Denne metoden returnerer listen over notater som svar på forespørselen.
        return noteService.getNotes();
    }
    
    @PostMapping("/notes") // Denne annotasjonen forteller Spring Boot at metoden createNote() skal håndtere HTTP POST-forespørsler til URL-en "/notes".
    public ResponseEntity<Note> createNote(@RequestBody Note note) { // Denne metoden tar imot et Note-objekt som parameter og legger det til i listen over notater.
        if (isInvalid(note)) { // Sjekker om tittelen eller innholdet til notatet er null.
            return ResponseEntity.badRequest().build(); // Returnerer en HTTP 400 Bad Request hvis tittelen eller innholdet er null.
        }
        Note newNote = noteService.createNote(note); // Bruker NoteService til å opprette det nye notatet.
        return ResponseEntity.status(HttpStatus.CREATED).body(newNote); // Returnerer en HTTP 201 Created-respons med det nye notatet som svar på forespørselen.
    }

    @GetMapping("/notes/{id}") // Denne annotasjonen forteller Spring Boot at metoden getNoteById() skal håndtere HTTP GET-forespørsler til URL-en "/notes/{id}".
    public ResponseEntity<Note> getNoteById(@PathVariable Long id) { // Denne metoden tar imot en Long-verdi som parameter og returnerer notatet med det spesifikke ID-en.
        Note note = noteService.getNoteById(id); // Bruker NoteService til å hente notatet med det spesifikke ID-en.
        if (note != null) {
            return ResponseEntity.ok(note); // Returnerer notatet hvis ID-en matcher.
        }
        return ResponseEntity.notFound().build(); // Returnerer 404 NotFound hvis ingen notat med den spesifikke ID-en ble funnet.
    }

    @DeleteMapping("/notes/{id}") // Denne annotasjonen forteller Spring Boot at metoden deleteNoteById() skal håndtere HTTP DELETE-forespørsler til URL-en "/notes/{id}".
    public ResponseEntity<Void> deleteNoteById(@PathVariable Long id) { // Denne metoden tar imot en Long-verdi som parameter og sletter notatet med det spesifikke ID-en.
        boolean deleted = noteService.deleteNoteById(id); // Bruker NoteService til å slette notatet med det spesifikke ID-en.
        if (deleted) {
            return ResponseEntity.noContent().build(); // Returnerer en HTTP 204 No Content-respons hvis notatet er slettet.
        }
        return ResponseEntity.notFound().build(); // Returnerer 404 NotFound hvis ingen notat med den spesifikke ID-en ble funnet.
    }

    @PutMapping("/notes/{id}") // Denne annotasjonen forteller Spring Boot at metoden updateNoteById() skal håndtere HTTP PUT-forespørsler til URL-en "/notes/{id}".
    public ResponseEntity<Note> updateNoteById(@PathVariable Long id, @RequestBody Note note) { // Denne metoden tar imot en Long-verdi og et Note-objekt som parametere og oppdaterer notatet med det spesifikke ID-en.
        if (isInvalid(note)) { // Sjekker om tittelen eller innholdet til notatet er null.
            return ResponseEntity.badRequest().build(); // Returnerer en HTTP 400 Bad Request hvis tittelen eller innholdet er null.
        }
        Note updatedNote = noteService.updateNoteById(id, note); // Bruker NoteService til å oppdatere notatet med det spesifikke ID-en.
        if (updatedNote != null) {
            return ResponseEntity.ok(updatedNote); // Returnerer det oppdaterte notatet hvis ID-en matcher.
        }
        return ResponseEntity.notFound().build(); // Returnerer 404 NotFound hvis ingen notat med den spesifikke ID-en ble funnet.
    }

    private boolean isInvalid(Note note) { // Denne hjelpemetoden tar imot et Note-objekt som parameter og sjekker om det er ugyldig.
        return note == null || note.getTitle() == null || note.getTitle().isBlank() || note.getContent() == null || note.getContent().isBlank(); // Returnerer true hvis tittelen eller innholdet til notatet er null, ellers false.
    }
}
