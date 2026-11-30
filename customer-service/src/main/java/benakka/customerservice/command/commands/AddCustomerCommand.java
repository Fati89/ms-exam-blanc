package benakka.customerservice.command.commands;

import lombok.AllArgsConstructor;
import lombok.Getter;
import org.axonframework.modelling.command.TargetAggregateIdentifier;

@Getter @AllArgsConstructor
public class AddCustomerCommand {
    @TargetAggregateIdentifier
    private String id;
    private String name;
    private String email;
    private String tel;
}
