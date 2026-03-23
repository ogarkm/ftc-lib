package org.firstinspires.ftc.teamcode.lib.pid;

public class PDController extends PController {
    public double kD;
    protected double lastError = 0;
    protected double lastDerivative = 0;
    
    public double lowPassCoeff = 0.0; 

    public PDController(double kP, double kD) {
        super(kP);
        this.kD = kD;
    }

    @Override
    public double calculate(double current) {
        double error = target - current;
        double dt = dtTimer.seconds();
        dtTimer.reset();

        if (!hasRun || dt == 0) {
            hasRun = true;
            lastError = error;
            return super.calculate(current);
        }

        double rawDerivative = (error - lastError) / dt;
        
        // Low-Pass Filter: smooths out noisy encoder data
        double filteredDerivative = (lowPassCoeff * lastDerivative) + ((1 - lowPassCoeff) * rawDerivative);
        
        lastError = error;
        lastDerivative = filteredDerivative;

        double out = (error * kP) + (filteredDerivative * kD);
        return out * getVoltageMultiplier();
    }
}