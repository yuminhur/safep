package com.dksys.sps.repository;

import com.dksys.sps.model.Proposal;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ProposalRepository extends JpaRepository<Proposal, Long> {

    List<Proposal> findById(String id);

//    public List<Proposal> findByName(String name);

//    public List<Proposal> findByNameLike(String keyword);

}
