package com.google.android.gms.internal.ads;

import android.content.Context;
import com.google.common.util.concurrent.ListenableFuture;
import com.unity3d.ads.gatewayclient.CommonGatewayClient;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Random;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class d01 implements a01, xz0, j01 {

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final dh f7072u;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f7073a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final oz0 f7074b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ExecutorService f7075c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final nz0 f7076d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f7077e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f7078f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final long f7079g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final long f7080h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final double f7081i;
    public final String j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final long f7082k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final AtomicBoolean f7083l = new AtomicBoolean(false);

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final Object f7084m = new Object();

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final Object f7085n = new Object();

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final Object f7086o = new Object();

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final od f7087p = pd.z();

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final ArrayList f7088q = new ArrayList();

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public boolean f7089r = false;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final HashMap f7090s = new HashMap();

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final int f7091t;

    static {
        ch chVarZ = dh.z();
        chVarZ.c();
        ((dh) chVarZ.f6964b).A(17);
        f7072u = (dh) chVarZ.e();
    }

    public d01(Context context, oz0 oz0Var, ExecutorService executorService, nz0 nz0Var, Random random, String str, long j, long j10, double d10, String str2, int i4, long j11) {
        this.f7073a = context;
        this.f7074b = oz0Var;
        this.f7075c = executorService;
        this.f7076d = nz0Var;
        this.f7078f = str;
        this.f7079g = j;
        this.f7080h = j10;
        this.f7081i = d10;
        this.j = str2;
        this.f7091t = i4;
        this.f7082k = j11;
        this.f7077e = random.nextDouble() < d10;
    }

    public final void a(int i4, long j, Throwable th2, String str) {
        long jLongValue;
        if (this.f7077e) {
            synchronized (this.f7085n) {
                try {
                    ArrayList arrayList = this.f7088q;
                    synchronized (this.f7086o) {
                        try {
                            HashMap map = this.f7090s;
                            Integer numValueOf = Integer.valueOf(i4);
                            Long l10 = (Long) map.get(numValueOf);
                            if (l10 == null) {
                                l10 = 0L;
                            }
                            jLongValue = 1 + l10.longValue();
                            map.put(numValueOf, Long.valueOf(jLongValue));
                        } catch (Throwable th3) {
                            throw th3;
                        }
                    }
                    arrayList.add(new b01(i4, j, th2, str, jLongValue));
                    if (!this.f7089r) {
                        this.f7089r = true;
                        this.f7074b.a(new c01(this, 1), this.f7080h);
                    }
                } catch (Throwable th4) {
                    throw th4;
                }
            }
        }
    }

    public final void b(pd pdVar) {
        try {
            jh jhVarZ = kh.z();
            dh dhVar = f7072u;
            jhVarZ.c();
            ((kh) jhVarZ.f6964b).B(dhVar);
            hh hhVarZ = ih.z();
            hhVarZ.c();
            ((ih) hhVarZ.f6964b).A(pdVar);
            ih ihVar = (ih) hhVarZ.e();
            jhVarZ.c();
            ((kh) jhVarZ.f6964b).A(ihVar);
            kh khVar = (kh) jhVarZ.e();
            nz0 nz0Var = this.f7076d;
            String str = this.f7078f;
            byte[] bArrB = khVar.b();
            String str2 = CommonGatewayClient.HEADER_PROTOBUF;
            nz0Var.getClass();
            cf.nh.i(new hx0(nz0Var, str, true, str2, bArrB));
        } catch (RuntimeException unused) {
        }
    }

    @Override // com.google.android.gms.internal.ads.xz0
    public final ListenableFuture zza() {
        db1 db1Var = new db1(Executors.callable(new c01(this, 0), null));
        this.f7075c.execute(db1Var);
        return db1Var;
    }
}
