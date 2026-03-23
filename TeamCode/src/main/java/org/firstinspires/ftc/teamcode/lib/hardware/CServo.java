package org.firstinspires.ftc.teamcode.lib.hardware;

import com.qualcomm.robotcore.hardware.Servo;

public class CServo {
    protected final Servo servo;
    protected double lastPos = -1.0;
    protected Servo.Direction lastDir = null;

    protected final double EPSILON = 0.001;

    public CServo(Servo servo) {
        this.servo = servo;
    }

    public void setPosition(double pos) {
        if (Math.abs(pos - lastPos) > EPSILON) {
            servo.setPosition(pos);
            lastPos = pos;
        }
    }

    public void setDirection(Servo.Direction direction) {
        if (direction != lastDir) {
            servo.setDirection(direction);
            lastDir = direction;
        }
    }

    public double getPosition() { return servo.getPosition(); }
    public Servo getInternalServo() { return servo; }
}