package com.stitchcraft.studio.repository;

import com.stitchcraft.studio.model.AgentLog;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface AgentLogRepository extends JpaRepository<AgentLog, Long> {

    List<AgentLog> findByAgentType(String agentType);

    List<AgentLog> findByStatus(String status);

    List<AgentLog> findByAgentTypeAndStatus(String agentType, String status);
}
