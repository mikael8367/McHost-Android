package com.google.android.gms.internal.ads;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;
import android.text.TextUtils;
import android.util.Base64;
import com.google.common.util.concurrent.ListenableFuture;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class wy0 implements s0, f2, xa1, ja1, oy, c8.b, f90, q10, qh0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static wy0 f14354c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f14355a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object f14356b;

    public /* synthetic */ wy0(int i4, Object obj, Object obj2) {
        this.f14355a = i4;
        this.f14356b = obj2;
    }

    public static final wy0 d(Context context) {
        wy0 wy0Var;
        synchronized (wy0.class) {
            try {
                if (f14354c == null) {
                    f14354c = new wy0(context);
                }
                wy0Var = f14354c;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return wy0Var;
    }

    @Override // com.google.android.gms.internal.ads.f2
    public long a(long j) {
        u2 u2Var = (u2) this.f14356b;
        u2Var.getClass();
        String str = zr0.f15760a;
        return Math.max(0L, Math.min((j * ((long) u2Var.f13420e)) / 1000000, u2Var.j - 1));
    }

    @Override // com.google.android.gms.internal.ads.qh0
    public /* synthetic */ ListenableFuture b(qv qvVar) {
        return ((wh0) ((jt1) ((zq0) this.f14356b).f15754d).zzb()).k4(qvVar.D);
    }

    @Override // com.google.android.gms.internal.ads.xa1
    public /* synthetic */ void c(long j, bn0 bn0Var) {
        switch (this.f14355a) {
            case 3:
                bp1.o(j, bn0Var, ((o6) this.f14356b).I);
                break;
            default:
                bp1.o(j, bn0Var, ((ca) this.f14356b).f6840c);
                break;
        }
    }

    public AtomicReference e(String str) {
        AtomicReference atomicReference;
        synchronized (this) {
            try {
                HashMap map = (HashMap) this.f14356b;
                if (!map.containsKey(str)) {
                    map.put(str, new AtomicReference());
                }
                atomicReference = (AtomicReference) map.get(str);
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return atomicReference;
    }

    @Override // com.google.android.gms.internal.ads.s0
    public void f(float f10) {
        p1 p1Var = ((k1) this.f14356b).f9598b;
        if (p1Var.f11478f == f10) {
            return;
        }
        p1Var.f11478f = f10;
        p1Var.b(false);
    }

    @Override // com.google.android.gms.internal.ads.ja1
    public void g(Throwable th2) {
        switch (this.f14355a) {
            case 8:
                u7.k.C.f33314h.d("DefaultGmsgHandlers.attributionReportingManager", th2);
                break;
            case 13:
                zw.f15795l.remove((ListenableFuture) this.f14356b);
                break;
            case 16:
                ((c60) this.f14356b).f6806f.e(false);
                break;
            case 23:
            case 26:
                break;
            default:
                String strValueOf = String.valueOf(th2.getMessage());
                int i4 = z7.z.f37050b;
                a8.m.c("Failed to get offline buffered ping database: ".concat(strValueOf));
                break;
        }
    }

    public void h(int i4) {
        int i10;
        dl0 dl0VarF;
        sg0 sg0Var = (sg0) this.f14356b;
        try {
            bt0 bt0VarZ = ct0.z();
            if (i4 == 0) {
                i10 = 3;
            } else if (i4 == 1) {
                i10 = 4;
            } else if (i4 != 2) {
                i10 = i4 != 3 ? 7 : 6;
            } else {
                i10 = 5;
            }
            bt0VarZ.c();
            ((ct0) bt0VarZ.f6964b).H(i10);
            if (i4 == 0) {
                rg0 rg0Var = sg0Var.f12837b;
                rg0Var.getClass();
                try {
                    u uVar = rg0Var.f12423b;
                    dl0VarF = (uVar == null || !uVar.a()) ? null : uVar.f();
                } catch (RemoteException unused) {
                }
                if (dl0VarF != null) {
                    long j = ((Bundle) dl0VarF.f7314b).getLong("referrer_click_timestamp_seconds");
                    bt0VarZ.c();
                    ((ct0) bt0VarZ.f6964b).B(j);
                    long j10 = ((Bundle) dl0VarF.f7314b).getLong("install_begin_timestamp_seconds");
                    bt0VarZ.c();
                    ((ct0) bt0VarZ.f6964b).C(j10);
                    boolean z2 = ((Bundle) dl0VarF.f7314b).getBoolean("google_play_instant");
                    bt0VarZ.c();
                    ((ct0) bt0VarZ.f6964b).D(z2);
                    long j11 = ((Bundle) dl0VarF.f7314b).getLong("referrer_click_timestamp_server_seconds");
                    bt0VarZ.c();
                    ((ct0) bt0VarZ.f6964b).E(j11);
                    long j12 = ((Bundle) dl0VarF.f7314b).getLong("install_begin_timestamp_server_seconds");
                    bt0VarZ.c();
                    ((ct0) bt0VarZ.f6964b).F(j12);
                    if (!TextUtils.isEmpty(((Bundle) dl0VarF.f7314b).getString("install_referrer"))) {
                        String string = ((Bundle) dl0VarF.f7314b).getString("install_referrer");
                        bt0VarZ.c();
                        ((ct0) bt0VarZ.f6964b).A(string);
                    }
                    if (!TextUtils.isEmpty(((Bundle) dl0VarF.f7314b).getString("install_version"))) {
                        String string2 = ((Bundle) dl0VarF.f7314b).getString("install_version");
                        bt0VarZ.c();
                        ((ct0) bt0VarZ.f6964b).G(string2);
                    }
                }
            }
            u uVar2 = sg0Var.f12837b.f12423b;
            uVar2.f13382a = 3;
            if (((oa) uVar2.f13386e) != null) {
                yv0.h("Unbinding from service.");
                ((Context) uVar2.f13383b).unbindService((oa) uVar2.f13386e);
                uVar2.f13386e = null;
            }
            uVar2.f13385d = null;
            se0 se0Var = sg0Var.f12838c;
            String strEncodeToString = Base64.encodeToString(((ct0) bt0VarZ.e()).b(), 1);
            if (((Boolean) v7.r.f34166e.f34169c.a(yl.f14985f6)).booleanValue()) {
                bc0 bc0VarA = se0Var.a();
                bc0VarA.v(HandleInvocationsFromAdViewer.KEY_ACTION, "irda");
                bc0VarA.v("irdd", strEncodeToString);
                bc0VarA.y();
            }
            sg0Var.f12839d.h();
        } catch (Exception e10) {
            if (((Boolean) v7.r.f34166e.f34169c.a(yl.f15000g6)).booleanValue()) {
                if (sg0Var.f12841f == null) {
                    sg0Var.f12841f = dv.e(sg0Var.f12836a);
                }
                sg0Var.f12841f.b("InstallReferrerUnsampled.onInstallReferrerSetupFinished", e10);
            } else {
                if (sg0Var.f12840e == null) {
                    sg0Var.f12840e = dv.a(sg0Var.f12836a);
                }
                sg0Var.f12840e.b("InstallReferrer.onInstallReferrerSetupFinished", e10);
            }
        }
    }

    public void i(hb hbVar, com.google.android.gms.common.api.internal.z zVar, pa.k0 k0Var) {
        synchronized (hbVar.f8604e) {
            hbVar.E = true;
        }
        hbVar.a("post-response");
        ((l0) this.f14356b).f9994b.post(new s1(1, hbVar, zVar, k0Var));
    }

    public void l() {
        synchronized (wy0.class) {
            u50 u50Var = (u50) this.f14356b;
            u50Var.C("vendor_scoped_gpid_v2_id");
            u50Var.C("vendor_scoped_gpid_v2_creation_time");
        }
    }

    public void m(long j) {
        fj fjVar = new fj("creation");
        fjVar.f8021a = Long.valueOf(j);
        fjVar.f8023c = "nativeObjectNotCreated";
        n(fjVar);
    }

    public void n(fj fjVar) {
        String strA = fjVar.a();
        String strConcat = "Dispatching AFMA event on publisher webview: ".concat(strA);
        int i4 = z7.z.f37050b;
        a8.m.e(strConcat);
        hq hqVar = (hq) this.f14356b;
        Parcel parcelG1 = hqVar.g1();
        parcelG1.writeString(strA);
        hqVar.G1(parcelG1, 1);
    }

    @Override // com.google.android.gms.internal.ads.q10
    public /* synthetic */ void q(String str, int i4, String str2, boolean z2) {
        ((lj) this.f14356b).d();
    }

    @Override // com.google.android.gms.internal.ads.oy, com.google.android.gms.internal.ads.f90
    /* JADX INFO: renamed from: zza */
    public void mo38zza(Object obj) {
        switch (this.f14355a) {
            case 10:
                fr frVar = (fr) obj;
                z7.z.k("Getting a new session for JS Engine.");
                frVar.getClass();
                ((my) ((or) this.f14356b).f12057b).b(new tr(frVar));
                break;
            case 17:
                ((d80) obj).z((q50) this.f14356b);
                break;
            case 18:
                ((r80) obj).g((qv) this.f14356b);
                break;
            case 19:
                ((c90) obj).A((tk) this.f14356b);
                break;
            default:
                ((fq) obj).t((ew) this.f14356b);
                break;
        }
    }

    @Override // com.google.android.gms.internal.ads.ja1
    /* JADX INFO: renamed from: zzb */
    public /* synthetic */ void mo41zzb(Object obj) {
        switch (this.f14355a) {
            case 8:
                String str = (String) obj;
                u00 u00Var = (u00) this.f14356b;
                new z7.u(u00Var.getContext(), u00Var.zzs().f274a, str, u00Var.q() != null ? u00Var.q().f8773x0 : null).w();
                break;
            case 13:
                zw.f15795l.remove((ListenableFuture) this.f14356b);
                break;
            case 16:
                ((c60) this.f14356b).f6806f.e(true);
                break;
            case 23:
                ((u00) obj).c("sendMessageToNativeJs", (Map) this.f14356b);
                break;
            case 26:
                ((lh0) this.f14356b).f10227c.h((nq0) obj);
                break;
            default:
                try {
                    ((vr0) this.f14356b).zza((SQLiteDatabase) obj);
                } catch (Exception e10) {
                    String strValueOf = String.valueOf(e10.getMessage());
                    int i4 = z7.z.f37050b;
                    a8.m.c("Error executing function on offline buffered ping database: ".concat(strValueOf));
                }
                break;
        }
    }

    public /* synthetic */ wy0(Object obj, int i4) {
        this.f14355a = i4;
        this.f14356b = obj;
    }

    public wy0(int i4) {
        this.f14355a = i4;
        switch (i4) {
            case 14:
                this.f14356b = new AtomicBoolean(false);
                break;
            case 29:
                break;
            default:
                this.f14356b = new HashMap();
                break;
        }
    }

    public wy0(Context context) {
        this.f14355a = 0;
        if (u50.f13489d == null) {
            u50.f13489d = new u50(context, 14);
        }
        this.f14356b = u50.f13489d;
        ry0.h(context);
    }

    public wy0(Handler handler) {
        this.f14355a = 5;
        this.f14356b = new l0(this, handler);
    }

    public wy0(ao aoVar) {
        this.f14355a = 12;
        this.f14356b = new ArrayList();
        try {
            aoVar.zza();
        } catch (RemoteException e10) {
            a8.m.d("", e10);
        }
        try {
            ArrayList arrayListZzb = aoVar.zzb();
            int size = arrayListZzb.size();
            int i4 = 0;
            while (i4 < size) {
                Object obj = arrayListZzb.get(i4);
                i4++;
                go goVarI4 = obj instanceof IBinder ? vn.i4((IBinder) obj) : null;
                if (goVarI4 != null) {
                    ((ArrayList) this.f14356b).add(new vf(goVarI4));
                }
            }
        } catch (RemoteException e11) {
            a8.m.d("", e11);
        }
    }

    public wy0(pr prVar, or orVar) {
        this.f14355a = 10;
        this.f14356b = orVar;
        Objects.requireNonNull(prVar);
    }

    public wy0(zw zwVar, ListenableFuture listenableFuture) {
        this.f14355a = 13;
        this.f14356b = listenableFuture;
        Objects.requireNonNull(zwVar);
    }

    public wy0(q20 q20Var, Context context, String str, v7.e3 e3Var) {
        this.f14355a = 15;
        ot1 ot1VarA = ot1.a(context);
        ot1 ot1VarA2 = ot1.a(e3Var);
        ot1 ot1VarA3 = ot1.a(str);
        mt1 mt1Var = q20Var.f11856m;
        mt1 mt1VarA = mt1.a(new j30(mt1Var, 27));
        mt1 mt1VarA2 = mt1.a(new mn0(q20Var.L0, 11));
        this.f14356b = mt1.a(new tf0(ot1VarA, ot1VarA2, ot1VarA3, mt1.a(new j50(ot1VarA, q20Var.f11839c, q20Var.J, mt1VarA, mt1VarA2)), mt1VarA, mt1VarA2, q20Var.f11848h, q20Var.K, mt1Var));
    }

    private final void j(Throwable th2) {
    }

    private final void k(Throwable th2) {
    }

    public wy0(kd0 kd0Var, Map map) {
        this.f14355a = 23;
        this.f14356b = map;
        Objects.requireNonNull(kd0Var);
    }

    public wy0(sg0 sg0Var) {
        this.f14355a = 25;
        Objects.requireNonNull(sg0Var);
        this.f14356b = sg0Var;
    }

    public wy0(byte[] bArr) {
        this.f14355a = 6;
        this.f14356b = new byte[256];
        for (int i4 = 0; i4 < 256; i4++) {
            ((byte[]) this.f14356b)[i4] = (byte) i4;
        }
        int i10 = 0;
        for (int i11 = 0; i11 < 256; i11++) {
            byte[] bArr2 = (byte[]) this.f14356b;
            byte b10 = bArr2[i11];
            i10 = (i10 + b10 + bArr[i11 % bArr.length]) & 255;
            bArr2[i11] = bArr2[i10];
            bArr2[i10] = b10;
        }
    }
}
