package frc.robot.subsystems.MovingFloor;

import static edu.wpi.first.units.Units.RotationsPerSecond;

import com.ctre.phoenix6.controls.VelocityTorqueCurrentFOC;
import com.ctre.phoenix6.hardware.TalonFX;

import edu.wpi.first.units.measure.AngularVelocity;
import edu.wpi.first.wpilibj2.command.Command;
import edu.wpi.first.wpilibj2.command.SubsystemBase;

public class MovingFloor extends SubsystemBase{
    private MovingFloorIO io;
    public MovingFloor (MovingFloorIO io){
        this.io= io;
    }

    private TalonFX motor = new TalonFX(0);

  
    private VelocityTorqueCurrentFOC velocityrequest = new VelocityTorqueCurrentFOC(0);

    public void setVelocity(AngularVelocity velocity){
        motor.setControl(velocityrequest.withVelocity(velocity)); }
    
    public Command setVelocityCommand(AngularVelocity velocity){
        return runOnce(() -> this.setVelocity(velocity));

        }

        public Command enabledCommand(){
            return setVelocityCommand(RotationsPerSecond.of(20));
        }

        public Command disabledCommand(){
            return setVelocityCommand(RotationsPerSecond.of(0));
        }
}
