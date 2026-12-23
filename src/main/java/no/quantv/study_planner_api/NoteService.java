package no.quantv.study_planner_api;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service; // Denne annotasjonen forteller Spring Boot: "lag ett objekt av denne klassen og gjør det tilgjengelig for andre klasser som trenger det." Dette kalles "dependency injection" og gjør det enklere å organisere og teste koden.


@Service
public class NoteService {
    private long nextId = 3L;
    private final List<Note> notes = new ArrayList<>(); // Oppretter en liste for å lagre notater. Private final betyr at listen ikke kan endres fra andre klasser, og at den ikke kan tildeles en ny liste etter at den er initialisert.

    public NoteService() { // Dette er konstruktøren for NoteService-klassen. Den brukes til å initialisere eventuelle nødvendige ressurser eller avhengigheter.
        notes.add(new Note(1L, "Første notat", "Lærer meg Spring Boot REST API"));
        notes.add(new Note(2L, "Handleliste", "Kaffe og brød"));
    }

    public List<Note> getNotes() { // Denne metoden returnerer listen over notater som svar på forespørselen.
        return notes;
    }

    public Note createNote(Note note) { // Denne metoden tar imot et Note-objekt som parameter og legger det til i listen over notater.
        Note newNote = new Note(nextId++, note.title(), note.content()); // Oppretter et nytt Note-objekt med en unik ID, tittelen og innholdet fra det mottatte notatet.
        notes.add(newNote); // Legger det nye notatet til i listen over notater.
        return newNote; // Returnerer det nye notatet som svar på forespørselen.
    }

    public Note getNoteById(Long id) { // Denne metoden tar imot en Long-verdi som parameter og returnerer notatet med det spesifikke ID-en.
        for (Note note : notes) { // Itererer gjennom listen over notater.
            if (note.id().equals(id)) { // Sjekker om ID-en til notatet matcher den spesifikke ID-en som ble sendt inn.
                return note; // Returnerer notatet hvis ID-en matcher.
            }
        }
        return null; // Returnerer null hvis ingen notat med den spesifikke ID-en ble funnet. I NoteController-klassen håndteres dette ved å returnere en 404 NotFound-respons.
    }

    public boolean deleteNoteById(Long id) { // Denne metoden tar imot en Long-verdi som parameter og sletter notatet med det spesifikke ID-en.
        return notes.removeIf(note -> note.id().equals(id)); // Fjerner notatet fra listen hvis ID-en matcher den spesifikke ID-en som ble sendt inn.
    }

    public Note updateNoteById(Long id, Note note) { // Denne metoden tar imot en Long-verdi og et Note-objekt som parametere og oppdaterer notatet med det spesifikke ID-en.
        for (int i = 0; i < notes.size(); i++) { // Itererer gjennom listen over notater.
            if (notes.get(i).id().equals(id)) { // Sjekker om ID-en til notatet matcher den spesifikke ID-en som ble sendt inn.
                Note updatedNote = new Note(id, note.title(), note.content()); // Oppretter et nytt Note-objekt med den spesifikke ID-en, tittelen og innholdet fra det mottatte notatet.
                notes.set(i, updatedNote); // Oppdaterer notatet i listen med det nye notatet.
                return updatedNote; // Returnerer det oppdaterte notatet som svar på forespørselen.
            }
        }
        return null; // Returnerer null hvis ingen notat med den spesifikke ID-en ble funnet. I NoteController-klassen håndteres dette ved å returnere en 404 NotFound-respons.
    }
}
