package org.firstinspires.ftc.teamcode.lib.pid;

public class PIDFController extends PIDController {
    public double kG = 0;   // Gravity (Linear)
    public double kCos = 0; // Gravity (Angular/Arm)
    public double kS = 0;   // Static Friction (Stiction)
    public double kV = 0;   // Velocity (Target-based)

    public PIDFController(double kP, double kI, double kD) {
        super(kP, kI, kD);
    }

    /**
     * @param current The current position (ticks/degrees)
     * @param armAngle Only required if using kCos (Radians)
     */
    public double calculate(double current, double armAngle) {
        double pidOut = super.calculate(current);
        
        // --- FEEDFORWARD MODELS ---
        
        // 1. Static Friction: Jumps the motor past mechanical resistance
        double ffStatic = Math.signum(target - current) * kS;
        
        // 2. Linear Gravity: Holds a vertical lift up
        double ffGravity = kG;
        
        // 3. Angular Gravity: kCos * Cosine of arm angle
        double ffArm = Math.cos(armAngle) * kCos;
        
        // 4. Velocity FF: Based on the target (useful for flywheels)
        double ffVelocity = target * kV;

        return pidOut + ffStatic + ffGravity + ffArm + ffVelocity;
    }

    @Override
    public double calculate(double current) {
        return calculate(current, 0);
    }
}