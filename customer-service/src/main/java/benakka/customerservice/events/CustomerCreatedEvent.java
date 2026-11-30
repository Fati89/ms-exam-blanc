package benakka.customerservice.events;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter @AllArgsConstructor
public class CustomerCreatedEvent {
    private String id;
    private String name;
    private String email;
    private String tel;
}
