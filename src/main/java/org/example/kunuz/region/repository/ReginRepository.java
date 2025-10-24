package org.example.kunuz.region.repository;

import org.example.kunuz.region.entity.RegionEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ReginRepository extends JpaRepository<RegionEntity,Integer> {

    boolean existByRegionKey(String key);
}
