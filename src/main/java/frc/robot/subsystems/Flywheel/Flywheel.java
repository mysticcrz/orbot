package frc.robot.subsystems.Flywheel;

import static edu.wpi.first.units.Units.RotationsPerSecond;

import com.ctre.phoenix6.controls.VelocityTorqueCurrentFOC;
import com.ctre.phoenix6.hardware.TalonFX;

import edu.wpi.first.units.measure.AngularVelocity;
import edu.wpi.first.wpilibj2.command.Command;
import edu.wpi.first.wpilibj2.command.SubsystemBase;
import frc.robot.subsystems.feeder.FeederIO;

public class Flywheel extends SubsystemBase{

    private FlywheelIO io;
    public Flywheel(FlywheelIO io){
        this.io=io;}

    @Override

    
    
    public void periodic(){
        io.updateInputs(null);
    }

    private TalonFX motor1 = new TalonFX(0);

    private VelocityTorqueCurrentFOC velocityrequest = new VelocityTorqueCurrentFOC(0);
    
    public void setVelocity(AngularVelocity velocity){
        motor1.setControl(velocityrequest.withVelocity(velocity)); 

    }


        public Command setVelocityCommand(AngularVelocity velocity){
        return runOnce(() -> this.setVelocity(velocity)); }

        public Command enabledCommand(){
            return runOnce(() ->  setVelocityCommand(RotationsPerSecond.of(20)));
        }

        public Command disabledCommand(){
            return setVelocityCommand(RotationsPerSecond.of(0));
        }
        

}
