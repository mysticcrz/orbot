package frc.robot.subsystems.Flywheel;

import org.littletonrobotics.junction.AutoLog;

import edu.wpi.first.units.measure.AngularVelocity;
import edu.wpi.first.units.measure.Current;

public interface FlywheelIO {
    @AutoLog
    public static class flywheelIOInputs{
        public AngularVelocity velocity;
        public Current statorCurrent;
        public Current supplyCurrent;
    }

    public default void setVelocity(AngularVelocity velocity){}
    public default void updateInputs(flywheelIOInputs inputs){}
    
}
