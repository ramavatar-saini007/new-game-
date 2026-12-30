package Application;

import Runtime.MMFRuntime;
import Services.CServices;
import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;

/* JADX INFO: loaded from: classes4.dex */
public class CJoystickAcc {
    private static double DEADRANGE = 0.1d;
    public CRunApp app;
    private SensorManager manager;
    private double x_axis;
    private double y_axis;
    public int joystick = 0;
    private double[] direct = new double[3];
    private double[] filtered = new double[3];
    private double[] instant = new double[3];
    private float nominalG = 9.8f;
    private SensorEventListener accelerometerListener = new SensorEventListener() { // from class: Application.CJoystickAcc.1
        @Override // android.hardware.SensorEventListener
        public void onSensorChanged(SensorEvent e) {
            CServices.filterAccelerometer(e, CJoystickAcc.this.direct, CJoystickAcc.this.filtered, CJoystickAcc.this.instant, CJoystickAcc.this.nominalG);
            CJoystickAcc.this.x_axis = CJoystickAcc.this.filtered[0];
            CJoystickAcc.this.y_axis = CJoystickAcc.this.filtered[1];
            CJoystickAcc.this.joystick = 0;
            if (CJoystickAcc.this.x_axis < (-CJoystickAcc.DEADRANGE)) {
                CJoystickAcc.this.joystick |= 4;
            }
            if (CJoystickAcc.this.x_axis > CJoystickAcc.DEADRANGE) {
                CJoystickAcc.this.joystick |= 8;
            }
            if (CJoystickAcc.this.y_axis < (-CJoystickAcc.DEADRANGE)) {
                CJoystickAcc.this.joystick |= 2;
            }
            if (CJoystickAcc.this.y_axis > CJoystickAcc.DEADRANGE) {
                CJoystickAcc.this.joystick |= 1;
            }
        }

        @Override // android.hardware.SensorEventListener
        public void onAccuracyChanged(Sensor sensor, int accuracy) {
        }
    };

    public CJoystickAcc(CRunApp app) {
        this.manager = null;
        this.manager = (SensorManager) MMFRuntime.inst.getSystemService("sensor");
        if (this.manager != null) {
            this.manager.registerListener(this.accelerometerListener, this.manager.getDefaultSensor(1), 1);
        }
    }

    public void deactivate() {
        if (this.accelerometerListener == null) {
            return;
        }
        this.manager.unregisterListener(this.accelerometerListener);
        this.accelerometerListener = null;
    }
}
