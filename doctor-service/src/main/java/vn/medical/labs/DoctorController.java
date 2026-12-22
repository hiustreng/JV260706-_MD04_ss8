package vn.medical.labs;
import org.springframework.web.bind.annotation.*;
import java.util.Map;
@RestController
public class DoctorController {
 @GetMapping("/api/v1/doctors/{id}") public Map<String,Object> get(@PathVariable("id") long id) { return Map.of("id",id,"name","Dr. Huong"); }
}
