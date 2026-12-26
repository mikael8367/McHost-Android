package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.Binder;
import com.unity3d.ads.gatewayclient.CommonGatewayClient;
import java.util.AbstractCollection;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class rs0 implements Runnable {
    public static final Object F = new Object();
    public static final Object G = new Object();
    public static final Object H = new Object();
    public static Boolean I;
    public final AbstractCollection C;
    public final y10 D;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f12512a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final a8.a f12513b;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f12516e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final fe0 f12517f;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final vs0 f12514c = ys0.A();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public String f12515d = "";
    public boolean E = false;

    public rs0(Context context, a8.a aVar, fe0 fe0Var, mr mrVar, y10 y10Var) {
        this.f12512a = context;
        this.f12513b = aVar;
        this.f12517f = fe0Var;
        this.D = y10Var;
        if (((Boolean) v7.r.f34166e.f34169c.a(yl.f15186ra)).booleanValue()) {
            this.C = z7.d0.H();
        } else {
            s61 s61Var = v61.f13811b;
            this.C = r71.f12346e;
        }
    }

    public static boolean a() {
        boolean zBooleanValue;
        synchronized (F) {
            try {
                if (I == null) {
                    if (((Boolean) xm.f14592b.o()).booleanValue()) {
                        I = Boolean.valueOf(Math.random() < ((Double) xm.f14591a.o()).doubleValue());
                    } else {
                        I = Boolean.FALSE;
                    }
                }
                zBooleanValue = I.booleanValue();
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return zBooleanValue;
    }

    public final void b(os0 os0Var) {
        ky.f9963a.k(new cr0(1, this, os0Var));
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte[] bArrB;
        if (a()) {
            Object obj = G;
            synchronized (obj) {
                try {
                    if (((ys0) this.f12514c.f6964b).z() == 0) {
                        return;
                    }
                    try {
                        synchronized (obj) {
                            vs0 vs0Var = this.f12514c;
                            bArrB = ((ys0) vs0Var.e()).b();
                            vs0Var.c();
                            ((ys0) vs0Var.f6964b).C();
                        }
                        xh0 xh0Var = new xh0((String) v7.r.f34166e.f34169c.a(yl.f15086la), 60000, new HashMap(), bArrB, CommonGatewayClient.HEADER_PROTOBUF);
                        Context context = this.f12512a;
                        String str = this.f12513b.f274a;
                        Binder.getCallingUid();
                        new zq0(20, context, str, (Object) null).q(xh0Var);
                    } catch (Exception e10) {
                        if ((e10 instanceof ug0) && ((ug0) e10).f13585a == 3) {
                            return;
                        }
                        u7.k.C.f33314h.e("CuiMonitor.sendCuiPing", e10);
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
    }
}
