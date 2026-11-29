package polymorphia.intf;

import java.util.List;

public record RoomInfo(
        String name,
        List<ArtifactInfo> artifacts,
        List<CharacterInfo> characters,
        List<String> neighbors
) {
    public <T extends ArtifactInfo> List<T> getArtifactsOf(Class<T> type) {
        return artifacts.stream()
                .filter(type::isInstance)
                .map(type::cast)
                .toList();
    }

    // Then your convenience methods become one-liners:
    public List<ArtifactInfo.Die> dice() {
        return getArtifactsOf(ArtifactInfo.Die.class);
    }

    public List<ArtifactInfo.Weapon> weapons() {
        return getArtifactsOf(ArtifactInfo.Weapon.class);
    }

    public List<ArtifactInfo.Armor> armor() {
        return getArtifactsOf(ArtifactInfo.Armor.class);
    }

    public List<ArtifactInfo.Cloak> cloaks() {
        return getArtifactsOf(ArtifactInfo.Cloak.class);
    }

    public List<ArtifactInfo.Potion> potions() {
        return getArtifactsOf(ArtifactInfo.Potion.class);
    }

    public List<ArtifactInfo.Food> food() {
        return getArtifactsOf(ArtifactInfo.Food.class);
    }

    public List<CharacterInfo> creatures() {
        return characters.stream()
                .filter(CharacterInfo::isCreature)
                .toList();
    }
}
