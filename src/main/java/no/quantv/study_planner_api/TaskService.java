package no.quantv.study_planner_api;

import java.util.List;

import org.springframework.stereotype.Service;

@Service
public class TaskService {
    private final TaskRepository taskRepository; // Dette er en privat variabel som holder en referanse til TaskRepository-objektet. Den brukes til å få tilgang til databasemetodene for å håndtere oppgaver.
    

    public TaskService(TaskRepository taskRepository) { // Dette er konstruktøren for TaskService-klassen. Den brukes til å initialisere eventuelle nødvendige ressurser eller avhengigheter.
        this.taskRepository = taskRepository;
    }

    public Task createTask(Task task) { // Denne metoden tar imot et Task-objekt som parameter og legger det til i listen over oppgaver.
        if (task.getStatus() == null) { // Sjekker om statusen til oppgaven er null.
            task.setStatus(TaskStatus.TODO); // Setter statusen til oppgaven til TODO hvis den er null. Dette sikrer at alle oppgaver har en gyldig status når de opprettes.
        }
        task.setId(null);
        return taskRepository.save(task); // Bruker TaskRepository til å lagre den nye oppgaven i databasen.
    }

    public Task getTaskById(Long id) { // Denne metoden tar imot en Long-verdi som parameter og returnerer oppgaven med det spesifikke ID-en.
        return taskRepository.findById(id).orElse(null); // Bruker TaskRepository til å hente oppgaven med det spesifikke ID-en fra databasen.
    }

    public boolean deleteTaskById(Long id) { // Denne metoden tar imot en Long-verdi som parameter og sletter oppgaven med det spesifikke ID-en.
        if (!taskRepository.existsById(id)) { // Sjekker om oppgaven med den spesifikke ID-en finnes i databasen.
            return false; // Returnerer false hvis oppgaven ikke finnes.
        }
        taskRepository.deleteById(id); // Bruker TaskRepository til å slette oppgaven med det spesifikke ID-en fra databasen.
        return true; // Returnerer true hvis oppgaven ble slettet.
    }

    public Task updateTaskById(Long id, Task task) { // Denne metoden tar imot en Long-verdi og et Task-objekt som parametere og oppdaterer oppgaven med det spesifikke ID-en.
        Task existingTask = taskRepository.findById(id).orElse(null); // Bruker TaskRepository til å hente oppgaven med det spesifikke ID-en fra databasen. Hvis oppgaven ikke finnes, returneres null.
        if (existingTask == null) {
            return null; // Returnerer null hvis oppgaven ikke finnes.
        }
        existingTask.setTitle(task.getTitle());
        existingTask.setCourseCode(task.getCourseCode());
        existingTask.setDueDate(task.getDueDate());

        if (task.getStatus() != null) {
            existingTask.setStatus(task.getStatus());
        } 
        return taskRepository.save(existingTask); // Bruker TaskRepository til å lagre den oppdaterte oppgaven i databasen.
    }

    public List<Task> getTasks(String courseCode, TaskStatus status) { // Denne metoden tar imot en String-verdi og et TaskStatus-objekt som parametere og returnerer oppgavene med det spesifikke kurskoden og statusen.
        boolean hasCourseCode = courseCode != null && !courseCode.isBlank(); // Sjekker om kurskoden er null eller tom.
        if (hasCourseCode && status != null) {
            return taskRepository.findByCourseCodeAndStatus(courseCode, status); // Bruker TaskRepository til å hente oppgavene med det spesifikke kurskoden og statusen fra databasen.
        } else if (hasCourseCode) {
            return taskRepository.findByCourseCode(courseCode); // Bruker TaskRepository til å hente oppgavene med det spesifikke kurskoden fra databasen.
        } else if (status != null) {
            return taskRepository.findByStatus(status); // Bruker TaskRepository til å hente oppgavene med den spesifikke statusen fra databasen.
        } else {
            return taskRepository.findAll(); // Bruker TaskRepository til å hente alle oppgaver fra databasen.
        }
    }
}
