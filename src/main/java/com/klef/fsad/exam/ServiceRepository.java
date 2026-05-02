package com.klef.fsad.exam;

import org.springframework.data.jpa.repository.*;
import org.springframework.data.repository.query.Param;

public interface ServiceRepository extends JpaRepository<Service, Integer> 
{
    @Modifying
    @Query("update Service s set s.name=:name, s.status=:status where s.id=:id")
    void updateService(@Param("name") String name,
                       @Param("status") String status,
                       @Param("id") int id);
}
