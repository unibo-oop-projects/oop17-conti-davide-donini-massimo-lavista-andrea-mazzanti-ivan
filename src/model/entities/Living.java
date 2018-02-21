package model.entities;

public interface Living {

    double getLife();
    
    void decreaseLife(double decrease);
    
    void incrementLife(double increment);
    
}
