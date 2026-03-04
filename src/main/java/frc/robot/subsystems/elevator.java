package frc.robot.subsystems;

import static edu.wpi.first.units.Units.Volts;
import com.revrobotics.ColorSensorV3;
import com.revrobotics.spark.SparkMax;
import com.revrobotics.spark.SparkBase.PersistMode;
import com.revrobotics.spark.SparkBase.ResetMode;
import com.revrobotics.spark.SparkLowLevel.MotorType;
import com.revrobotics.spark.config.SparkMaxConfig;
import com.revrobotics.spark.config.SparkBaseConfig.IdleMode;
import edu.wpi.first.units.measure.MutVoltage;
import edu.wpi.first.units.measure.Voltage;
import edu.wpi.first.wpilibj.XboxController;
import edu.wpi.first.wpilibj.smartdashboard.SmartDashboard;
import edu.wpi.first.wpilibj.I2C.Port;
import edu.wpi.first.wpilibj2.command.Command;
import edu.wpi.first.wpilibj2.command.Commands;
import edu.wpi.first.wpilibj2.command.SequentialCommandGroup;
import edu.wpi.first.wpilibj2.command.SubsystemBase;
import edu.wpi.first.wpilibj2.command.WaitCommand;
import frc.robot.Constants;
public class elevator extends SubsystemBase {

  private final SparkMax elevator= new SparkMax(Constants.ID_INTAKE_ELEVETOR,MotorType.kBrushless);
  private final SparkMaxConfig elevatorConfig = new SparkMaxConfig();
  private final boolean masterInverted = false;
  public elevator() {
    elevatorConfig.idleMode(IdleMode.kBrake);
    elevatorConfig.inverted(masterInverted);
    elevator.configure(elevatorConfig, SparkMax.ResetMode.kResetSafeParameters, SparkMax.PersistMode.kPersistParameters);
    wheel.configure(elevatorConfig, SparkMax.ResetMode.kResetSafeParameters, SparkMax.PersistMode.kPersistParameters);    
    //SmartDashboard.putBoolean("Follower", wheel.isFollower());
    //resetEncoders();  

  }
  public void dryStop(){
    elevator.stopMotor();
  }
  public void drive(double drive_speed){
    if(Math.abs(drive_speed) > 1 ){
      drive_speed = drive_speed > 0 ? 1 : -1;
    }
    double motor_speed = drive_speed * Constants.MAX_ELEV_SPEED_PERCENT;
    //tope--motor_speed = stopAtLimit(motor_speed);

    elevator.set(motor_speed);
  }
  
  public void drive(Voltage drive_volts){
    MutVoltage motor_volts = drive_volts.mutableCopy();
    double voltsMagnitude = motor_volts.baseUnitMagnitude();
    if(Math.abs(voltsMagnitude)> Constants.MAX_ELEV_VOLTS){
      voltsMagnitude = voltsMagnitude>0 ? Constants.MAX_ELEV_VOLTS : -1* Constants.MAX_ELEV_VOLTS;
    }
    if (voltsMagnitude == 0){
      elevator.stopMotor();
    }else{
      motor_volts.mut_setMagnitude(voltsMagnitude);
      elevator.setVoltage(motor_volts);
    }
  }

  public Command driveCommand (XboxController controller){
    return Commands.run(
      ()->this.drive(
        controller.getRawAxis(XboxController.Axis.kRightTrigger.value)
        -controller.getRawAxis(XboxController.Axis.kLeftTrigger.value))
      , this);
  }
  
  public Command dryStopCommand(){
    return Commands.runOnce(()-> this.dryStop());
  }

}
