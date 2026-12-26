package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import android.util.Log;
import com.google.android.gms.dynamite.descriptors.com.google.android.gms.ads.dynamite.ModuleDescriptor;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class lx0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final nx0 f10376a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f10377b = true;

    public lx0(nx0 nx0Var) {
        this.f10376a = nx0Var;
    }

    public static lx0 a(Context context, String str) {
        nx0 mx0Var;
        try {
            try {
                try {
                    IBinder iBinderB = f9.d.c(context, f9.d.f21671b, ModuleDescriptor.MODULE_ID).b("com.google.android.gms.gass.internal.clearcut.GassDynamiteClearcutLogger");
                    if (iBinderB == null) {
                        mx0Var = null;
                    } else {
                        IInterface iInterfaceQueryLocalInterface = iBinderB.queryLocalInterface("com.google.android.gms.gass.internal.clearcut.IGassClearcut");
                        mx0Var = iInterfaceQueryLocalInterface instanceof nx0 ? (nx0) iInterfaceQueryLocalInterface : new mx0(iBinderB, "com.google.android.gms.gass.internal.clearcut.IGassClearcut", 0);
                    }
                    mx0Var.c3(new e9.b(context), str);
                    Log.i("GASS", "GassClearcutLogger Initialized.");
                    return new lx0(mx0Var);
                } catch (Exception e10) {
                    throw new xw0(e10);
                }
            } catch (RemoteException | xw0 | NullPointerException | SecurityException unused) {
                Log.d("GASS", "Cannot dynamite load clearcut");
                return new lx0(new ox0());
            }
        } catch (Exception e11) {
            throw new xw0(e11);
        }
    }
}
