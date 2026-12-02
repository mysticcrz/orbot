package frc.robot.subsystems.feeder;

import static edu.wpi.first.units.Units.RotationsPerSecond;

import java.security.Key;
import java.util.logging.Logger;

import com.ctre.phoenix6.controls.VelocityTorqueCurrentFOC;
import com.ctre.phoenix6.hardware.TalonFX;

import edu.wpi.first.units.measure.AngularVelocity;
import edu.wpi.first.units.measure.Velocity;
import edu.wpi.first.wpilibj2.command.Command;
import edu.wpi.first.wpilibj2.command.SubsystemBase;
import frc.robot.subsystems.feeder.FeederIO.FeederIOInputs;

public class Feeder extends SubsystemBase{
    //Initializes Feeder IO
    private FeederIO io;
    //private FeederIOInputsAutoLogged inputs = new FeederIOInputsAutoLogged();

    public Feeder(FeederIO io){
        this.io = io;
    }
    @Override
    //Runs every 20
    public void periodic(){
        io.updateInputs(null);
        //Allows us to replay inputs(Logs then)
        //Logger.processInputs(Key:"feederInputs", inputs);
    }

    public void setVelocity(AngularVelocity velocity){
        io.setVelocity(velocity);
    }

    public Command setVelocityCommand(AngularVelocity velocity){
        return runOnce(()-> setVelocity(velocity));
    
    }
    public Command enableCommand(){
        return runOnce(()-> setVelocity(RotationsPerSecond.of(FeederConstants.ENABLED_VELOCITY)));
    }
    public Command disableCommand(){
        return runOnce(() -> setVelocity (RotationsPerSecond.of(0)));
    }
}