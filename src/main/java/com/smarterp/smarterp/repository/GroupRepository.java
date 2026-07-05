package com.smarterp.smarterp.repository;

import com.smarterp.smarterp.entity.GroupMaster;
import org.springframework.data.jpa.repository.JpaRepository;

public interface GroupRepository extends JpaRepository<GroupMaster, Long> {
}