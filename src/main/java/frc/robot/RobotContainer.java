// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot;

import static edu.wpi.first.units.Units.Rotations;
import static edu.wpi.first.units.Units.RotationsPerSecond;

import java.util.ArrayDeque;

import org.opencv.objdetect.Board;

import edu.wpi.first.wpilibj2.command.Command;
import edu.wpi.first.wpilibj2.command.Commands;
import edu.wpi.first.wpilibj2.command.button.CommandXboxController;

import frc.robot.subsystems.Flywheel.Flywheel;
import frc.robot.subsystems.Flywheel.FlywheelIOReal;
import frc.robot.subsystems.MovingFloor.MovingFloor;
import frc.robot.subsystems.MovingFloor.MovingFloorIOReal;
import frc.robot.subsystems.Turret.Turret;
import frc.robot.subsystems.Turret.TurretIOReal;
import frc.robot.subsystems.feeder.Feeder;
import frc.robot.subsystems.feeder.FeederIOReal;
import frc.robot.subsystems.feeder.FeederIOSim;
import frc.robot.subsystems.feeder.FeederConstants;

import edu.wpi.first.wpilibj.RobotBase;
import edu.wpi.first.wpilibj.smartdashboard.SmartDashboard;


public class RobotContainer {
  public CommandXboxController controller = new CommandXboxController(0);
    private Feeder feeder;
    private Turret turret;
    private ShootingController shootingController;
    private MovingFloor movingfloor;
    private Flywheel flywheel;
  
    public RobotContainer() {
      switch (Constants.mode){
        case REAL:
        
        turret = new Turret(new TurretIOReal());
        movingfloor = new MovingFloor(new MovingFloorIOReal());
        flywheel = new Flywheel(new FlywheelIOReal());
        feeder = new Feeder(new FeederIOReal());
       

  
         break;
  
         case SIM:
        feeder = new Feeder(new FeederIOSim());

      break;

     


      
    }
     shootingController = new ShootingController(feeder, flywheel, movingfloor, turret);
     configureBindings();
     configureDefaults();
    }

  
    private void configureDefaults(){
      feeder.setDefaultCommand(feeder.setVelocityCommand(RotationsPerSecond.of(0)));
    flywheel.setDefaultCommand(flywheel.setVelocityCommand(RotationsPerSecond.of(0)));
    movingfloor.setDefaultCommand(movingfloor.setVelocityCommand(RotationsPerSecond.of(0)));
    }
  private void configureBindings() {
    controller.rightTrigger().whileTrue(shootingController.shoot());
  }

  public Command getAutonomousCommand() {
    return Commands.print("No autonomous command configured");
  }
}
