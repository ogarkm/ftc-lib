package org.firstinspires.ftc.teamcode.lib.hardware;

import com.qualcomm.robotcore.hardware.PwmControl;
import com.qualcomm.robotcore.hardware.ServoImplEx;

public class CServoEx extends CServo {
    private final ServoImplEx servoEx;
    private boolean lastPwmEnabled = true;

    public CServoEx(ServoImplEx servo) {
        super(servo);
        this.servoEx = servo;
    }

    public void setPwmEnable(boolean enable) {
        if (enable != lastPwmEnabled) {
            if (enable) servoEx.setPwmEnable();
            else servoEx.setPwmDisable();
            lastPwmEnabled = enable;
        }
    }

    public void setPwmRange(PwmControl.PwmRange range) {
        servoEx.setPwmRange(range);
    }
}