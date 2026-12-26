package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.Binder;
import android.os.Bundle;
import android.os.Parcel;
import android.os.RemoteException;
import android.util.Pair;
import android.view.View;
import com.google.common.util.concurrent.ListenableFuture;
import java.security.GeneralSecurityException;
import java.security.InvalidAlgorithmParameterException;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class fj implements u7.d, rp0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Object f8021a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object f8022b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object f8023c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Object f8024d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Object f8025e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Object f8026f;

    public fj(u50 u50Var, zq0 zq0Var, u uVar, String str, jy jyVar) {
        this.f8021a = u50Var;
        this.f8022b = zq0Var;
        this.f8023c = uVar;
        this.f8024d = str;
        this.f8026f = jyVar;
    }

    public static vz1 t(dw1 dw1Var, v61 v61Var, vz1 vz1Var, og ogVar) {
        oh ohVarP1 = dw1Var.p1();
        dw1Var.f7445c.b();
        int iU1 = dw1Var.f7444b.U1();
        Object objF = ohVarP1.g() ? null : ohVarP1.f(iU1);
        if (!dw1Var.E1() && !ohVarP1.g()) {
            og ogVarD = ohVarP1.d(iU1, ogVar, false);
            dw1Var.C1();
            String str = zr0.f15760a;
            ogVarD.getClass();
        }
        for (int i4 = 0; i4 < v61Var.size(); i4++) {
            vz1 vz1Var2 = (vz1) v61Var.get(i4);
            if (v(vz1Var2, objF, dw1Var.E1(), dw1Var.b0(), dw1Var.F1())) {
                return vz1Var2;
            }
        }
        if (v61Var.isEmpty() && vz1Var != null && v(vz1Var, objF, dw1Var.E1(), dw1Var.b0(), dw1Var.F1())) {
            return vz1Var;
        }
        return null;
    }

    public static boolean v(vz1 vz1Var, Object obj, boolean z2, int i4, int i10) {
        Object obj2 = vz1Var.f14018a;
        int i11 = vz1Var.f14019b;
        if (!obj2.equals(obj)) {
            return false;
        }
        if (z2) {
            return i11 == i4 && vz1Var.f14020c == i10;
        }
        return i11 == -1 && vz1Var.f14022e == -1;
    }

    public String a() {
        String str = (String) v7.r.f34166e.f34169c.a(yl.Kb);
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.putOpt("objectId", (Long) this.f8021a);
            jSONObject.put("eventCategory", (String) this.f8022b);
            jSONObject.putOpt("event", (String) this.f8023c);
            jSONObject.putOpt("errorCode", (Integer) this.f8024d);
            jSONObject.putOpt("rewardType", (String) this.f8025e);
            jSONObject.putOpt("rewardAmount", (Integer) this.f8026f);
        } catch (JSONException unused) {
            int i4 = z7.z.f37050b;
            a8.m.f("Could not convert parameters to JSON.");
        }
        String string = jSONObject.toString();
        int length = String.valueOf(str).length();
        return s.f0.q(new StringBuilder(String.valueOf(string).length() + length + 14 + 2), str, "(\"h5adsEvent\",", string, ");");
    }

    public void b(int i4) throws InvalidAlgorithmParameterException {
        if (i4 != 16 && i4 != 24 && i4 != 32) {
            throw new InvalidAlgorithmParameterException(String.format("Invalid key size %d; only 16-byte, 24-byte and 32-byte AES keys are supported", Integer.valueOf(i4)));
        }
        this.f8021a = Integer.valueOf(i4);
    }

    public void c(Context context) {
        if (context == null) {
            return;
        }
        synchronized (this.f8023c) {
            try {
                if (((Context) this.f8025e) != null) {
                    return;
                }
                this.f8025e = context.getApplicationContext();
                ul ulVar = yl.f15245v5;
                v7.r rVar = v7.r.f34166e;
                if (((Boolean) rVar.f34169c.a(ulVar)).booleanValue()) {
                    u();
                } else {
                    if (((Boolean) rVar.f34169c.a(yl.f15229u5)).booleanValue()) {
                        u7.k.C.f33313g.i(new ej(this));
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public boolean d(v7.b3 b3Var, String str, r41 r41Var, xl0 xl0Var) {
        qs0 qs0Var;
        zq0 zq0Var = (zq0) this.f8023c;
        rl0 rl0Var = (rl0) zq0Var.f15753c;
        q20 q20Var = (q20) this.f8022b;
        ul ulVar = yl.f15162q3;
        v7.r rVar = v7.r.f34166e;
        if (((Boolean) rVar.f34169c.a(ulVar)).booleanValue()) {
            v7.p.a();
        }
        u7.k kVar = u7.k.C;
        z7.d0 d0Var = kVar.f33309c;
        Context context = (Context) this.f8025e;
        final int i4 = 0;
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        Object[] objArr3 = 0;
        final int i10 = 1;
        if (z7.d0.h(context) && b3Var.O == null) {
            int i11 = z7.z.f37050b;
            a8.m.c("Failed to load the ad because app ID is missing.");
            q20Var.b().execute(new Runnable(this) { // from class: com.google.android.gms.internal.ads.zl0

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public final /* synthetic */ fj f15703b;

                {
                    this.f15703b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    switch (i10) {
                        case 0:
                            ((vl0) ((zq0) this.f15703b.f8023c).f15754d).m(s80.M(6, null, null));
                            break;
                        default:
                            ((vl0) ((zq0) this.f15703b.f8023c).f15754d).m(s80.M(4, null, null));
                            break;
                    }
                }
            });
            return false;
        }
        if (str == null) {
            int i12 = z7.z.f37050b;
            a8.m.c("Ad unit ID should not be null for NativeAdLoader.");
            q20Var.b().execute(new Runnable(this) { // from class: com.google.android.gms.internal.ads.zl0

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public final /* synthetic */ fj f15703b;

                {
                    this.f15703b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    switch (i4) {
                        case 0:
                            ((vl0) ((zq0) this.f15703b.f8023c).f15754d).m(s80.M(6, null, null));
                            break;
                        default:
                            ((vl0) ((zq0) this.f15703b.f8023c).f15754d).m(s80.M(4, null, null));
                            break;
                    }
                }
            });
            return false;
        }
        boolean z2 = b3Var.f34029f;
        iz.s(context, z2);
        if (((Boolean) rVar.f34169c.a(yl.Ca)).booleanValue() && z2) {
            ((gg0) q20Var.D.zzb()).b(true);
        }
        int i13 = ((yl0) r41Var).Q;
        kVar.f33316k.getClass();
        Long lValueOf = Long.valueOf(System.currentTimeMillis());
        Bundle bundleE = tt.e(new Pair("api-call", lValueOf), new Pair("dynamite-enter", lValueOf));
        qq0 qq0Var = (qq0) this.f8021a;
        qq0Var.f12125a = b3Var;
        qq0Var.f12143t = bundleE;
        qq0Var.f12136m = i13;
        rq0 rq0VarA = qq0Var.a();
        ms0 ms0VarD = ms0.d(context, yv0.J(rq0VarA), 8, b3Var);
        v7.v0 v0Var = rq0VarA.f12500o;
        if (v0Var != null) {
            rl0Var.k(v0Var);
        }
        q20 q20Var2 = q20Var.f11837b;
        d70 d70Var = new d70();
        d70Var.f7172a = context;
        d70Var.f7173b = rq0VarA;
        d70 d70Var2 = new d70(d70Var);
        ai.a aVar = new ai.a();
        aVar.b(rl0Var, q20Var.b());
        g90 g90Var = new g90(aVar);
        o20 o20Var = new o20(q20Var2, new ry0((Object) null, 14), new oa0(objArr3 == true ? 1 : 0, (mb0) zq0Var.f15752b, rl0Var.f()), new o90(15), g90Var, d70Var2, new wy0(29), null, null);
        if (((Boolean) xm.f14593c.o()).booleanValue()) {
            qs0Var = (qs0) o20Var.f11117e.zzb();
            qs0Var.i(8);
            qs0Var.c(b3Var.L);
            qs0Var.d(b3Var.I);
        } else {
            qs0Var = null;
        }
        ((br0) q20Var.S.zzb()).a(1);
        jy jyVar = ky.f9963a;
        nn1.c(jyVar);
        ScheduledExecutorService scheduledExecutorService = (ScheduledExecutorService) q20Var.f11841d.zzb();
        c60 c60Var = (c60) o20Var.f11127p.zzb();
        bs0 bs0VarC = c60Var.c(c60Var.b());
        x50 x50Var = new x50(jyVar, scheduledExecutorService, bs0VarC);
        this.f8026f = x50Var;
        bs0VarC.a(new ka1(objArr == true ? 1 : 0, bs0VarC, new oa0(27, (Object) x50Var, (Object) new n8(this, (vf) xl0Var, qs0Var, ms0VarD, o20Var, 5, false), (boolean) (objArr2 == true ? 1 : 0))), jyVar);
        return true;
    }

    @Override // com.google.android.gms.internal.ads.rp0
    public ListenableFuture e(bc0 bc0Var, qp0 qp0Var) {
        synchronized (this) {
            s20 s20VarF = qp0Var.f((pp0) bc0Var.f6536c);
            jp0 jp0Var = new jp0((String) this.f8024d);
            switch (s20VarF.f12592a) {
                case 0:
                    s20VarF.f12595d = jp0Var;
                    break;
                default:
                    s20VarF.f12595d = jp0Var;
                    break;
            }
            c70 c70Var = (c70) s20VarF.c();
            c70Var.zzb();
            c70Var.zzb();
            v7.b3 b3Var = c70Var.zzb().f12490d;
            if (b3Var.O != null || b3Var.T != null) {
                this.f8025e = c70Var;
                return ((u50) this.f8021a).u(bc0Var, qp0Var, c70Var);
            }
            rq0 rq0VarZzb = c70Var.zzb();
            v7.b3 b3Var2 = rq0VarZzb.f12490d;
            String str = rq0VarZzb.f12493g;
            v7.h3 h3Var = rq0VarZzb.f12496k;
            Executor executor = (Executor) this.f8026f;
            return r41.T(ga1.s(((zq0) this.f8022b).o(c70Var)), new qj0(this, bc0Var, new ip0(qp0Var, bc0Var, b3Var2, str, executor, h3Var, null), qp0Var, c70Var, 1), executor);
        }
    }

    public fj f(vr0 vr0Var) {
        return h(new mq(vr0Var, 13));
    }

    public void g(int i4) throws InvalidAlgorithmParameterException {
        if (i4 < 16) {
            throw new InvalidAlgorithmParameterException(String.format("Invalid key size in bytes %d; HMAC key must be at least 16 bytes", Integer.valueOf(i4)));
        }
        this.f8022b = Integer.valueOf(i4);
    }

    public fj h(y91 y91Var) {
        es0 es0Var = (es0) this.f8026f;
        ra1 ra1Var = es0Var.f7710a;
        return new fj(es0Var, this.f8023c, (String) this.f8021a, (ListenableFuture) this.f8022b, (List) this.f8024d, r41.T((ListenableFuture) this.f8025e, y91Var, ra1Var));
    }

    public gj i(jj jjVar) {
        synchronized (this.f8023c) {
            if (((kj) this.f8026f) == null) {
                return new gj(null, false, false, 0L, false);
            }
            try {
                if (((ij) this.f8024d).v()) {
                    kj kjVar = (kj) this.f8026f;
                    Parcel parcelG1 = kjVar.g1();
                    vh.c(parcelG1, jjVar);
                    Parcel parcelZ1 = kjVar.z1(parcelG1, 2);
                    gj gjVar = (gj) vh.b(parcelZ1, gj.CREATOR);
                    parcelZ1.recycle();
                    return gjVar;
                }
                kj kjVar2 = (kj) this.f8026f;
                Parcel parcelG2 = kjVar2.g1();
                vh.c(parcelG2, jjVar);
                Parcel parcelZ2 = kjVar2.z1(parcelG2, 1);
                gj gjVar2 = (gj) vh.b(parcelZ2, gj.CREATOR);
                parcelZ2.recycle();
                return gjVar2;
            } catch (RemoteException e10) {
                int i4 = z7.z.f37050b;
                a8.m.d("Unable to call into cache service.", e10);
                return new gj(null, false, false, 0L, false);
            }
        }
    }

    public void j(int i4) throws GeneralSecurityException {
        if (i4 < 12 || i4 > 16) {
            throw new GeneralSecurityException(String.format("Invalid IV size in bytes %d; IV size must be between 12 and 16 bytes", Integer.valueOf(i4)));
        }
        this.f8023c = Integer.valueOf(i4);
    }

    public void k(int i4) throws GeneralSecurityException {
        if (i4 < 10) {
            throw new GeneralSecurityException(String.format("Invalid tag size in bytes %d; must be at least 10 bytes", Integer.valueOf(i4)));
        }
        this.f8024d = Integer.valueOf(i4);
    }

    @Override // u7.d
    public synchronized void l(View view) {
        if (((AtomicBoolean) this.f8026f).compareAndSet(false, true)) {
            ((n40) this.f8025e).x();
            ((t90) this.f8024d).A1(view);
        }
    }

    public nc1 m() throws GeneralSecurityException {
        if (((Integer) this.f8021a) == null) {
            throw new GeneralSecurityException("AES key size is not set");
        }
        if (((Integer) this.f8022b) == null) {
            throw new GeneralSecurityException("HMAC key size is not set");
        }
        if (((Integer) this.f8023c) == null) {
            throw new GeneralSecurityException("iv size is not set");
        }
        Integer num = (Integer) this.f8024d;
        if (num == null) {
            throw new GeneralSecurityException("tag size is not set");
        }
        if (((mc1) this.f8025e) == null) {
            throw new GeneralSecurityException("hash type is not set");
        }
        int iIntValue = num.intValue();
        mc1 mc1Var = (mc1) this.f8025e;
        if (mc1Var == mc1.f10569c) {
            if (iIntValue > 20) {
                throw new GeneralSecurityException(String.format("Invalid tag size in bytes %d; can be at most 20 bytes for SHA1", num));
            }
        } else if (mc1Var == mc1.f10570d) {
            if (iIntValue > 28) {
                throw new GeneralSecurityException(String.format("Invalid tag size in bytes %d; can be at most 28 bytes for SHA224", num));
            }
        } else if (mc1Var == mc1.f10571e) {
            if (iIntValue > 32) {
                throw new GeneralSecurityException(String.format("Invalid tag size in bytes %d; can be at most 32 bytes for SHA256", num));
            }
        } else if (mc1Var == mc1.f10572f) {
            if (iIntValue > 48) {
                throw new GeneralSecurityException(String.format("Invalid tag size in bytes %d; can be at most 48 bytes for SHA384", num));
            }
        } else {
            if (mc1Var != mc1.C) {
                throw new GeneralSecurityException("unknown hash type; must be SHA1, SHA224, SHA256, SHA384 or SHA512");
            }
            if (iIntValue > 64) {
                throw new GeneralSecurityException(String.format("Invalid tag size in bytes %d; can be at most 64 bytes for SHA512", num));
            }
        }
        return new nc1(((Integer) this.f8021a).intValue(), ((Integer) this.f8022b).intValue(), ((Integer) this.f8023c).intValue(), ((Integer) this.f8024d).intValue(), (ob1) this.f8026f, (mc1) this.f8025e);
    }

    public ListenableFuture n(kr0 kr0Var, bc0 bc0Var) {
        c70 c70Var = kr0Var.f9908a;
        this.f8025e = c70Var;
        if (kr0Var.f9910c != null) {
            if (c70Var.zzc() != null) {
                kr0Var.f9910c.f11930e.c(kr0Var.f9908a.zzc());
            }
            return r41.f(kr0Var.f9910c);
        }
        c70Var.zza().f6807g = kr0Var.f9909b;
        return ((u50) this.f8021a).u(bc0Var, null, kr0Var.f9908a);
    }

    public /* synthetic */ void o() {
        synchronized (this.f8023c) {
            try {
                ij ijVar = (ij) this.f8024d;
                if (ijVar == null) {
                    return;
                }
                if (ijVar.q() || ((ij) this.f8024d).r()) {
                    ((ij) this.f8024d).e();
                }
                this.f8024d = null;
                this.f8026f = null;
                Binder.flushPendingCommands();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public fj p(long j) {
        TimeUnit timeUnit = TimeUnit.SECONDS;
        es0 es0Var = (es0) this.f8026f;
        ScheduledExecutorService scheduledExecutorService = es0Var.f7711b;
        return new fj(es0Var, this.f8023c, (String) this.f8021a, (ListenableFuture) this.f8022b, (List) this.f8024d, r41.R((ListenableFuture) this.f8025e, j, timeUnit, scheduledExecutorService));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public bs0 q() {
        es0 es0Var = (es0) this.f8026f;
        Object obj = this.f8023c;
        String str = (String) this.f8021a;
        if (str == null) {
            es0Var.getClass();
            str = ((cs0) obj).f6989a;
        }
        bs0 bs0Var = new bs0((ListenableFuture) this.f8025e, obj, str);
        es0Var.f7712c.v1(new sq0(bs0Var, 1));
        ListenableFuture listenableFuture = (ListenableFuture) this.f8022b;
        yo0 yo0Var = new yo0(3, this, bs0Var);
        jy jyVar = ky.f9970h;
        listenableFuture.a(yo0Var, jyVar);
        bs0Var.a(new ka1(0 == true ? 1 : 0, bs0Var, new bc0(10, this, bs0Var, false)), jyVar);
        return bs0Var;
    }

    public void r(oh ohVar) {
        ob obVar = new ob(4);
        if (((v61) this.f8022b).isEmpty()) {
            s(obVar, (vz1) this.f8025e, ohVar);
            if (!Objects.equals((vz1) this.f8026f, (vz1) this.f8025e)) {
                s(obVar, (vz1) this.f8026f, ohVar);
            }
            if (!Objects.equals((vz1) this.f8024d, (vz1) this.f8025e) && !Objects.equals((vz1) this.f8024d, (vz1) this.f8026f)) {
                s(obVar, (vz1) this.f8024d, ohVar);
            }
        } else {
            for (int i4 = 0; i4 < ((v61) this.f8022b).size(); i4++) {
                s(obVar, (vz1) ((v61) this.f8022b).get(i4), ohVar);
            }
            if (!((v61) this.f8022b).contains((vz1) this.f8024d)) {
                s(obVar, (vz1) this.f8024d, ohVar);
            }
        }
        this.f8023c = obVar.p(true);
    }

    public void s(ob obVar, vz1 vz1Var, oh ohVar) {
        if (vz1Var == null) {
            return;
        }
        if (ohVar.e(vz1Var.f14018a) != -1) {
            obVar.f(vz1Var, ohVar);
            return;
        }
        oh ohVar2 = (oh) ((w71) this.f8023c).get(vz1Var);
        if (ohVar2 != null) {
            obVar.f(vz1Var, ohVar2);
        }
    }

    public void u() {
        ij ijVar;
        synchronized (this.f8023c) {
            if (((Context) this.f8025e) != null && ((ij) this.f8024d) == null) {
                vf vfVar = new vf(this, 8);
                dl0 dl0Var = new dl0(this, 9);
                synchronized (this) {
                    ijVar = new ij((Context) this.f8025e, u7.k.C.f33325t.n(), vfVar, dl0Var, 0);
                }
                this.f8024d = ijVar;
                ijVar.c();
            }
        }
    }

    @Override // u7.d
    public void zzb() {
        if (((AtomicBoolean) this.f8026f).get()) {
            ((i70) this.f8021a).u();
        }
    }

    @Override // u7.d
    /* JADX INFO: renamed from: zzc */
    public void mo45zzc() {
        if (((AtomicBoolean) this.f8026f).get()) {
            ((s70) this.f8022b).c();
            w90 w90Var = (w90) this.f8023c;
            synchronized (w90Var) {
                w90Var.v1(o90.C);
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.rp0
    public Object zzd() {
        c70 c70Var;
        synchronized (this) {
            c70Var = (c70) this.f8025e;
        }
        return c70Var;
    }

    public /* synthetic */ fj(String str) {
        this.f8022b = str;
    }

    public fj(int i4) {
        switch (i4) {
            case 6:
                this.f8021a = null;
                this.f8022b = null;
                this.f8023c = null;
                this.f8024d = null;
                this.f8025e = null;
                this.f8026f = ob1.f11276h;
                break;
            default:
                this.f8021a = null;
                this.f8022b = new g(this, 11);
                this.f8023c = new Object();
                break;
        }
    }

    public fj(es0 es0Var, Object obj, String str, ListenableFuture listenableFuture, List list, ListenableFuture listenableFuture2) {
        Objects.requireNonNull(es0Var);
        this.f8026f = es0Var;
        this.f8023c = obj;
        this.f8021a = str;
        this.f8022b = listenableFuture;
        this.f8024d = list;
        this.f8025e = listenableFuture2;
    }
}
