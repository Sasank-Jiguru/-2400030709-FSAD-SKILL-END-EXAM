package com.klef.fsad.exam;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import jakarta.transaction.Transactional;
import java.util.Date;

@Component
public class ClientDemo 
{
    @Autowired
    ServiceRepository repo;

    @Transactional
    public void run() 
    {
        Service s = new Service();
        s.setName("Test Service");
        s.setDate(new Date());
        s.setStatus("Active");
        repo.save(s);

        repo.updateService("Updated Service", "Inactive", 1);
    }
}
