package polymorphia.intf;

import java.util.List;

public interface IStrategy {
    ICommand selectAction(ICharacter character, IRoom room);
    default ICommand selectAction(ICharacter character, IRoom room, List<ICommand> possibleCommands) {
        return selectAction(character, room);
    };
    default boolean isFighter() { return false; }
    default boolean isSeeker() { return false; };
    default boolean isGuard() { return false; };
    default boolean isCoward() { return false; };
    default boolean isGlutton() { return false; };
}
