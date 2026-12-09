package frc.robot.subsystems.feeder;

import com.ctre.phoenix6.StatusSignal;
import com.ctre.phoenix6.configs.TalonFXConfiguration;
import com.ctre.phoenix6.controls.VelocityTorqueCurrentFOC;
import com.ctre.phoenix6.hardware.TalonFX;

import edu.wpi.first.units.measure.AngularVelocity;
import edu.wpi.first.units.measure.Current;

public class FeederIOReal implements FeederIO{

    protected TalonFX motor = new TalonFX(FeederConstants.FEEDER_MOTOR_ID);
    private VelocityTorqueCurrentFOC req = new VelocityTorqueCurrentFOC(0);

    private StatusSignal<AngularVelocity> velocity = motor.getVelocity();
    StatusSignal<Current> statorCurrent = motor.getStatorCurrent();
    StatusSignal<Current> supplyCurrent = motor.getSupplyCurrent();

    public FeederIOReal(){
        TalonFXConfiguration config = new TalonFXConfiguration();
        config.Slot0.kP = 2;
        config.CurrentLimits.StatorCurrentLimit = 50;
        config.CurrentLimits.SupplyCurrentLimit = 50;
         motor.getConfigurator().apply(config);
    }
    @Override
    public void setVelocity(AngularVelocity velocity){
        motor.setControl(req.withVelocity(velocity));
    }
    @Override
    public void updateInputs(FeederIOInputs inputs){
        inputs.velocity = velocity.getValue();
        inputs.statorCurrent = statorCurrent.getValue();
        inputs.supplyCurrent = supplyCurrent.getValue();
    }
}
