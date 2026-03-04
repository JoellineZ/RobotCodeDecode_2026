package frc.robot.subsystems;

import com.revrobotics.spark.SparkLowLevel.MotorType;
import com.revrobotics.spark.SparkMax;

import frc.robot.Constants;

public class intake {
    
  private final SparkMax wheel = new SparkMax(Constants.ID_INTAKE_WHEEL, MotorType.kBrushless);

}
