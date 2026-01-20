package com.college.repositories;


import com.college.entities.PostLike;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PostLikeRepository extends JpaRepository<PostLike, Integer> {
    // בודק אם משתמש כבר עשה לייק לפוסט מסוים
    boolean existsByPostIdAndUsername(Integer postId, String username);

    // מוחק לייק (Unlike)
    void deleteByPostIdAndUsername(Integer postId, String username);

    // סופר כמה לייקים יש לפוסט
    long countByPostId(Integer postId);
}
