package frc.robot.subsystems.feeder;

import org.littletonrobotics.junction.AutoLog;

import edu.wpi.first.units.measure.AngularVelocity;
import edu.wpi.first.units.measure.Current;

public interface  FeederIO {
    @AutoLog
    public static class FeederIOInputs{
        public AngularVelocity velocity;
        public Current statorCurrent;
        public Current supplyCurrent;
    } 
    
    public default void setVelocity(AngularVelocity velocity){}
    
    public default void updateInputs(FeederIOInputs inputs){}

    
}
