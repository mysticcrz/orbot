package frc.robot.subsystems.MovingFloor;

import org.littletonrobotics.junction.AutoLog;

import edu.wpi.first.units.measure.AngularVelocity;
import edu.wpi.first.units.measure.Current;

public interface MovingFloorIO {
    @AutoLog
    public class MovingfloorIOInputs{
        public AngularVelocity velocity;
        public Current statorCurrent;
        public Current supplyCurrent;

    }

    public default void setVelocity(AngularVelocity velocity){}
    public default void updateInputs(MovingfloorIOInputs inputs){}
    
    
}
