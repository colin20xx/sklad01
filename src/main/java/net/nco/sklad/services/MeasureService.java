package net.nco.sklad.services;

import net.nco.sklad.entity.MeasurementUnit;
import net.nco.sklad.repository.MeasureRepository;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class MeasureService {
    private final MeasureRepository measureRepository;

    public MeasureService(MeasureRepository measureRepo) {
        this.measureRepository = measureRepo;
    }

    public void save(MeasurementUnit measurementUnit) {
        measureRepository.save(measurementUnit);
    }

    public List<MeasurementUnit> getMeasurementUnits(String sort, Sort.Direction direction) {
        return measureRepository.findAll(Sort.by(direction, sort));
    }

    public void delete(int id) {
        measureRepository.deleteById(id);
    }


}
