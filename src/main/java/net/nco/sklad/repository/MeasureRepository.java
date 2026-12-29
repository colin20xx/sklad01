package net.nco.sklad.repository;

import net.nco.sklad.entity.MeasurementUnit;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface MeasureRepository extends JpaRepository<MeasurementUnit, Integer> {

}
