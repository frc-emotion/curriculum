package frc.robot;

import edu.wpi.first.wpilibj2.command.Command;
import edu.wpi.first.wpilibj2.command.Commands;
import edu.wpi.first.wpilibj2.command.button.CommandXboxController;
import frc.robot.subsystems.ArmSubsystem;
import frc.robot.subsystems.SimpleMotorSubsystem;

// ============================================================
// RANK:        Robot Emerald: Arm to Presets
// STEPS HERE:  7, 8
// ============================================================
//
// Same job as always: this is where the robot gets assembled and every binding lives. By the
// end of this rank it holds two subsystems at once, which is the first time your robot looks
// like a real one.
//
// Imports you will need as you go (add them yourself, under the package line):
//   import edu.wpi.first.wpilibj2.command.button.CommandXboxController;
//   import frc.robot.subsystems.ArmSubsystem;

public class RobotContainer {

    private final ArmSubsystem armSubsystem = new ArmSubsystem();
    private final SimpleMotorSubsystem simpleMotorSubsystem = new SimpleMotorSubsystem();
    private final CommandXboxController driverController = new CommandXboxController(Constants.DRIVER_CONTROLLER_PORT);

    public RobotContainer() {
        configureBindings();
    }

    private void configureBindings() {
        // STEP 7: Bind the three presets
        // WHAT:       Bind X, Y and B to commands that send the arm to STOW_ANGLE,
        //             INTAKE_ANGLE and SCORE_ANGLE. Each command must FINISH once the arm has
        //             arrived — use atSetpoint() to decide when that is.
        // WHY:        A command that never finishes holds the subsystem forever, so the next
        //             button press has to interrupt it. Commands that end cleanly are what
        //             let a driver press three buttons in a row and have the robot do the
        //             obvious thing.
        // CONCEPTS:   Bindings, onTrue, commands that finish, atSetpoint, requirements
        // DONE WHEN:  each button sends the arm to its angle, and the command ends when it
        //             gets there instead of hanging around.

        // STEP 8: Bring your Diamond subsystem back
        // WHAT:       Copy your own SimpleMotorSubsystem from
        //             students/<your-username>/robot/diamond into this project's subsystems
        //             folder, create it here alongside the arm, and bind it to buttons too.
        //             Both subsystems must work at the same time, without interfering.
        // WHY:        A real robot is never one mechanism. This is the first time you run two
        //             at once — and the scheduler handles it, because each command declares
        //             which subsystem it requires. Break that and you get the classic
        //             mid-match bug: two things fighting over one motor.
        // CONCEPTS:   Multiple subsystems, requirements, the scheduler, reusing your own code
        // DONE WHEN:  the arm holds a preset while the other motor runs, and neither one
        //             interrupts the other.

        driverController.x().onTrue(armSubsystem.goToSetpoint(Constants.STOW_ANGLE));
        driverController.y().onTrue(armSubsystem.goToSetpoint(Constants.INTAKE_ANGLE));
        driverController.b().onTrue(armSubsystem.goToSetpoint(Constants.SCORE_ANGLE));
        driverController.a().whileTrue(simpleMotorSubsystem.runForward());
        driverController.leftBumper().whileTrue(simpleMotorSubsystem.runReverse());
    }

    public void updateSimulation() {
        armSubsystem.updateSimulation();
        simpleMotorSubsystem.updateSimulation();
    }

    public Command getAutonomousCommand() {
        return Commands.none();
    }

    // STEP 9: Retune on hardware, with a lead
    // WHAT:       Everything so far was tuned against a simulation. Now tune it again on the
    //             real arm, WITH A LEAD PRESENT, hard stops fitted, starting from a low kP.
    //             Then demo all three presets.
    // WHY:        The simulation is a good guess about mass and friction, and a guess is all
    //             it is. Real gearboxes have backlash, real arms have wiring that catches.
    //             Numbers that were perfect in sim will be wrong here, and finding out how
    //             wrong is the point of the exercise.
    // CONCEPTS:   Sim-to-real gap, retuning, safe hardware testing
    // DONE WHEN:  a lead has watched the arm hit all three presets without oscillating.

    // STEP 10: Write down what you learned
    // WHAT:       In your PR: three things you learned, and three things you want to explore
    //             next.
    // WHY:        This is the last rank before you work in the real repo, and the three things
    //             you want to explore are usually a better guide to what you should pick up at
    //             Ruby than anything a lead would assign you.
    // CONCEPTS:   Reflection, knowing what you don't know
    // DONE WHEN:  both lists are in your PR description.

}
