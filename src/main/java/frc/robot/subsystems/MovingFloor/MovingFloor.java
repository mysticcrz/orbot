package frc.robot.subsystems.MovingFloor;

import static edu.wpi.first.units.Units.RotationsPerSecond;

import org.littletonrobotics.junction.Logger;

import com.ctre.phoenix6.controls.VelocityTorqueCurrentFOC;
import com.ctre.phoenix6.hardware.TalonFX;

import edu.wpi.first.units.measure.AngularVelocity;
import edu.wpi.first.wpilibj2.command.Command;
import edu.wpi.first.wpilibj2.command.SubsystemBase;

public class MovingFloor extends SubsystemBase{
     private MovingFloorIO io;
     private MovingfloorIOInputsAutoLogged inputs = new MovingfloorIOInputsAutoLogged();
     public MovingFloor(MovingFloorIO io){
        this.io = io;
     }

     @Override
     public void periodic(){
        io.updateInputs(inputs);
        Logger.processInputs("MovingFloor", inputs);
     }

    public void setVelocity(AngularVelocity velocity){
        io.setVelocity(velocity); }
    
    public Command setVelocityCommand(AngularVelocity velocity){
        return runOnce(() -> this.setVelocity(velocity));

        }

        public Command enabledCommand(){
            return setVelocityCommand(RotationsPerSecond.of(MovingFloorConstants.ENABLED_VELOCITY));
        }

        public Command disabledCommand(){
            return setVelocityCommand(RotationsPerSecond.of(0));
        }
}
