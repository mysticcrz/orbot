package frc.robot.subsystems.Turret;

import org.littletonrobotics.junction.AutoLog;

import com.ctre.phoenix6.configs.TalonFXConfiguration;

import edu.wpi.first.units.measure.Angle;
import edu.wpi.first.units.measure.AngularVelocity;
import edu.wpi.first.units.measure.Current;

public interface TurretIO {
    @AutoLog
    public class TurretIOInputs{
         public Angle position;
         public Current statorCurrent;
         public Current supplyCurrent;
         
    }

    public default void setPosition(Angle position){}
    public default void updateInputs(TurretIOInputs inputs){}
}
