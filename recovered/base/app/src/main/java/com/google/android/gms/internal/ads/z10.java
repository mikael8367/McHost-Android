package com.google.android.gms.internal.ads;

import android.app.Activity;
import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class z10 implements of {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f15511a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final dl0 f15512b;

    public z10(Context context, a8.a aVar) {
        int i4;
        dl0 dl0Var;
        this.f15511a = context;
        ul ulVar = yl.L3;
        v7.r rVar = v7.r.f34166e;
        int iIntValue = ((Integer) rVar.f34169c.a(ulVar)).intValue();
        int i10 = 4;
        if (iIntValue != 1) {
            i4 = iIntValue != 3 ? 3 : 4;
        } else {
            i4 = 2;
        }
        ez0 ez0VarD = fz0.D();
        float fFloatValue = ((Float) rVar.f34169c.a(yl.S3)).floatValue();
        ez0VarD.c();
        ((fz0) ez0VarD.f6964b).F(fFloatValue);
        fz0 fz0Var = (fz0) ez0VarD.e();
        gz0 gz0VarG = hz0.G();
        boolean zBooleanValue = ((Boolean) rVar.f34169c.a(yl.T3)).booleanValue();
        gz0VarG.c();
        ((hz0) gz0VarG.f6964b).I(zBooleanValue);
        long jLongValue = ((Long) rVar.f34169c.a(yl.V3)).longValue();
        gz0VarG.c();
        ((hz0) gz0VarG.f6964b).J(jLongValue);
        hz0 hz0Var = (hz0) gz0VarG.e();
        az0 az0VarP0 = bz0.p0();
        az0VarP0.c();
        ((bz0) az0VarP0.f6964b).O(i4);
        int iIntValue2 = ((Integer) rVar.f34169c.a(yl.M3)).intValue();
        if (iIntValue2 == 1) {
            i10 = 2;
        } else if (iIntValue2 != 3) {
            i10 = 3;
        }
        az0VarP0.c();
        ((bz0) az0VarP0.f6964b).P(i10);
        String str = aVar.f274a;
        az0VarP0.c();
        ((bz0) az0VarP0.f6964b).C(str);
        az0VarP0.c();
        ((bz0) az0VarP0.f6964b).Q(3);
        boolean zBooleanValue2 = ((Boolean) rVar.f34169c.a(yl.s3)).booleanValue();
        az0VarP0.c();
        ((bz0) az0VarP0.f6964b).z(zBooleanValue2);
        boolean zBooleanValue3 = ((Boolean) rVar.f34169c.a(yl.W3)).booleanValue();
        az0VarP0.c();
        ((bz0) az0VarP0.f6964b).A(zBooleanValue3);
        boolean zBooleanValue4 = ((Boolean) rVar.f34169c.a(yl.X3)).booleanValue();
        az0VarP0.c();
        ((bz0) az0VarP0.f6964b).B(zBooleanValue4);
        boolean zBooleanValue5 = ((Boolean) rVar.f34169c.a(yl.Y3)).booleanValue();
        az0VarP0.c();
        ((bz0) az0VarP0.f6964b).K(zBooleanValue5);
        boolean z2 = ((Integer) rVar.f34169c.a(yl.I3)).intValue() == -1;
        az0VarP0.c();
        ((bz0) az0VarP0.f6964b).I(z2);
        long jIntValue = ((Integer) rVar.f34169c.a(yl.K3)).intValue();
        az0VarP0.c();
        ((bz0) az0VarP0.f6964b).H(jIntValue);
        long jLongValue2 = ((Long) rVar.f34169c.a(yl.U3)).longValue();
        az0VarP0.c();
        ((bz0) az0VarP0.f6964b).F(jLongValue2);
        long jIntValue2 = ((Integer) rVar.f34169c.a(yl.J3)).intValue();
        az0VarP0.c();
        ((bz0) az0VarP0.f6964b).E(jIntValue2);
        az0VarP0.c();
        ((bz0) az0VarP0.f6964b).D(fz0Var);
        az0VarP0.c();
        ((bz0) az0VarP0.f6964b).G(hz0Var);
        boolean zBooleanValue6 = ((Boolean) rVar.f34169c.a(yl.B4)).booleanValue();
        az0VarP0.c();
        ((bz0) az0VarP0.f6964b).J(zBooleanValue6);
        bz0 bz0Var = (bz0) az0VarP0.e();
        jy jyVar = ky.f9963a;
        synchronized (dl0.f7311c) {
            try {
                if (dl0.f7312d == null) {
                    dl0.f7312d = new dl0(context, jyVar, bz0Var);
                }
                dl0Var = dl0.f7312d;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        this.f15512b = dl0Var;
        zz0 zz0Var = ((zy0) dl0Var.f7314b).f15853a;
        synchronized (zz0Var) {
            try {
                if (zz0Var.f15874e != null) {
                    return;
                }
                Set set = (Set) zz0Var.f15871b.zzb();
                ArrayList arrayList = new ArrayList(set.size());
                Iterator it = set.iterator();
                while (it.hasNext()) {
                    arrayList.add(((xz0) it.next()).zza());
                }
                a41 a41Var = (a41) zz0Var.f15873d.zzb();
                r91 r91VarV = r41.V(r41.Y(arrayList), k6.f9715v, zz0Var.f15872c);
                a41Var.e(2, r91VarV);
                zz0Var.f15874e = r91VarV;
                Iterator it2 = ((Set) zz0Var.f15870a.zzb()).iterator();
                while (it2.hasNext()) {
                    ((xz0) it2.next()).zza();
                }
                if (zz0Var.f15874e != null) {
                } else {
                    throw null;
                }
            } catch (Throwable th3) {
                throw th3;
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.of
    public final void a(int i4, int i10, int i11) {
        a8.f fVar = v7.p.f34156g.f34157a;
        Context context = this.f15511a;
        long j = i11;
        MotionEvent motionEventObtain = MotionEvent.obtain(0L, j, 0, a8.f.b(context, i4), a8.f.s(context.getResources().getDisplayMetrics(), i10), 0);
        dl0 dl0Var = this.f15512b;
        dl0Var.p(motionEventObtain);
        motionEventObtain.recycle();
        MotionEvent motionEventObtain2 = MotionEvent.obtain(0L, j, 2, a8.f.s(context.getResources().getDisplayMetrics(), i4), a8.f.s(context.getResources().getDisplayMetrics(), i10), 0);
        dl0Var.p(motionEventObtain2);
        motionEventObtain2.recycle();
        MotionEvent motionEventObtain3 = MotionEvent.obtain(0L, j, 1, a8.f.s(context.getResources().getDisplayMetrics(), i4), a8.f.s(context.getResources().getDisplayMetrics(), i10), 0);
        dl0Var.p(motionEventObtain3);
        motionEventObtain3.recycle();
    }

    @Override // com.google.android.gms.internal.ads.of
    public final void b(MotionEvent motionEvent) {
        if (motionEvent == null) {
            return;
        }
        this.f15512b.p(motionEvent);
    }

    @Override // com.google.android.gms.internal.ads.of
    public final String c(Context context, String str, View view, Activity activity) {
        return this.f15512b.o(context, str, view);
    }

    @Override // com.google.android.gms.internal.ads.of
    public final String d(Context context) {
        return this.f15512b.n(context);
    }

    @Override // com.google.android.gms.internal.ads.of
    public final void e(StackTraceElement[] stackTraceElementArr) {
        dl0 dl0Var = this.f15512b;
        List listAsList = Arrays.asList(stackTraceElementArr);
        v31 v31Var = ((zy0) dl0Var.f7314b).f15855c.f11514b;
        synchronized (v31Var) {
            ArrayList arrayList = v31Var.f13784a;
            arrayList.clear();
            arrayList.addAll(listAsList);
        }
    }

    @Override // com.google.android.gms.internal.ads.of
    public final String f(Context context) {
        return this.f15512b.n(context);
    }

    @Override // com.google.android.gms.internal.ads.of
    public final String h(Context context, String str, View view) {
        return this.f15512b.o(context, str, view);
    }

    @Override // com.google.android.gms.internal.ads.of
    public final String i(Context context, View view, Activity activity) {
        String string;
        zy0 zy0Var = (zy0) this.f15512b.f7314b;
        oz0 oz0Var = zy0Var.f15857e;
        zz0 zz0Var = zy0Var.f15853a;
        a41 a41Var = zy0Var.f15856d;
        z31 z31VarA = a41Var.a(4);
        boolean z2 = zy0Var.f15863l;
        q91 q91VarT = r41.T(z2 ? r41.a0(zz0Var.a()) : zz0Var.a(), new zr(zy0Var, context, view, activity, 6), da1.f7227a);
        try {
            try {
                try {
                    z31VarA.a();
                    string = (String) q91VarT.get(zy0Var.f15858f, TimeUnit.MILLISECONDS);
                } catch (ExecutionException e10) {
                    Throwable th2 = e10;
                    Throwable cause = th2.getCause();
                    if (cause != null) {
                        th2 = cause;
                    }
                    z31VarA.b(th2);
                    string = Integer.toString(3);
                } catch (Throwable th3) {
                    z31VarA.b(th3);
                    throw th3;
                }
            } catch (InterruptedException e11) {
                Thread.currentThread().interrupt();
                z31VarA.b(e11);
                string = "";
            } catch (TimeoutException unused) {
                if (z2) {
                    q91VarT.cancel(false);
                }
                a41Var.b(57);
                string = Integer.toString(17);
            }
            z31VarA.c();
            oz0Var.zzb();
            return string;
        } catch (Throwable th4) {
            z31VarA.c();
            oz0Var.zzb();
            throw th4;
        }
    }

    @Override // com.google.android.gms.internal.ads.of
    public final void g(View view) {
    }
}
