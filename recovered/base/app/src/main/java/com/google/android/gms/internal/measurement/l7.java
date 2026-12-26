package com.google.android.gms.internal.measurement;

import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import com.google.android.gms.dynamite.descriptors.com.google.android.gms.measurement.dynamite.ModuleDescriptor;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class l7 extends r7 {
    public final /* synthetic */ Object C;
    public final /* synthetic */ Object D;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f17407e = 3;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Object f17408f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l7(u7 u7Var, Activity activity, q6 q6Var) {
        super(u7Var.f17684a, true);
        this.C = activity;
        this.D = q6Var;
        this.f17408f = u7Var;
    }

    @Override // com.google.android.gms.internal.measurement.r7
    public final void a() {
        Boolean boolValueOf;
        Bundle bundle;
        switch (this.f17407e) {
            case 0:
                try {
                    Context context = (Context) this.C;
                    w8.z.h(context);
                    String strA = x9.w1.a(context);
                    Resources resources = context.getResources();
                    if (TextUtils.isEmpty(strA)) {
                        strA = x9.w1.a(context);
                    }
                    int identifier = resources.getIdentifier("google_analytics_force_disable_updates", "bool", strA);
                    t6 t6VarAsInterface = null;
                    if (identifier == 0) {
                        boolValueOf = null;
                    } else {
                        try {
                            boolValueOf = Boolean.valueOf(resources.getBoolean(identifier));
                        } catch (Resources.NotFoundException unused) {
                            boolValueOf = null;
                        }
                    }
                    v7 v7Var = (v7) this.f17408f;
                    boolean z2 = boolValueOf == null || !boolValueOf.booleanValue();
                    v7Var.getClass();
                    try {
                        t6VarAsInterface = s6.asInterface(f9.d.c(context, z2 ? f9.d.f21673d : f9.d.f21672c, ModuleDescriptor.MODULE_ID).b("com.google.android.gms.measurement.internal.AppMeasurementDynamiteService"));
                    } catch (f9.a e10) {
                        v7Var.d(e10, true, false);
                    }
                    v7Var.f17718f = t6VarAsInterface;
                    if (v7Var.f17718f != null) {
                        int iA = f9.d.a(context, ModuleDescriptor.MODULE_ID);
                        int iD = f9.d.d(context, ModuleDescriptor.MODULE_ID, false);
                        int iMax = Math.max(iA, iD);
                        boolean z8 = Boolean.TRUE.equals(boolValueOf) || iD < iA;
                        long j = iMax;
                        v7Var.f17719g = j;
                        d7 d7Var = new d7(161000L, j, z8, (Bundle) this.D, x9.w1.a(context));
                        if (v7Var.f17719g < 169) {
                            t6 t6Var = v7Var.f17718f;
                            w8.z.h(t6Var);
                            t6Var.initialize(new e9.b(context), d7Var, this.f17601a);
                        } else {
                            t6 t6Var2 = v7Var.f17718f;
                            w8.z.h(t6Var2);
                            t6Var2.initializeWithElapsedTime(new e9.b(context), d7Var, this.f17601a, this.f17602b);
                        }
                    } else {
                        Log.w("FA", "Failed to connect to measurement client.");
                    }
                } catch (Exception e11) {
                    ((v7) this.f17408f).d(e11, true, false);
                    return;
                }
                break;
            case 1:
                t6 t6Var3 = ((v7) this.f17408f).f17718f;
                w8.z.h(t6Var3);
                t6Var3.getMaxUserProperties((String) this.C, (q6) this.D);
                break;
            case 2:
                Bundle bundle2 = (Bundle) this.D;
                if (bundle2 != null) {
                    bundle = new Bundle();
                    if (bundle2.containsKey("com.google.app_measurement.screen_service")) {
                        Object obj = bundle2.get("com.google.app_measurement.screen_service");
                        if (obj instanceof Bundle) {
                            bundle.putBundle("com.google.app_measurement.screen_service", (Bundle) obj);
                        }
                    }
                } else {
                    bundle = null;
                }
                t6 t6Var4 = ((u7) this.f17408f).f17684a.f17718f;
                w8.z.h(t6Var4);
                t6Var4.onActivityCreatedByScionActivityInfo(f7.e((Activity) this.C), bundle, this.f17602b);
                break;
            default:
                t6 t6Var5 = ((u7) this.f17408f).f17684a.f17718f;
                w8.z.h(t6Var5);
                t6Var5.onActivitySaveInstanceStateByScionActivityInfo(f7.e((Activity) this.C), (q6) this.D, this.f17602b);
                break;
        }
    }

    @Override // com.google.android.gms.internal.measurement.r7
    public void b() {
        switch (this.f17407e) {
            case 1:
                ((q6) this.D).N2(null);
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l7(u7 u7Var, Bundle bundle, Activity activity) {
        super(u7Var.f17684a, true);
        this.D = bundle;
        this.C = activity;
        this.f17408f = u7Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l7(v7 v7Var, Context context, Bundle bundle) {
        super(v7Var, true);
        this.C = context;
        this.D = bundle;
        this.f17408f = v7Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l7(v7 v7Var, String str, q6 q6Var) {
        super(v7Var, true);
        this.C = str;
        this.D = q6Var;
        Objects.requireNonNull(v7Var);
        this.f17408f = v7Var;
    }
}
