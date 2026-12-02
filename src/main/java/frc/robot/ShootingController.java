package frc.robot;


import static edu.wpi.first.units.Units.RotationsPerSecond;

import edu.wpi.first.wpilibj2.command.Command;
import edu.wpi.first.wpilibj2.command.Commands;
import frc.robot.subsystems.Flywheel.Flywheel;
import frc.robot.subsystems.MovingFloor.MovingFloor;
import frc.robot.subsystems.Turret.Turret;
import frc.robot.subsystems.feeder.Feeder;

public class ShootingController {
    private Feeder feeder;
    private Flywheel flywheel;
    private MovingFloor movingfloor;
    private Turret turret;

    public ShootingController(Feeder feeder, Flywheel flywheel, MovingFloor movingFloor, Turret turret){
        this.feeder = feeder;
        this.turret= turret;
        this.movingfloor = movingfloor;
        this.flywheel = flywheel;
    } 
    public Command shoot(){
        return Commands.sequence(
            flywheel.setVelocityCommand(RotationsPerSecond.of(40)),
            feeder.setVelocityCommand(RotationsPerSecond.of(40)),
            Commands.waitSeconds(0.5),
            movingfloor.setVelocityCommand(RotationsPerSecond.of(30))

        );
    }
}
