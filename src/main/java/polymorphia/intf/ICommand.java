package polymorphia.intf;

public interface ICommand {
    boolean execute();
    ICharacter getCharacter();
    CommandType getType();
    String optionString();
    default String uiLabel() {
        return getType().toString() + ": " + optionString();
    }
}
