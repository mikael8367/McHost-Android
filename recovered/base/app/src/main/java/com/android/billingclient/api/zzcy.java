package com.android.billingclient.api;

import com.google.android.gms.internal.play_billing.a4;
import com.google.android.gms.internal.play_billing.b4;
import com.google.android.gms.internal.play_billing.c4;
import com.google.android.gms.internal.play_billing.d4;
import com.google.android.gms.internal.play_billing.f4;
import com.google.android.gms.internal.play_billing.w3;
import com.google.android.gms.internal.play_billing.x;
import com.google.android.gms.internal.play_billing.x3;
import com.google.android.gms.internal.play_billing.y3;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class zzcy {
    public static final /* synthetic */ int zza = 0;

    static {
        int i4 = u6.g.f33279z;
    }

    public static String zza(Exception exc) {
        if (exc == null) {
            return null;
        }
        try {
            String simpleName = exc.getClass().getSimpleName();
            String message = exc.getMessage();
            if (message == null) {
                message = "";
            }
            String str = simpleName + ":" + message;
            int i4 = x.f18143a;
            return str.length() > 40 ? str.substring(0, 40) : str;
        } catch (Throwable th2) {
            x.i("BillingLogger", "Unable to get truncated exception info", th2);
            return null;
        }
    }

    public static x3 zzb(c4 c4Var, int i4, BillingResult billingResult, String str, f4 f4Var) {
        try {
            b4 b4VarR = d4.r();
            b4VarR.g(billingResult.getResponseCode());
            String debugMessage = billingResult.getDebugMessage();
            b4VarR.d();
            d4.t((d4) b4VarR.f17894b, debugMessage);
            if (billingResult.getOnPurchasesUpdatedSubResponseCode() != 0) {
                int onPurchasesUpdatedSubResponseCode = billingResult.getOnPurchasesUpdatedSubResponseCode();
                b4VarR.d();
                d4.v((d4) b4VarR.f17894b, onPurchasesUpdatedSubResponseCode);
            }
            if (c4Var != null) {
                b4VarR.f(c4Var);
            }
            if (str != null) {
                b4VarR.d();
                d4.s((d4) b4VarR.f17894b, str);
            }
            w3 w3VarT = x3.t();
            w3VarT.f(b4VarR);
            w3VarT.h(i4);
            if (!f4Var.equals(f4.BROADCAST_ACTION_UNSPECIFIED)) {
                w3VarT.d();
                x3.w((x3) w3VarT.f17894b, f4Var);
            }
            return (x3) w3VarT.b();
        } catch (Throwable th2) {
            x.i("BillingLogger", "Unable to create logging payload", th2);
            return null;
        }
    }

    public static a4 zzc(int i4, f4 f4Var) {
        try {
            y3 y3VarR = a4.r();
            y3VarR.d();
            a4.q((a4) y3VarR.f17894b, i4);
            if (!f4Var.equals(f4.BROADCAST_ACTION_UNSPECIFIED)) {
                y3VarR.d();
                a4.t((a4) y3VarR.f17894b, f4Var);
            }
            return (a4) y3VarR.b();
        } catch (Exception e10) {
            x.i("BillingLogger", "Unable to create logging payload", e10);
            return null;
        }
    }
}
