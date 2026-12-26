package com.google.android.play.core.hsdp.service;

import android.content.Context;
import android.content.res.Configuration;
import android.util.AttributeSet;
import android.widget.FrameLayout;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class HsdpLoadingPanelContainer extends FrameLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Runnable f18184a;

    public HsdpLoadingPanelContainer(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        Runnable runnable = this.f18184a;
        if (runnable != null) {
            removeCallbacks(runnable);
            post(this.f18184a);
        }
    }

    public void setOnConfigurationChangedListener(Runnable runnable) {
        this.f18184a = runnable;
    }
}
