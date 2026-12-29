package com.girafi.minemenu.helper;

import com.mojang.blaze3d.platform.Window;
import net.minecraft.client.Minecraft;

public class AngleHelper {

    public static double getMouseAngle() {
        Minecraft mc = Minecraft.getInstance();
        Window window = mc.getWindow();
        return getRelativeAngle(window.getGuiScaledWidth() * 0.5D, window.getGuiScaledHeight() * 0.5D, mc.mouseHandler.getScaledXPos(window), mc.mouseHandler.getScaledYPos(window));
    }

    private static double getRelativeAngle(double originX, double originY, double x, double y) {
        double angle = -Math.toDegrees(Math.atan2(x - originX, y - originY));

        return correctAngle(angle);
    }

    public static double correctAngle(double angle) {
        if (angle < 0) {
            angle += 360;
        } else if (angle > 360) {
            angle -= 360;
        }
        return angle;
    }
}