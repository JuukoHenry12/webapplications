package testingsystems.systems.controllers;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import testingsystems.systems.models.SoftWareEngineers;
import testingsystems.systems.service.SoftwareEngineerService;

import java.util.List;

@RestController
@RequestMapping("/api")
public class SoftwareEngineerController {

    private final  SoftwareEngineerService softwareEngineerService;
    public SoftwareEngineerController(SoftwareEngineerService softwareEngineerService){
        this.softwareEngineerService = softwareEngineerService;

    }

    @GetMapping
    public ResponseEntity<List<SoftWareEngineers>> getAllEngineers(){
       List<SoftWareEngineers> list = softwareEngineerService.getAllEngineers();
       return ResponseEntity.ok(list);
    }

    @GetMapping("/{id}")
    public ResponseEntity<SoftWareEngineers> getEngineerById(@PathVariable Long id){
          SoftWareEngineers engineer = softwareEngineerService.getEngineerById(id);
          return ResponseEntity.ok(engineer);
    }

    @PostMapping("/create")
    public ResponseEntity<SoftWareEngineers> createEngineer(@RequestBody SoftWareEngineers engineer ){
        SoftWareEngineers engineers = softwareEngineerService.createEngineer(engineer);
        return ResponseEntity.ok(engineers);
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<SoftWareEngineers> updateEngineer(
            @PathVariable("id") Long id,
            @RequestBody SoftWareEngineers engineerDetails) {
        SoftWareEngineers updatedEngineer = softwareEngineerService.updateEngineerService(id, engineerDetails);
        return ResponseEntity.ok(updatedEngineer);
    }


    @DeleteMapping("/{id}")
    public ResponseEntity <Void> deleteEngineer(@PathVariable("id") Long id){
        softwareEngineerService.deleteEngineer(id);
        return ResponseEntity.noContent().build();
    }
}
