package repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import enums.LeadershipPath;
import model.LeadershipPathConfig;
import model.User;

@Repository
public interface LeadershipPathConfigRepository extends JpaRepository<LeadershipPathConfig, LeadershipPath> {
    
    
    List<LeadershipPathConfig> findAll();

}