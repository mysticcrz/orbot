package frc.robot.subsystems.Turret;

import com.ctre.phoenix6.StatusSignal;
import com.ctre.phoenix6.configs.TalonFXConfiguration;
import com.ctre.phoenix6.controls.VelocityTorqueCurrentFOC;
import com.ctre.phoenix6.hardware.TalonFX;

import edu.wpi.first.units.measure.AngularVelocity;
import edu.wpi.first.units.measure.Current;
import frc.robot.subsystems.MovingFloor.MovingFloorIO.MovingfloorIOInputs;

public class TurretIOReal implements TurretIO {
    private TalonFX motor = new TalonFX(TurretConstants.TURRET_MOTOR_ID);
    private VelocityTorqueCurrentFOC req = new VelocityTorqueCurrentFOC(0);

    StatusSignal<AngularVelocity> velocity = motor.getVelocity();
    StatusSignal<Current> statorCurrent = motor.getStatorCurrent();
    StatusSignal<Current> supplyCurrent = motor.getSupplyCurrent();


    public TurretIOReal(){
        TalonFXConfiguration config = new TalonFXConfiguration();
        config.Slot0.kP = 4;
        config.CurrentLimits.SupplyCurrentLimit = 50;
        config.CurrentLimits.StatorCurrentLimit = 50;
        motor.getConfigurator().apply(config);
    }
    
    @Override
    public void setVelocity(AngularVelocity velocity){
        motor.setControl(req.withVelocity(velocity));
    }


    @Override
    public void updateInputs(TurretIOInputs inputs){
        inputs.velocity = velocity.getValue();
        inputs.statorCurrent = statorCurrent.getValue();
        inputs.supplyCurrent = supplyCurrent.getValue();
    }




   

}
