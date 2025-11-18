package com.Campmate.DYCampmate.repository;

import com.Campmate.DYCampmate.entity.CommunityEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface CommunityRepo extends JpaRepository<CommunityEntity, Long> {
    List<CommunityEntity> findAllByOrderByIdDesc();
}