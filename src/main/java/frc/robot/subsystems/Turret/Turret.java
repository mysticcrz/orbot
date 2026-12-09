package frc.robot.subsystems.Turret;

import static edu.wpi.first.units.Units.Rotations;

import org.littletonrobotics.junction.Logger;
import java.util.function.Supplier;

import com.ctre.phoenix6.configs.TalonFXConfiguration;
import com.ctre.phoenix6.controls.PositionTorqueCurrentFOC;
import com.ctre.phoenix6.hardware.TalonFX;
import com.ctre.phoenix6.hardware.core.CoreTalonFX;
import com.ctre.phoenix6.signals.MotorAlignmentValue;

import edu.wpi.first.units.measure.Angle;
import edu.wpi.first.wpilibj2.command.Command;
import edu.wpi.first.wpilibj2.command.SubsystemBase;

public class Turret extends SubsystemBase {
    
   private TurretIO io;
    private TurretIOInputsAutoLogged inputs = new TurretIOInputsAutoLogged();
    public Turret(TurretIO io){
    this.io = io;
    }
       
   private Angle minposition = Rotations.of(-1);



    @Override
    public void periodic(){
        io.updateInputs(inputs);
        Logger.processInputs("Turret", inputs);
    }


    

    public void setPosition(Angle angle){
        while(angle.lt(minposition)){
            angle = angle.plus(Rotations.of(1));
        }
        io.setPosition(angle); 
    
    }


    public Command setPositionCommand(Angle angle) {
        return runOnce(() -> this.setPosition(angle));

    }

    public Command setPositionCommand(Supplier < Angle > angleSupplier ){
        return run(()->setPosition(angleSupplier.get() ));
    }
 
    public Angle getPosition(){
        return inputs.position;
    }
}