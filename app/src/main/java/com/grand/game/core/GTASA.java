package com.grand.game.core;

import android.os.Bundle;
import com.wardrumstudios.utils.WarMedia;

public class GTASA extends WarMedia {
    public static GTASA gtasaSelf = null;
    private boolean once = false;

    static {
        try {
            System.loadLibrary("ImmEmulatorJ");
        } catch (ExceptionInInitializerError | UnsatisfiedLinkError e) {
        }
        System.loadLibrary("GTASA");
        System.loadLibrary("samp");
    }

    @Override
    public void onCreate(Bundle bundle) {
        if (!once) {
            once = true;
        }
        gtasaSelf = this;
        wantsMultitouch = true;
        wantsAccelerometer = true;
        super.onCreate(bundle);
    }
}
