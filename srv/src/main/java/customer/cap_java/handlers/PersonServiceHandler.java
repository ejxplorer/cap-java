package customer.cap_java.handlers;

import java.util.UUID;

import org.springframework.stereotype.Component;

import com.sap.cds.services.cds.CdsCreateEventContext;
import com.sap.cds.services.cds.CdsDeleteEventContext;
import com.sap.cds.services.cds.CdsUpdateEventContext;
import com.sap.cds.services.handler.EventHandler;
import com.sap.cds.services.handler.annotations.Before;
import com.sap.cds.services.handler.annotations.ServiceName;

@Component
@ServiceName("PersonService")
public class PersonServiceHandler implements EventHandler{

    // CREATE - PersonDetail
    @Before(entity = "PersonService.PersonDetail")
    public void beforeCreatePersonDetail(CdsCreateEventContext context) {
        context.getCqn().entries().forEach(data -> {
            if (data.get("ID") == null) {
                String id = UUID.randomUUID().toString();
                data.put("ID", id);
            }
            System.out.println("Creating PersonDetail: " + data.get("name"));
        });
    }

    // UPDATE - Person
    @Before(entity = "PersonService.Person")
    public void beforeUpdatePerson(CdsUpdateEventContext context) {
        System.out.println("Updating Person");
    }

    // DELETE - Person
    @Before(entity = "PersonService.Person")
    public void beforeDeletePerson(CdsDeleteEventContext context) {
        System.out.println("Deleting Person");
    }

}
