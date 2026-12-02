package org.robotzgarage.frc2026.util;

import com.ctre.phoenix6.configs.MotionMagicConfigs;
import com.ctre.phoenix6.configs.Slot0Configs;
import edu.wpi.first.math.system.plant.DCMotor;
import lombok.Builder;
import org.robotzgarage.frc2026.subsystems.rollers.feedforward_controller.FeedforwardController;

public class MotorConfigs {
  @Builder
  public record SimMotorConfig(
      DCMotor motorModel,
      double reduction,
      double moi,
      double maxVelocity,
      double maxAcceleration,
      double kP,
      double kI,
      double kD,
      FeedforwardController ff) {}

  @Builder
  public record TalonFXConfig(
      int canId,
      double reduction,
      double currentLimitAmps,
      boolean invert,
      boolean isBrakeMode,
      boolean foc,
      Slot0Configs slot0Config,
      MotionMagicConfigs mmConfig,
      String canbus,
      DCMotor dcMotor,
      double moi) {
    public TalonFXConfig {
      // Assume that if no argument is provided, we're using the RIO bus.
      if (canbus == null) {
        canbus = "rio";
      }

      if (dcMotor == null) {
        dcMotor = DCMotor.getFalcon500Foc(1);
      }
    }
  }

  @Builder
  public record TalonFXSConfig(
      int canId,
      double reduction,
      double currentLimitAmps,
      boolean invert,
      boolean isBrakeMode,
      boolean foc,
      Slot0Configs gains,
      MotionMagicConfigs mmConfig,
      String canbus,
      DCMotor dcMotor,
      double moi) {
    public TalonFXSConfig {
      // Assume that if no argument is provided, we're using the RIO bus.
      if (canbus == null) {
        canbus = "rio";
      }

      if (dcMotor == null) {
        // This will never be a Kraken x60, but it's temporary until Minion is
        // added to the DCMotor library
        dcMotor = DCMotor.getKrakenX60Foc(1);
      }
    }
  }

  /** Shorthand PID config for any generic PID controller */
  @Builder
  public record GenericPIDConfig(double p, double i, double d, double ff) {}
}
