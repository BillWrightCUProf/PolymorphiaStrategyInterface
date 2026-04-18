package polymorphia.intf;

import java.util.List;

public interface IRoom {
    List<IArtifact> getArtifacts();
    List<String> getNeighborRoomNames();
    List<ICharacter> getCreatures();
}
