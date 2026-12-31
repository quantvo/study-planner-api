package no.quantv.study_planner_api;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;

import java.util.List;


@RestController
public class TaskController {
    private final TaskService taskService; // Dette er en privat variabel som holder en referanse til TaskService-objektet. Den brukes til å få tilgang til tjenestemetodene for å håndtere oppgaver.

    public TaskController(TaskService taskService) { // Dette er konstruktøren for TaskController-klassen. Den brukes til å initialisere eventuelle nødvendige ressurser eller avhengigheter.
        this.taskService = taskService; // Setter taskService-variabelen til det mottatte TaskService-objektet.
    }

    @GetMapping("/tasks") // Denne annotasjonen forteller Spring Boot at metoden getTasks() skal håndtere HTTP GET-forespørsler til URL-en "/tasks".
    public List<Task> getTasks(@RequestParam(required = false) String course, @RequestParam(required = false) TaskStatus status) {
        return taskService.getTasks(course, status);
    }

    @PostMapping("/tasks") // Denne annotasjonen forteller Spring Boot at metoden createTask() skal håndtere HTTP POST-forespørsler til URL-en "/tasks".
    public ResponseEntity<Task> createTask(@Valid @RequestBody Task task) { // Denne metoden tar imot et Task-objekt som parameter og legger det til i listen over oppgaver.
        Task newTask = taskService.createTask(task); // Bruker TaskService til å opprette den nye oppgaven.
        return ResponseEntity.status(HttpStatus.CREATED).body(newTask); // Returnerer en HTTP 201 Created-respons med den nye oppgaven som svar på forespørselen.
    }

    @GetMapping("/tasks/{id}") // Denne annotasjonen forteller Spring Boot at metoden getTaskById() skal håndtere HTTP GET-forespørsler til URL-en "/tasks/{id}".
    public ResponseEntity<Task> getTaskById(@PathVariable Long id) { // Denne metoden tar imot en Long-verdi som parameter og returnerer oppgaven med det spesifikke ID-en.
        Task task = taskService.getTaskById(id); // Bruker TaskService til å hente oppgaven med det spesifikke ID-en.
        if (task != null) {
            return ResponseEntity.ok(task); // Returnerer oppgaven hvis ID-en matcher.
        }
        return ResponseEntity.notFound().build(); // Returnerer 404 NotFound hvis ingen notat med den spesifikke ID-en ble funnet.
    }

    @DeleteMapping("/tasks/{id}") // Denne annotasjonen forteller Spring Boot at metoden deleteTaskById() skal håndtere HTTP DELETE-forespørsler til URL-en "/tasks/{id}".
    public ResponseEntity<Void> deleteTaskById(@PathVariable Long id) { // Denne metoden tar imot en Long-verdi som parameter og sletter oppgaven med det spesifikke ID-en.
        boolean deleted = taskService.deleteTaskById(id); // Bruker TaskService til å slette oppgaven med det spesifikke ID-en.
        if (deleted) {
            return ResponseEntity.noContent().build(); // Returnerer en HTTP 204 No Content-respons hvis oppgaven er slettet.
        }
        return ResponseEntity.notFound().build(); // Returnerer 404 NotFound hvis ingen oppgave med den spesifikke ID-en ble funnet.
    }

    @PutMapping("/tasks/{id}") // Denne annotasjonen forteller Spring Boot at metoden updateTaskById() skal håndtere HTTP PUT-forespørsler til URL-en "/tasks/{id}".
    public ResponseEntity<Task> updateTaskById(@PathVariable Long id, @Valid @RequestBody Task task) { // Denne metoden tar imot en Long-verdi og et Task-objekt som parametere og oppdaterer oppgaven med det spesifikke ID-en.
        Task updatedTask = taskService.updateTaskById(id, task); // Bruker TaskService til å oppdatere oppgaven med det spesifikke ID-en.
        if (updatedTask != null) {
            return ResponseEntity.ok(updatedTask); // Returnerer det oppdaterte oppgaven hvis ID-en matcher.
        }
        return ResponseEntity.notFound().build(); // Returnerer 404 NotFound hvis ingen oppgave med den spesifikke ID-en ble funnet.
    }  
}
