package service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import jakarta.transaction.Transactional;
import model.ImprovementArea;
import repository.ImprovementAreaRepository;

@Service
@Transactional
public class ImprovementAreaService {
    
    @Autowired
    private ImprovementAreaRepository improvementAreaRepository;
    
    public ImprovementArea save(ImprovementArea area) {
        return improvementAreaRepository.save(area);
    }
}
