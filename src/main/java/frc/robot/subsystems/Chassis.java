package frc.robot.subsystems;
import static edu.wpi.first.units.Units.Meters;
import static edu.wpi.first.units.Units.MetersPerSecond;
import static edu.wpi.first.units.Units.Volts;
import edu.wpi.first.math.geometry.Pose2d;
import edu.wpi.first.math.kinematics.ChassisSpeeds;
import edu.wpi.first.math.kinematics.DifferentialDriveKinematics;
import edu.wpi.first.math.kinematics.DifferentialDriveOdometry;
import edu.wpi.first.math.kinematics.DifferentialDriveWheelSpeeds;
import edu.wpi.first.math.system.plant.DCMotor;
import edu.wpi.first.math.util.Units;
import edu.wpi.first.units.measure.MutDistance;
import edu.wpi.first.units.measure.MutLinearVelocity;
import edu.wpi.first.units.measure.MutVoltage;
import edu.wpi.first.units.measure.Voltage;
import edu.wpi.first.wpilibj.ADXRS450_Gyro;
import edu.wpi.first.wpilibj.DriverStation;
import edu.wpi.first.wpilibj.Encoder;
import edu.wpi.first.wpilibj.PS4Controller;
import edu.wpi.first.wpilibj.RobotController;
import edu.wpi.first.wpilibj.XboxController;
import edu.wpi.first.wpilibj.drive.DifferentialDrive;
import edu.wpi.first.wpilibj.motorcontrol.MotorControllerGroup;
import edu.wpi.first.wpilibj.smartdashboard.SmartDashboard;
import edu.wpi.first.wpilibj2.command.Command;
import edu.wpi.first.wpilibj2.command.Commands;
import edu.wpi.first.wpilibj2.command.SubsystemBase;
import edu.wpi.first.wpilibj2.command.sysid.SysIdRoutine;
import frc.robot.Constants;
import com.ctre.phoenix.motorcontrol.NeutralMode;
import com.ctre.phoenix.motorcontrol.can.WPI_TalonSRX;
import com.revrobotics.spark.SparkLowLevel.MotorType;
import com.revrobotics.spark.SparkMax;
public class Chassis extends SubsystemBase {
    private final SparkMax izq_1 = new SparkMax(Constants.ID_CH_Iz1, MotorType.kBrushed);
    private final SparkMax izq_2 = new SparkMax(Constants.ID_CH_IZ2, MotorType.kBrushed);
    private final SparkMax der_1 = new SparkMax(Constants.ID_CH_DR1, MotorType.kBrushed);
    private final SparkMax der_2 = new SparkMax(Constants.ID_CH_DR2, MotorType.kBrushed);
    private final MotorControllerGroup group_l  = new MotorControllerGroup(izq_1,izq_2);
    private final MotorControllerGroup group_r  = new MotorControllerGroup(der_1,der_2);




    public void chassis() {
        group_r.setInverted(true);
        final DifferentialDrive DifferentialDrive = new DifferentialDrive(group_l,group_r);
        final DifferentialDriveKinematics kinematics = Constants.kDriveKinematics;
    }
    
    public void setMotorVolts(Voltage l_volts, Voltage r_volts){
        group_l.setVoltage(l_volts);
        group_r.setVoltage(r_volts);
    }
    public double rot_monitor;
    public void drive(ChassisSpeeds chassisSpeeds){
    double forwardXSpeed = chassisSpeeds.vxMetersPerSecond;
    if(Math.abs(forwardXSpeed)>Constants.MAX_SPEED_ms2){
        forwardXSpeed = forwardXSpeed > 0 ? Constants.MAX_SPEED_ms2 : -Constants.MAX_SPEED_ms2;
    }
    double angularVelocity = chassisSpeeds.omegaRadiansPerSecond;
    rot_monitor = angularVelocity;
    }
    public void driveRobotRelative(ChassisSpeeds chassisSpeeds){
        drive(chassisSpeeds);
        }
    
    public void arcadeDrive(double speed, double rot){
        // deadbands
        rot = Math.abs(rot)>=0.001 ? rot : 0;
        speed = Math.abs(speed) >=0.001 ? speed :0;
        double forwardSpeed = speed*Constants.MAX_SPEED_ms2;
        double rotationSpeed = rot*Constants.MAX_ROTATION_SPEED_RAD_S;
        ChassisSpeeds chassisSpeeds = new ChassisSpeeds(
        forwardSpeed, 
        0, 
        rotationSpeed
        );
        drive(chassisSpeeds);
    }
    public Command driveCommand(XboxController controller){ 
        // SmartDashboard.putNumber("brake troubleshooting", playstationBrake);
    
    return Commands.run(
        () -> 
        this.arcadeDrive(
        (controller.getRawAxis(Constants.ID_DRIVER_CHASSIS)- controller.getRawAxis(Constants.ID_DRIVER_CHASSIS)),
        (Math.abs(controller.getRawAxis(Constants.ID_DRIVER_CHASSIS)) > Constants.kDeadBandRot ? controller.getRawAxis(Constants.ID_JOYSTICK_ROT) : 0)), 
        this);
    }
    
    public boolean StopChassis(){
        group_l.stopMotor();
        group_r.stopMotor();
        // Followers stop automatically
        return true;
    }
    public Command stopCommand(){
    return this.runOnce(() -> this.StopChassis());
    }
}
