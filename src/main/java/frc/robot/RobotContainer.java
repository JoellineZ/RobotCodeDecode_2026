// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot;


import edu.wpi.first.wpilibj.XboxController;
import edu.wpi.first.wpilibj.smartdashboard.SendableChooser;
import edu.wpi.first.wpilibj.smartdashboard.SmartDashboard;
import edu.wpi.first.wpilibj2.command.Command;
import edu.wpi.first.wpilibj2.command.SequentialCommandGroup;
import edu.wpi.first.wpilibj2.command.WaitCommand;
import edu.wpi.first.wpilibj2.command.button.CommandXboxController;
import edu.wpi.first.wpilibj2.command.button.JoystickButton;
import edu.wpi.first.wpilibj2.command.button.Trigger;
import edu.wpi.first.wpilibj2.command.sysid.SysIdRoutine;
import frc.robot.subsystems.*;
/**
 * This class is where the bulk of the robot should be declared. Since Command-based is a
 * "declarative" paradigm, very little robot logic should actually be handled in the {@link Robot}
 * periodic methods (other than the scheduler calls). Instead, the structure of the robot (including
 * subsystems, commands, and trigger mappings) should be declared here.
 */
public class RobotContainer {
  // The robot's subsystems and commands are defined here.
  public Chassis m_chassis = new Chassis();
  public shooter m_shooter = new shooter();
  public intake m_intake = new intake();
  public elevator m_elevator = new elevator();
  public climber m_climber = new climber();
  // Replace with CommandPS4Controller or CommandJoystick if needed

  public XboxController drive_controller = new XboxController(Constants.ID_DRIVER_CHASSIS);
  public XboxController mech_controller = new XboxController(Constants.ID_DRIVER_MECH);
  public XboxController test_controller = new XboxController(Constants.ID_TEST_CONTROLLER);
  /** The container for the robot. Contains subsystems, OI devices, and commands. */
    // Configure the trigger bindings
  public Trigger stopChassisTrigger = new JoystickButton(drive_controller, XboxController.Button.kX.value);
  private void configureBindings() {
    stopChassisTrigger.onTrue(new SequentialCommandGroup(
      m_chassis.stopCommand()
    ));
    shootTrigger.onTrue(m_shooter.shootCommand());
    shootminTrigger.onTrue(m_shooter.shootminCommand());
    shootmaxTrigger.onTrue(m_shooter.shootmaxCommand());
    shoottestTrigger.onTrue(m_shooter.shoottestCommand());
    shooterStopTrigger.onTrue(m_shooter.stopShooterCommand());
    // coralInTrigger.onTrue(m_shooter.stopShooterCommand(m_shooter));
  }
  
    //Shooter methods
  public Trigger shooterStopTrigger = new JoystickButton(mech_controller, XboxController.Button.kB.value);
  public Trigger shootTrigger = new JoystickButton(mech_controller, XboxController.Button.kA.value);
  public Trigger shootminTrigger = new JoystickButton(mech_controller, XboxController.Button.kX.value);
  public Trigger shootmaxTrigger = new JoystickButton(mech_controller, XboxController.Button.kY.value);
  public Trigger shoottestTrigger = new JoystickButton(mech_controller, XboxController.Button.kStart.value);
  public RobotContainer() {
    configureBindings();
    defaultCommands();
    }
    private void defaultCommands() {
  m_chassis.setDefaultCommand(m_chassis.driveCommand(drive_controller));
  
  m_shooter.setDefaultCommand(m_shooter.manualShooterCommand(mech_controller));
}
    //m_elevator.setDefaultCommand(m_elevator.driveCommand(mech_controller));
  }
