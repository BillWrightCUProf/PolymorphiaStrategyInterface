package polymorphia.intf;

public interface IArtifact {
    String getName();

    double getHealthValue();

    double getStrengthValue();

    double getMovingCost();

    int getAttackValue();

    boolean isType(ArtifactType type);

//    ArtifactType getType();
}
