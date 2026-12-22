package vn.medical.labs;
import org.springframework.web.bind.annotation.*;
import org.springframework.http.ResponseEntity;
import io.github.resilience4j.ratelimiter.annotation.RateLimiter;
import java.util.Map;
@RestController
@RequestMapping("/api/v1")
public class AppointmentController {
 private final AppointmentService service;
 public AppointmentController(AppointmentService service) { this.service=service; }
 @PostMapping("/appointments") public ResponseEntity<?> book(@RequestBody AppointmentService.Request r) { return service.book(r); }
 @GetMapping("/appointments/patient/{id}") public ResponseEntity<?> patient(@PathVariable("id") long id) { return service.patient(id); }
 @GetMapping("/doctors/search")
 @RateLimiter(name="searchDoctorLimit", fallbackMethod="limited")
 public ResponseEntity<?> search(@RequestParam("name") String name) { return ResponseEntity.ok(Map.of("name",name)); }
 public ResponseEntity<?> limited(String name, Exception e) { return ResponseEntity.status(429).body(Map.of("message","Too many requests")); }
}
