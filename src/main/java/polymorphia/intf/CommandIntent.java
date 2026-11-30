package polymorphia.intf;

public record CommandIntent(CommandType type, CharacterInfo foe, String destination, ArtifactInfo artifact) {
    public static CommandIntent createSleepChoice() {
        return new CommandIntent(CommandType.SLEEP, null, null, null);
    }

    public static CommandIntent createFightChoice(CharacterInfo creature) {
        return new CommandIntent(CommandType.FIGHT, creature, null, null);
    }

    public static CommandIntent createFightToDeathChoice(CharacterInfo creature) {
        return new CommandIntent(CommandType.FIGHT_TO_THE_DEATH, creature, null, null);
    }

    public static CommandIntent createTakeChoice(ArtifactInfo artifact) {
        return new CommandIntent(CommandType.TAKE, null, null, artifact);
    }

    public static CommandIntent createMoveChoice(String neighboringRoomName) {
        return new CommandIntent(CommandType.MOVE, null, neighboringRoomName, null);
    }

}
