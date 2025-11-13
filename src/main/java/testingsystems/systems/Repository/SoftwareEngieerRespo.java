package testingsystems.systems.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import testingsystems.systems.models.SoftWareEngineers;

@Repository
public interface SoftwareEngieerRespo extends JpaRepository<SoftWareEngineers, Long> {
    
}
