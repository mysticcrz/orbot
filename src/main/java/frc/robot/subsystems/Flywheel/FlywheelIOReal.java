package frc.robot.subsystems.Flywheel;

import com.ctre.phoenix6.StatusSignal;
import com.ctre.phoenix6.configs.TalonFXConfiguration;
import com.ctre.phoenix6.controls.VelocityTorqueCurrentFOC;
import com.ctre.phoenix6.hardware.TalonFX;

import edu.wpi.first.units.measure.AngularVelocity;
import edu.wpi.first.units.measure.Current;

public class FlywheelIOReal implements FlywheelIO{

    protected TalonFX motor = new TalonFX(FlywheelConstants.FLYWHEEL_MOTOR_ID);
    private VelocityTorqueCurrentFOC req = new VelocityTorqueCurrentFOC(0);

     StatusSignal<AngularVelocity> velocity = motor.getVelocity();
    StatusSignal<Current> statorCurrent = motor.getStatorCurrent();
    StatusSignal<Current> supplyCurrent = motor.getSupplyCurrent();

    public FlywheelIOReal(){
        TalonFXConfiguration config = new TalonFXConfiguration();
        config.Slot0.kP = 4;
        config.CurrentLimits.StatorCurrentLimit = 100;
        config.CurrentLimits.SupplyCurrentLimit = 140;
         motor.getConfigurator().apply(config);
    }
    @Override
    public void setVelocity(AngularVelocity velocity){
        motor.setControl(req.withVelocity(velocity));
    }

    @Override
    public void updateInputs(flywheelIOInputs inputs){
        inputs.velocity = velocity.getValue();
        inputs.statorCurrent =statorCurrent.getValue();
        inputs.supplyCurrent = supplyCurrent.getValue();
    }
}
