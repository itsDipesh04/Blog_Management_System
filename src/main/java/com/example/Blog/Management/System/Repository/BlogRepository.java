package com.example.Blog.Management.System.Repository;

import com.example.Blog.Management.System.Entity.Blog;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface BlogRepository extends JpaRepository<Blog, Long> {

    Optional<Blog> findByIdAndDeletedIsFalse(Long id);

    // Fixed: Added "By" between "findAll" and "DeletedIsFalse"
    List<Blog> findAllByDeletedIsFalse();

    Boolean existsByTitle(String title);
}