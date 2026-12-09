// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot;

import static edu.wpi.first.units.Units.Rotations;
import static edu.wpi.first.units.Units.RotationsPerSecond;

import java.util.ArrayDeque;

import edu.wpi.first.wpilibj2.command.Command;
import edu.wpi.first.wpilibj2.command.Commands;
import edu.wpi.first.wpilibj2.command.button.CommandXboxController;

import frc.robot.subsystems.Flywheel.Flywheel;
import frc.robot.subsystems.Flywheel.FlywheelIOReal;
import frc.robot.subsystems.MovingFloor.MovingFloor;
import frc.robot.subsystems.MovingFloor.MovingFloorIO;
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
    private MovingFloor movingFloor;
    private Flywheel flywheel;
    private ShootingController shootingController;
  
  
    public RobotContainer() {
      switch (Constants.mode){
        case REAL:
        movingFloor = new MovingFloor(new MovingFloorIOReal());
        flywheel = new Flywheel(new FlywheelIOReal());
        feeder = new Feeder(new FeederIOReal());
        turret = new Turret(new TurretIOReal());
        shootingController = new ShootingController(feeder, flywheel, movingFloor, turret);
  
         break;
  
         case SIM:
        feeder = new Feeder(new FeederIOSim());

      break;

   

      
    }
    configureDefault();
     configureBindings();

    }

  

  private void configureBindings() {


    controller.rightTrigger().whileTrue(shootingController.Shoot());
    
  
    
  }

  private void configureDefault(){
    movingFloor.setDefaultCommand(movingFloor.disabledCommand());
    feeder.setDefaultCommand(feeder.disableCommand());
    flywheel.setDefaultCommand(flywheel.disabledCommand());
  
  }

  public Command getAutonomousCommand() {
    return Commands.print("No autonomous command configured");
  }
}
