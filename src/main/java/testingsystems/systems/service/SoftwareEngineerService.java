package testingsystems.systems.service;

import java.util.List;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.PathVariable;

import jakarta.transaction.Transactional;
import testingsystems.systems.Repository.SoftwareEngieerRespo;
import testingsystems.systems.models.SoftWareEngineers;

@Service
@Transactional
public class SoftwareEngineerService {

    private final SoftwareEngieerRespo softwareEngieerRespo;

    public SoftwareEngineerService(SoftwareEngieerRespo softwareEngieerRespo){
        this.softwareEngieerRespo = softwareEngieerRespo;
    }
    
    public List<SoftWareEngineers> getAllEngineers() {
        return  softwareEngieerRespo.findAll();
    }

    public SoftWareEngineers createEngineer(SoftWareEngineers engineer){
       
        return softwareEngieerRespo.save(engineer);
    }


    public SoftWareEngineers getEngineerById(Long id) {
        return softwareEngieerRespo.findById(id).orElseThrow(() -> new RuntimeException("Engineer not found"));
    }

    public void deleteEngineer(Long id) {
        softwareEngieerRespo.deleteById(id);
    }

   public SoftWareEngineers updateEngineerService( Long id, SoftWareEngineers engineerDetails) {
    SoftWareEngineers engineer = softwareEngieerRespo.findById(id)
        .orElseThrow(() -> new RuntimeException("Engineer not found"));

    engineer.setName(engineerDetails.getName());
    engineer.setTechStack(engineerDetails.getTechStack());

    return softwareEngieerRespo.save(engineer);
}


}
