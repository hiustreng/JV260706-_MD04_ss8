package vn.medical.labs;
import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import io.github.resilience4j.retry.annotation.Retry;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import org.springframework.http.ResponseEntity;
import java.util.Map;
@Service
public class AppointmentService {
 private final RestTemplate http = new RestTemplate();
 @Value("${doctor.url}") private String doctor;
 @Value("${patient.url}") private String patient;
 public record Request(String patientName, Long doctorId, String reason) {}
 @CircuitBreaker(name="doctorServiceCB", fallbackMethod="doctorFallback")
 public ResponseEntity<?> book(Request r) {
  http.getForObject(doctor+"/api/v1/doctors/"+r.doctorId(),Map.class);
  return ResponseEntity.ok(Map.of("message","Appointment created","patient",r.patientName()));
 }
 public ResponseEntity<?> doctorFallback(Request r, Exception e) {
  return ResponseEntity.status(503).body(Map.of("message","Doctor service unavailable"));
 }
 @Retry(name="patientRetry", fallbackMethod="patientFallback")
 public ResponseEntity<?> patient(long id) {
  return ResponseEntity.ok(http.getForObject(patient+"/api/v1/patients/"+id,Map.class));
 }
 public ResponseEntity<?> patientFallback(long id, Exception e) {
  return ResponseEntity.status(503).body(Map.of("message","Patient service unavailable"));
 }
}
