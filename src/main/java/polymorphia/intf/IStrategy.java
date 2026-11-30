package polymorphia.intf;

import java.util.ArrayList;
import java.util.List;

public interface IStrategy {
    CommandIntent selectAction(CharacterInfo character, RoomInfo room);

    default CommandIntent selectAction(CharacterInfo character, RoomInfo room, List<CommandIntent> possibleCommands) {
        return selectAction(character, room);
    }

    ;

    default boolean isFighter() {
        return false;
    }

    default boolean isSeeker() {
        return false;
    }

    ;

    default boolean isGuard() {
        return false;
    }

    ;

    default boolean isCoward() {
        return false;
    }

    ;

    default boolean isGlutton() {
        return false;
    }

    ;

    default boolean isCreature() {
        return false;
    }

    default List<CommandIntent> getPossibleAdventurerCommands(RoomInfo room) {
        List<CommandIntent> possibleChoices = new ArrayList<>();
        possibleChoices.add(CommandIntent.createSleepChoice());

        for (CharacterInfo creature : room.creatures()) {
            possibleChoices.add(CommandIntent.createFightChoice(creature));
        }

        for (CharacterInfo creature : room.creatures()) {
            possibleChoices.add(CommandIntent.createFightToDeathChoice(creature));
        }

        for (ArtifactInfo artifact : room.artifacts()) {
            possibleChoices.add(CommandIntent.createTakeChoice(artifact));
        }

        for (String neighboringRoomName : room.neighbors()) {
            possibleChoices.add(CommandIntent.createMoveChoice(neighboringRoomName));
        }
        return possibleChoices;
    }
}

