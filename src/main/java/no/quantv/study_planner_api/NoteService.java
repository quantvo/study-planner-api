package no.quantv.study_planner_api;

import java.util.List;

import org.springframework.stereotype.Service; // Denne annotasjonen forteller Spring Boot: "lag ett objekt av denne klassen og gjør det tilgjengelig for andre klasser som trenger det." Dette kalles "dependency injection" og gjør det enklere å organisere og teste koden.


@Service
public class NoteService {
    private final NoteRepository noteRepository; // Dette er en privat variabel som holder en referanse til NoteRepository-objektet. Den brukes til å få tilgang til databasemetodene for å håndtere notater.
    

    public NoteService(NoteRepository noteRepository) { // Dette er konstruktøren for NoteService-klassen. Den brukes til å initialisere eventuelle nødvendige ressurser eller avhengigheter.
        this.noteRepository = noteRepository;
    }

    public List<Note> getNotes() { // Denne metoden returnerer listen over notater som svar på forespørselen.
        return noteRepository.findAll(); // Bruker NoteRepository til å hente alle notater fra databasen.
    }

    public Note createNote(Note note) { // Denne metoden tar imot et Note-objekt som parameter og legger det til i listen over notater.
        note.setId(null);
        return noteRepository.save(note); // Bruker NoteRepository til å lagre det nye notatet i databasen.
    }

    public Note getNoteById(Long id) { // Denne metoden tar imot en Long-verdi som parameter og returnerer notatet med det spesifikke ID-en.
        return noteRepository.findById(id).orElse(null); // Bruker NoteRepository til å hente notatet med det spesifikke ID-en fra databasen.
    }

    public boolean deleteNoteById(Long id) { // Denne metoden tar imot en Long-verdi som parameter og sletter notatet med det spesifikke ID-en.
        if (!noteRepository.existsById(id)) { // Sjekker om notatet med den spesifikke ID-en finnes i databasen.
            return false; // Returnerer false hvis notatet ikke finnes.
        }
        noteRepository.deleteById(id); // Bruker NoteRepository til å slette notatet med det spesifikke ID-en fra databasen.
        return true; // Returnerer true hvis notatet ble slettet.
    }

    public Note updateNoteById(Long id, Note note) { // Denne metoden tar imot en Long-verdi og et Note-objekt som parametere og oppdaterer notatet med det spesifikke ID-en.
        Note existingNote = noteRepository.findById(id).orElse(null); // Bruker NoteRepository til å hente notatet med det spesifikke ID-en fra databasen. Hvis notatet ikke finnes, returneres null.
        if (existingNote == null) {
            return null; // Returnerer null hvis notatet ikke finnes.
        }
        existingNote.setTitle(note.getTitle()); // Oppdaterer tittelen til det eksisterende notatet med tittelen fra det nye notatet.
        existingNote.setContent(note.getContent()); // Oppdaterer innholdet til det eksisterende notatet med innholdet fra det nye notatet.
        return noteRepository.save(existingNote); // Bruker NoteRepository til å lagre det oppdaterte notatet i databasen.
    }
}

