package com.google.android.gms.internal.ads;

import android.content.ContentResolver;
import android.content.Context;
import android.provider.Settings;
import com.google.common.util.concurrent.ListenableFuture;
import java.io.IOException;
import java.util.Objects;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class po0 implements ho0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f11717a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ScheduledExecutorService f11718b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Executor f11719c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f11720d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f11721e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final mr f11722f;

    public po0(mr mrVar, Context context, ScheduledExecutorService scheduledExecutorService, jy jyVar, int i4, boolean z2, boolean z8) {
        this.f11722f = mrVar;
        this.f11717a = context;
        this.f11718b = scheduledExecutorService;
        this.f11719c = jyVar;
        this.f11720d = z2;
        this.f11721e = z8;
    }

    @Override // com.google.android.gms.internal.ads.ho0
    public final ListenableFuture zza() {
        my myVar = new my();
        a8.f fVar = v7.p.f34156g.f34157a;
        v8.f fVar2 = v8.f.f34210b;
        Context context = this.f11717a;
        int iD = fVar2.d(context, 12451000);
        if (iD == 0 || iD == 2) {
            ky.f9963a.execute(new pa.k0(this.f11722f, context, myVar));
        }
        ga1 ga1VarS = ga1.s(myVar);
        final int i4 = 1;
        y41 y41Var = new y41(this) { // from class: com.google.android.gms.internal.ads.oo0

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ po0 f11381b;

            {
                this.f11381b = this;
            }

            /* JADX WARN: Code duplicated, block: B:32:0x0062 A[EXC_TOP_SPLITTER, SYNTHETIC] */
            /* JADX WARN: Code duplicated, block: B:34:0x0038 A[EXC_TOP_SPLITTER, SYNTHETIC] */
            @Override // com.google.android.gms.internal.ads.y41
            public final Object apply(Object obj) {
                switch (i4) {
                    case 0:
                        po0 po0Var = this.f11381b;
                        po0Var.getClass();
                        a8.f fVar3 = v7.p.f34156g.f34157a;
                        ContentResolver contentResolver = po0Var.f11717a.getContentResolver();
                        return new em0(2, null, contentResolver == null ? null : Settings.Secure.getString(contentResolver, "android_id"), new qy0());
                    default:
                        po0 po0Var2 = this.f11381b;
                        t7.a aVar = (t7.a) obj;
                        qy0 qy0Var = new qy0();
                        if (po0Var2.f11720d) {
                            if (((Boolean) v7.r.f34166e.f34169c.a(yl.f15129o4)).booleanValue()) {
                                Context context2 = po0Var2.f11717a;
                                uy0 uy0VarF = uy0.f(context2);
                                Objects.requireNonNull(aVar);
                                String str = aVar.f32862a;
                                Objects.requireNonNull(str);
                                String packageName = context2.getPackageName();
                                long jLongValue = ((Long) v7.r.f34166e.f34169c.a(yl.f15214t4)).longValue();
                                boolean z2 = po0Var2.f11721e;
                                uy0VarF.getClass();
                                synchronized (uy0.class) {
                                    qy0Var = uy0VarF.a(str, packageName, jLongValue, z2);
                                }
                            }
                        } else {
                            if (((Boolean) v7.r.f34166e.f34169c.a(yl.f15113n4)).booleanValue()) {
                                try {
                                    Context context3 = po0Var2.f11717a;
                                    uy0 uy0VarF2 = uy0.f(context3);
                                    Objects.requireNonNull(aVar);
                                    String str2 = aVar.f32862a;
                                    Objects.requireNonNull(str2);
                                    String packageName2 = context3.getPackageName();
                                    long jLongValue2 = ((Long) v7.r.f34166e.f34169c.a(yl.f15214t4)).longValue();
                                    boolean z8 = po0Var2.f11721e;
                                    uy0VarF2.getClass();
                                    synchronized (uy0.class) {
                                        break;
                                    }
                                    qy0Var = uy0VarF2.a(str2, packageName2, jLongValue2, z8);
                                } catch (IOException | IllegalArgumentException e10) {
                                    u7.k.C.f33314h.d("AdIdInfoSignalSource.getPaidV1", e10);
                                    qy0Var = new qy0();
                                }
                            }
                        }
                        return new em0(2, aVar, null, qy0Var);
                }
            }
        };
        Executor executor = this.f11719c;
        final int i10 = 0;
        return r41.N((ga1) r41.R(r41.V(ga1VarS, y41Var, executor), ((Long) v7.r.f34166e.f34169c.a(yl.P1)).longValue(), TimeUnit.MILLISECONDS, this.f11718b), Throwable.class, new y41(this) { // from class: com.google.android.gms.internal.ads.oo0

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ po0 f11381b;

            {
                this.f11381b = this;
            }

            /* JADX WARN: Code duplicated, block: B:32:0x0062 A[EXC_TOP_SPLITTER, SYNTHETIC] */
            /* JADX WARN: Code duplicated, block: B:34:0x0038 A[EXC_TOP_SPLITTER, SYNTHETIC] */
            @Override // com.google.android.gms.internal.ads.y41
            public final Object apply(Object obj) {
                switch (i10) {
                    case 0:
                        po0 po0Var = this.f11381b;
                        po0Var.getClass();
                        a8.f fVar3 = v7.p.f34156g.f34157a;
                        ContentResolver contentResolver = po0Var.f11717a.getContentResolver();
                        return new em0(2, null, contentResolver == null ? null : Settings.Secure.getString(contentResolver, "android_id"), new qy0());
                    default:
                        po0 po0Var2 = this.f11381b;
                        t7.a aVar = (t7.a) obj;
                        qy0 qy0Var = new qy0();
                        if (po0Var2.f11720d) {
                            if (((Boolean) v7.r.f34166e.f34169c.a(yl.f15129o4)).booleanValue()) {
                                Context context3 = po0Var2.f11717a;
                                uy0 uy0VarF2 = uy0.f(context3);
                                Objects.requireNonNull(aVar);
                                String str2 = aVar.f32862a;
                                Objects.requireNonNull(str2);
                                String packageName2 = context3.getPackageName();
                                long jLongValue2 = ((Long) v7.r.f34166e.f34169c.a(yl.f15214t4)).longValue();
                                boolean z8 = po0Var2.f11721e;
                                uy0VarF2.getClass();
                                synchronized (uy0.class) {
                                    qy0Var = uy0VarF2.a(str2, packageName2, jLongValue2, z8);
                                }
                            }
                        } else {
                            if (((Boolean) v7.r.f34166e.f34169c.a(yl.f15113n4)).booleanValue()) {
                                try {
                                    Context context4 = po0Var2.f11717a;
                                    uy0 uy0VarF3 = uy0.f(context4);
                                    Objects.requireNonNull(aVar);
                                    String str3 = aVar.f32862a;
                                    Objects.requireNonNull(str3);
                                    String packageName3 = context4.getPackageName();
                                    long jLongValue3 = ((Long) v7.r.f34166e.f34169c.a(yl.f15214t4)).longValue();
                                    boolean z10 = po0Var2.f11721e;
                                    uy0VarF3.getClass();
                                    synchronized (uy0.class) {
                                        break;
                                    }
                                    qy0Var = uy0VarF3.a(str3, packageName3, jLongValue3, z10);
                                } catch (IOException | IllegalArgumentException e10) {
                                    u7.k.C.f33314h.d("AdIdInfoSignalSource.getPaidV1", e10);
                                    qy0Var = new qy0();
                                }
                            }
                        }
                        return new em0(2, aVar, null, qy0Var);
                }
            }
        }, executor);
    }

    @Override // com.google.android.gms.internal.ads.ho0
    public final int zzb() {
        return 40;
    }
}
