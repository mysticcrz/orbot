package frc.robot;


import edu.wpi.first.wpilibj2.command.Command;
import edu.wpi.first.wpilibj2.command.Commands;
import edu.wpi.first.wpilibj2.command.SubsystemBase;
import frc.robot.subsystems.Flywheel.Flywheel;
import frc.robot.subsystems.MovingFloor.MovingFloor;
import frc.robot.subsystems.Turret.Turret;
import frc.robot.subsystems.feeder.Feeder;

public class ShootingController extends SubsystemBase {
    private Feeder feeder;
    private Flywheel flywheel;
    private MovingFloor movingFloor;
    private Turret turret;

    public ShootingController(Feeder feeder, Flywheel flywheel, MovingFloor movingFloor, Turret turret){
      this.feeder =  feeder;
      this.flywheel = flywheel;
      this.movingFloor = movingFloor;
      this.turret = turret;
    } 

    public Command Shoot(){
      return Commands.parallel(
        flywheel.enabledCommand(),
        feeder.enableCommand(),
        movingFloor.enabledCommand()
      );
    }
}
