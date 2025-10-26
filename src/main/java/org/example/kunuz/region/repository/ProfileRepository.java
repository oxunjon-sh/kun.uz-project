package org.example.kunuz.region.repository;

import jakarta.transaction.Transactional;
import org.example.kunuz.region.entity.ProfileEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

@Repository
public interface ProfileRepository extends JpaRepository<ProfileEntity,Long> {

    @Transactional
    @Modifying
    @Query("update ProfileEntity set status =? where username =?2")
    void setStatusByUsername(String username,String status);
}
