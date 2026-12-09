package frc.robot.subsystems.Flywheel;

import static edu.wpi.first.units.Units.RotationsPerSecond;

import org.littletonrobotics.junction.Logger;

import com.ctre.phoenix6.controls.VelocityTorqueCurrentFOC;
import com.ctre.phoenix6.hardware.TalonFX;

import edu.wpi.first.units.measure.AngularVelocity;
import edu.wpi.first.wpilibj2.command.Command;
import edu.wpi.first.wpilibj2.command.SubsystemBase;
import frc.robot.subsystems.feeder.FeederIO;

public class Flywheel extends SubsystemBase{

    private FlywheelIO io;
    private flywheelIOInputsAutoLogged inputs = new flywheelIOInputsAutoLogged();
    public Flywheel(FlywheelIO io){
        this.io = io;
    }



    @Override
    public void periodic(){
        io.updateInputs(inputs);
        Logger.processInputs("Flywheel", inputs);
    }

    
    public void setVelocity(AngularVelocity velocity){
       io.setVelocity(velocity); 

    }


        public Command setVelocityCommand(AngularVelocity velocity){
        return runOnce(() -> this.setVelocity(velocity)); }

        public Command enabledCommand(){
            return runOnce(() ->  setVelocityCommand(RotationsPerSecond.of(FlywheelConstants.ENABLED_VELOCITY)));
        }

        public Command disabledCommand(){
            return setVelocityCommand(RotationsPerSecond.of(0));
        }
        

}
