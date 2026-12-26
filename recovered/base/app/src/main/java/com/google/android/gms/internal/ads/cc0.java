package com.google.android.gms.internal.ads;

import android.content.Context;
import android.view.View;
import android.view.WindowManager;
import android.widget.FrameLayout;
import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class cc0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final yd0 f6849a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final kd0 f6850b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public ac0 f6851c = null;

    public cc0(yd0 yd0Var, kd0 kd0Var) {
        this.f6849a = yd0Var;
        this.f6850b = kd0Var;
    }

    public static final int b(int i4, Context context, String str) {
        try {
            i4 = Integer.parseInt(str);
        } catch (NumberFormatException unused) {
        }
        a8.f fVar = v7.p.f34156g.f34157a;
        return a8.f.b(context, i4);
    }

    public final View a(FrameLayout frameLayout, WindowManager windowManager) {
        u00 u00VarA = this.f6849a.a(v7.e3.e(), null, null);
        u00VarA.B().setVisibility(4);
        u00VarA.B().setContentDescription("policy_validator");
        u00VarA.C0("/sendMessageToSdk", new jp(this, 9));
        u00VarA.C0("/hideValidatorOverlay", new zb0(this, windowManager, frameLayout));
        u00VarA.C0("/open", new bq(null, null, null, null, null, null, null));
        WeakReference weakReference = new WeakReference(u00VarA);
        zb0 zb0Var = new zb0(this, frameLayout, windowManager);
        kd0 kd0Var = this.f6850b;
        kd0Var.b("/loadNativeAdPolicyViolations", new sa0(kd0Var, weakReference, "/loadNativeAdPolicyViolations", zb0Var));
        kd0Var.b("/showValidatorOverlay", new sa0(kd0Var, new WeakReference(u00VarA), "/showValidatorOverlay", np.C));
        return u00VarA.B();
    }
}
