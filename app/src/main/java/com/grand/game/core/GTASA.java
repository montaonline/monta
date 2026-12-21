package com.grand.game.core;

import android.content.Intent;
import android.content.res.Configuration;
import android.os.Bundle;
import android.view.KeyEvent;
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
        if (!once) once = true;
        gtasaSelf = this;
        wantsMultitouch = true;
        wantsAccelerometer = true;
        super.onCreate(bundle);
    }

    @Override
    public void onDestroy() { super.onDestroy(); }
    @Override
    public boolean onKeyDown(int i, KeyEvent keyEvent) { return super.onKeyDown(i, keyEvent); }
    @Override
    public void onPause() { super.onPause(); }
    @Override
    public void onRestart() { super.onRestart(); }
    @Override
    public void onResume() { super.onResume(); }
    @Override
    public void onStart() { super.onStart(); }
    @Override
    public void onStop() { super.onStop(); }
}
