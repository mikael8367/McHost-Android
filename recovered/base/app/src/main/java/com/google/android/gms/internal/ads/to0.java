package com.google.android.gms.internal.ads;

import android.content.Context;
import android.content.IntentFilter;
import android.content.pm.PackageManager;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.List;
import java.util.concurrent.Callable;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class to0 implements Callable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f13290a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f13291b;

    public /* synthetic */ to0(na1 na1Var) {
        this.f13290a = 0;
        na1 na1Var2 = na1.f10830b;
        this.f13291b = na1Var;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() throws PackageManager.NameNotFoundException {
        Object objApply;
        Object objH;
        boolean z2 = false;
        Object obj = null;
        switch (this.f13290a) {
            case 0:
                String str = (String) ((na1) this.f13291b).f10832a;
                na1 na1Var = na1.f10830b;
                return new in0(1, str, obj);
            case 1:
                return new tn0((List) ((rm0) this.f13291b).f12451c, 3);
            case 2:
                ((as0) this.f13291b).mo32zza();
                return null;
            case 3:
                Context context = (Context) ((hx) this.f13291b).f8821b;
                return r41.c(context, context.getPackageName(), Integer.toString(context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionCode));
            case 4:
                vz0 vz0Var = (vz0) this.f13291b;
                synchronized (vz0Var) {
                    try {
                        FileInputStream fileInputStream = new FileInputStream(vz0Var.f14014a);
                        try {
                            objH = vz0Var.f14016c.h(fileInputStream);
                            fileInputStream.close();
                        } catch (Throwable th2) {
                            try {
                                fileInputStream.close();
                                break;
                            } catch (Throwable th3) {
                                th2.addSuppressed(th3);
                            }
                            throw th2;
                        }
                    } catch (tz0 e10) {
                        objApply = vz0Var.f14017d.apply(e10);
                        return objApply;
                    } catch (FileNotFoundException unused) {
                        objApply = vz0Var.f14016c.zzc();
                        return objApply;
                    } catch (IOException e11) {
                        objApply = vz0Var.f14017d.apply(new tz0(e11));
                        return objApply;
                    }
                }
                return objH;
            case 5:
                o01 o01Var = (o01) this.f13291b;
                ((u01) o01Var.f11077c.zzb()).a();
                ((e11) o01Var.f11076b.zzb()).a();
                return null;
            case 6:
                return ((jt1) this.f13291b).zzb();
            case 7:
                r31 r31Var = (r31) this.f13291b;
                pv pvVar = new pv(r31Var, 12);
                synchronized (r31Var) {
                    a41 a41Var = r31Var.f12293b;
                    r91 r91VarV = r41.V(cf.nh.i(new u50(16, r31Var.f12292a, r31Var.f12294c, z2)), pvVar, r31Var.f12295d);
                    a41Var.e(52, r91VarV);
                    r31Var.f12297f = r91VarV;
                    break;
                }
                return "";
            default:
                x31 x31Var = (x31) this.f13291b;
                x31Var.getClass();
                IntentFilter intentFilter = new IntentFilter();
                intentFilter.addAction("android.intent.action.USER_PRESENT");
                intentFilter.addAction("android.intent.action.SCREEN_OFF");
                x31Var.f14420a.registerReceiver(x31Var, intentFilter);
                return null;
        }
    }

    public /* synthetic */ to0(Object obj, int i4) {
        this.f13290a = i4;
        this.f13291b = obj;
    }
}
