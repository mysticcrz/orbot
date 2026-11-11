package frc.robot;

import edu.wpi.first.wpilibj.RobotBase;

public final class Constants {
    public static final Mode mode = RobotBase.isReal() ? Mode.REAL:Mode.SIM ;   
    
    public static enum Mode{
        REAL,
        SIM
    }
}
