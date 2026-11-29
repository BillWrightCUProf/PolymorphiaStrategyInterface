package polymorphia.intf;

public sealed interface ArtifactInfo {
    String name();

    double strength();

    double movingCost();

    record Armor(String name, double strength, double movingCost) implements ArtifactInfo {
    }

    record Weapon(String name, double strength, double movingCost) implements ArtifactInfo {
    }

    record Potion(String name, double strength, double movingCost) implements ArtifactInfo {
    }

    record Food(String name, double strength, double movingCost) implements ArtifactInfo {
        public double getHealthValue() {
            return strength();
        }
    }

    record Die(String name, double strength, double movingCost) implements ArtifactInfo {
    }

    record Cloak(String name, double strength, double movingCost) implements ArtifactInfo {
    }

    record Treasure(String name, double strength, double movingCost) implements ArtifactInfo {
    }

    record TreasureMap(String name, double strength, double movingCost) implements ArtifactInfo {
    }
}
