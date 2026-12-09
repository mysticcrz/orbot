package frc.robot.subsystems.MovingFloor;

import com.ctre.phoenix6.sim.TalonFXSSimState;
import com.ctre.phoenix6.sim.TalonFXSimState;

import edu.wpi.first.math.system.LinearSystem;
import edu.wpi.first.math.system.plant.DCMotor;
import edu.wpi.first.math.system.plant.LinearSystemId;
import edu.wpi.first.wpilibj.RobotController;
import edu.wpi.first.wpilibj.simulation.DCMotorSim;

public class MovingFloorIOSim extends MovingFloorIOReal{
    private TalonFXSimState simState = motor1.getSimState();
    private DCMotorSim motorSim = new DCMotorSim(
      LinearSystemId.createDCMotorSystem(DCMotor.getKrakenX60Foc(1), 0.00005,1),
      DCMotor.getKrakenX60Foc(0)
    );
    public MovingFloorIOSim(){
        simState.setMotorType(TalonFXSimState.MotorType.KrakenX60); 
    }
    public void updateInputs(MovingfloorIOInputs inputs){
        simState.setSupplyVoltage(RobotController.getBatteryVoltage());
        motorSim.setInputVoltage(simState.getMotorVoltage());
        motorSim.update(0.02);
        simState.setRotorAcceleration(motorSim.getAngularAcceleration());
        simState.setRotorVelocity(motorSim.getAngularVelocity());
        super.updateInputs(inputs);
    }




    
}
