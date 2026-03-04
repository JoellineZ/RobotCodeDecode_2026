// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot;
import edu.wpi.first.math.kinematics.DifferentialDriveKinematics;
/**
 * The Constants class provides a convenient place for teams to hold robot-wide numerical or boolean
 * constants. This class should not be used for any other purpose. All constants should be declared
 * globally (i.e. public static). Do not put anything functional in this class.
 *
 * <p>It is advised to statically import this class (or one of its inner classes) wherever the
 * constants are needed, to reduce verbosity.
 */
public final class Constants {

  //Chassis ID
  public static final int ID_CH_Iz1 = 1;
  public static final int ID_CH_IZ2 = 2;
  public static final int ID_CH_DR1 = 3;
  public static final int ID_CH_DR2 = 4;
  // Shooter Constants
  public static final int ID_SHOOTER_BACK = 5;
  public static final int ID_SHOOTER_FRONT = 6;
  //Intake Id
  public static final int ID_INTAKE_ELEVETOR = 7;
  public static final int ID_INTAKE_WHEEL = 8; 
  public static final int ID_ = 0;
  
  public static final double MAX_ELEV_SPEED_PERCENT = 0.9;
  public static final double MAX_ELEV_VOLTS = 12*MAX_ELEV_SPEED_PERCENT;
  //Climber ID
  // IO - CONTROLLER
    public static final int ID_DRIVER_CHASSIS = 0;
    public static final int ID_DRIVER_MECH = 1;
    public static final int ID_TEST_CONTROLLER = 2;
    public static final int ID_JOYSTICK_SPEED = 0;
    public static final int ID_JOYSTICK_ROT = 0;

  //Constants
    public static final double kTrackWitdth = 0.61;
    public static final double MAX_SPEED_ms2 = 3;
    public static final double MAX_ACCEL_ms2 = 3;
    public static final DifferentialDriveKinematics kDriveKinematics = 
    new DifferentialDriveKinematics(kTrackWitdth);
    public static final double kDeadBandRot = 0.1;
    public static final double MAX_MOTOR_VOLTS = 10;
    public static final double MAX_ROTATION_SPEED_RAD_S = 3*Math.PI/2;
      
}
