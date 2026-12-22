package vn.medical.labs;
import org.springframework.web.bind.annotation.*;
import java.util.Map;
@RestController
public class PatientController {
 @GetMapping("/api/v1/patients/{id}") public Map<String,Object> get(@PathVariable("id") long id) { return Map.of("id",id,"name","Sample patient"); }
}
