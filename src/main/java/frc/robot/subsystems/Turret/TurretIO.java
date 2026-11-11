package frc.robot.subsystems.Turret;

import org.littletonrobotics.junction.AutoLog;

import edu.wpi.first.units.measure.AngularVelocity;
import edu.wpi.first.units.measure.Current;

public interface TurretIO {
    @AutoLog
    public class TurretIOInputs{
         public AngularVelocity velocity;
         public Current statorCurrent;
         public Current supplyCurrent;

    }

    public default void setVelocity(AngularVelocity velocity){}
    public default void updateInputs(TurretIOInputs inputs){}
}
