package frc.robot.subsystems;

import com.ctre.phoenix6.configs.TalonFXConfiguration;
import com.ctre.phoenix6.controls.DutyCycleOut;
import com.ctre.phoenix6.hardware.TalonFX;
import com.ctre.phoenix6.signals.NeutralModeValue;
import edu.wpi.first.wpilibj.DigitalInput;
import edu.wpi.first.wpilibj.smartdashboard.SmartDashboard;
import edu.wpi.first.wpilibj2.command.Command;
import edu.wpi.first.wpilibj2.command.SubsystemBase;
import frc.robot.Constants;

public class SimpleMotorSubsystem extends SubsystemBase {

    private final TalonFX motor = new TalonFX(Constants.MOTOR_CAN_ID);
    private final DigitalInput limitSwitch = new DigitalInput(Constants.LIMIT_SWITCH_DIO_CHANNEL);
    private final DutyCycleOut dutyCycleOut = new DutyCycleOut(0.0);

    public SimpleMotorSubsystem() {
        TalonFXConfiguration config = new TalonFXConfiguration();
        config.MotorOutput.NeutralMode = NeutralModeValue.Brake;
        motor.getConfigurator().apply(config);
    }

    public void setSpeed(double speed) {
        if (speed > 0.0 && isAtLimit()) {
            stop();
            return;
        }
        motor.setControl(dutyCycleOut.withOutput(speed));
    }

    public void stop() {
        motor.setControl(dutyCycleOut.withOutput(0.0));
    }

    public double getPositionRotations() {
        return motor.getPosition().getValueAsDouble();
    }

    public double getVelocityRps() {
        return motor.getVelocity().getValueAsDouble();
    }

    public boolean isAtLimit() {
        return !limitSwitch.get();
    }

    public void zeroEncoder() {
        motor.setPosition(0.0);
    }

    @Override
    public void periodic() {
        SmartDashboard.putNumber("Motor Pos", getPositionRotations());
        SmartDashboard.putNumber("Motor Vc", getVelocityRps());
        SmartDashboard.putBoolean("Limit Switch Pressed", isAtLimit());
    }

    public Command runForward() {
        return this.startEnd(
                () -> setSpeed(Constants.MOTOR_SPEED),
                this::stop);
    }

    public Command runReverse() {
        return this.startEnd(
                () -> setSpeed(-Constants.MOTOR_SPEED),
                this::stop);
    }

    public void updateSimulation() {
    }
}
