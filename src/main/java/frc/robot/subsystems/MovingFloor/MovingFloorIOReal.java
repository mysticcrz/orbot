package frc.robot.subsystems.MovingFloor;

import com.ctre.phoenix6.StatusSignal;
import com.ctre.phoenix6.configs.TalonFXConfiguration;
import com.ctre.phoenix6.controls.VelocityTorqueCurrentFOC;
import com.ctre.phoenix6.hardware.TalonFX;

import edu.wpi.first.units.measure.AngularVelocity;
import edu.wpi.first.units.measure.Current;

public class MovingFloorIOReal implements MovingFloorIO{
    protected TalonFX motor1 = new TalonFX(MovingFloorConstants.MOVINGFLOOR_MOTOR_ID);
    private VelocityTorqueCurrentFOC req = new VelocityTorqueCurrentFOC(0);

    StatusSignal<AngularVelocity> velocity = motor1.getVelocity();
    StatusSignal<Current> statorCurrent =  motor1.getStatorCurrent();
    StatusSignal<Current> supplyCurrent = motor1.getSupplyCurrent();

    public MovingFloorIOReal(){
        TalonFXConfiguration config = new TalonFXConfiguration();
        config.Slot0.kP = 2;
        config.CurrentLimits.SupplyCurrentLimit = 50;
        config.CurrentLimits.StatorCurrentLimit = 50;
        motor1.getConfigurator().apply(config);

    }

    @Override
    public void setVelocity(AngularVelocity velocity){
        motor1.setControl(req.withVelocity(velocity));
    }
    
    @Override
    public void updateInputs(MovingfloorIOInputs inputs){
        inputs.velocity = velocity.getValue();
        inputs.statorCurrent = statorCurrent.getValue();
        inputs.supplyCurrent = supplyCurrent.getValue();
    }
}
