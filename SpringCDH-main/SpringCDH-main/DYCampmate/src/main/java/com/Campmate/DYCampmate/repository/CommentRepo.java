package com.Campmate.DYCampmate.repository;

import com.Campmate.DYCampmate.entity.CommentEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CommentRepo extends JpaRepository<CommentEntity, Long> {
}