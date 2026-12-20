package kg.edu.alatoo.airportreservation.repository;

import kg.edu.alatoo.airportreservation.model.ServiceOption;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ServiceOptionRepository extends JpaRepository<ServiceOption, Long> {
}
