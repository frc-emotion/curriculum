package frc.robot;

// ============================================================
// RANK:        Robot Diamond: Simple Motor Subsystem
// STEPS HERE:  1, 3
// GUIDE:       https://claude.ai/code/artifact/5fdfb435-43a4-4db4-90f5-c843171497ee  (Robot track > Diamond tab)
// ============================================================

public final class Constants {

    public static final int MOTOR_CAN_ID = 3;
    public static final int DRIVER_CONTROLLER_PORT = 0;
    public static final double MOTOR_SPEED = 0.3;
    public static final int LIMIT_SWITCH_PORT = 11;
    public static final double DEADBAND = 0.1;

}

    // STEP 1 (continued from SimpleMotorSubsystem.java): bring your Platinum numbers across
    // WHAT:       Copy the constants your Platinum code used — the motor's CAN ID, the
    //             controller port, the motor speed — from
    //             students/<your-username>/robot/platinum, and add them here.
    // WHY:        Same reason as every other rank: one place to change a number. You are
    //             carrying your own work forward, not starting over.
    // CONCEPTS:   public static final, configuration in one place
    // DONE WHEN:  no CAN ID or port number appears anywhere outside this file.

    // STEP 3 (continued from SimpleMotorSubsystem.java): the limit switch channel
    // WHAT:       Add the DIO channel number your limit switch is plugged into. Ask a lead
    //             which channel the bench setup uses.
    // WHY:        DIO channels are physical ports on the roboRIO. Wrong number, wrong port,
    //             and your limit switch silently never triggers — which is the most dangerous
    //             kind of wrong, because the code looks fine.
    // CONCEPTS:   Digital inputs, DIO channels, configuration in one place
    // DONE WHEN:  the subsystem builds its DigitalInput from this constant.

    // You will also want a deadband constant for step 8. Add it here rather than typing the
    // number into the lambda.
    
