package polymorphia.intf;

public interface IStrategyProvider {
    String getName();
    String getStudentNames();
    IStrategy create();
}
