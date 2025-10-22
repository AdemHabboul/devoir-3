package com.adem.vetement.repos;
import com.adem.vetement.entities.Vetement;
import org.springframework.data.jpa.repository.JpaRepository;

public interface VetementRepository extends JpaRepository<Vetement,
        Long>{
    Vetement findByVetCode(String code);
}