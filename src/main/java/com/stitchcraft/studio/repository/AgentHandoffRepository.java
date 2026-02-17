package com.stitchcraft.studio.repository;

import com.stitchcraft.studio.model.AgentHandoff;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface AgentHandoffRepository extends JpaRepository<AgentHandoff, Long> {

    List<AgentHandoff> findByStatus(String status);

    List<AgentHandoff> findByAgentTypeAndStatus(String agentType, String status);
}
