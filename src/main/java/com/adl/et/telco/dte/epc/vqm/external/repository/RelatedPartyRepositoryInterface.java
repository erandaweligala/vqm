package com.adl.et.telco.dte.epc.vqm.external.repository;

import com.adl.et.telco.dte.epc.vqm.domain.entities.dto.Roles;
import org.springframework.boot.autoconfigure.domain.EntityScan;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;
import org.springframework.stereotype.Repository;
import java.util.List;

@EntityScan
@EnableJpaRepositories
@Repository
public interface RelatedPartyRepositoryInterface extends JpaRepository<Roles, String> {
    List<Roles> findAllBy();
}
