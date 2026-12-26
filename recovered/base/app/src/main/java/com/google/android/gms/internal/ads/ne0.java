package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.RemoteException;
import android.text.TextUtils;
import com.google.android.gms.ads.MobileAds;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import com.unity3d.services.UnityAdsConstants;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class ne0 implements x80, v7.a, t70, o70, m80 {
    public final String C;
    public Boolean E;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f10870a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final yq0 f10871b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final se0 f10872c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final nq0 f10873d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final hq0 f10874e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final ji0 f10875f;
    public long D = -1;
    public final AtomicBoolean G = new AtomicBoolean(false);
    public final AtomicBoolean H = new AtomicBoolean(false);
    public final boolean F = ((Boolean) v7.r.f34166e.f34169c.a(yl.Z7)).booleanValue();

    public ne0(Context context, yq0 yq0Var, se0 se0Var, nq0 nq0Var, hq0 hq0Var, ji0 ji0Var, String str) {
        this.f10870a = context;
        this.f10871b = yq0Var;
        this.f10872c = se0Var;
        this.f10873d = nq0Var;
        this.f10874e = hq0Var;
        this.f10875f = ji0Var;
        this.C = str;
    }

    public final boolean b() {
        String strM;
        if (this.E == null) {
            synchronized (this) {
                if (this.E == null) {
                    String str = (String) v7.r.f34166e.f34169c.a(yl.f15096m2);
                    z7.d0 d0Var = u7.k.C.f33309c;
                    try {
                        strM = z7.d0.M(this.f10870a);
                    } catch (RemoteException unused) {
                        strM = null;
                    }
                    boolean zMatches = false;
                    if (str != null && strM != null) {
                        try {
                            zMatches = Pattern.matches(str, strM);
                        } catch (RuntimeException e10) {
                            u7.k.C.f33314h.d("CsiActionsListener.isPatternMatched", e10);
                        }
                    }
                    this.E = Boolean.valueOf(zMatches);
                }
            }
        }
        return this.E.booleanValue();
    }

    public final bc0 c(String str) {
        nq0 nq0Var = this.f10873d;
        hx hxVar = nq0Var.f10971b;
        fl0 fl0Var = nq0Var.f10970a;
        bc0 bc0VarA = this.f10872c.a();
        bc0VarA.v("gqi", ((jq0) hxVar.f8822c).f9467b);
        hq0 hq0Var = this.f10874e;
        bc0VarA.s(hq0Var);
        bc0VarA.v(HandleInvocationsFromAdViewer.KEY_ACTION, str);
        bc0VarA.v("ad_format", this.C.toUpperCase(Locale.ROOT));
        List list = hq0Var.f8764t;
        if (!list.isEmpty()) {
            bc0VarA.v("ancn", (String) list.get(0));
        }
        if (hq0Var.b()) {
            u7.k kVar = u7.k.C;
            bc0VarA.v("device_connectivity", true != kVar.f33314h.i(this.f10870a) ? "offline" : "online");
            kVar.f33316k.getClass();
            bc0VarA.v("event_timestamp", String.valueOf(System.currentTimeMillis()));
            bc0VarA.v("offline_ad", UnityAdsConstants.OpenMeasurement.OM_PARTNER_VERSION);
        }
        if (((Boolean) v7.r.f34166e.f34169c.a(yl.f15002g8)).booleanValue()) {
            boolean z2 = z7.e0.v((rq0) fl0Var.f8039b) != 1;
            bc0VarA.v("scar", String.valueOf(z2));
            if (z2) {
                v7.b3 b3Var = ((rq0) fl0Var.f8039b).f12490d;
                bc0VarA.v("ragent", b3Var.L);
                bc0VarA.v("rtype", z7.e0.r(z7.e0.s(b3Var)));
            }
        }
        return bc0VarA;
    }

    public final void e(bc0 bc0Var) {
        if (!this.f10874e.b()) {
            bc0Var.w();
            return;
        }
        xe0 xe0Var = ((se0) bc0Var.f6536c).f12808a;
        String strA = xe0Var.f14553f.a((ConcurrentHashMap) bc0Var.f6535b);
        u7.k.C.f33316k.getClass();
        sb sbVar = new sb(2, System.currentTimeMillis(), ((jq0) this.f10873d.f10971b.f8822c).f9467b, strA);
        ji0 ji0Var = this.f10875f;
        ji0Var.getClass();
        ji0Var.k(new u50(7, (Object) ji0Var, (Object) sbVar, false));
    }

    public final boolean f() {
        int i4 = this.f10874e.f8731b;
        return i4 == 2 || i4 == 5 || i4 == 6 || i4 == 7;
    }

    @Override // com.google.android.gms.internal.ads.o70
    public final void i(ia0 ia0Var) {
        if (this.F) {
            bc0 bc0VarC = c("ifts");
            bc0VarC.v("reason", "exception");
            if (!TextUtils.isEmpty(ia0Var.getMessage())) {
                bc0VarC.v("msg", ia0Var.getMessage());
            }
            bc0VarC.w();
        }
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0055  */
    @Override // com.google.android.gms.internal.ads.o70
    public final void j(v7.z1 z1Var) {
        String strGroup;
        v7.z1 z1Var2;
        if (this.F) {
            bc0 bc0VarC = c("ifts");
            bc0VarC.v("reason", "adapter");
            int i4 = z1Var.f34185a;
            String str = z1Var.f34186b;
            if (z1Var.f34187c.equals(MobileAds.ERROR_DOMAIN) && (z1Var2 = z1Var.f34188d) != null && !z1Var2.f34187c.equals(MobileAds.ERROR_DOMAIN)) {
                v7.z1 z1Var3 = z1Var.f34188d;
                i4 = z1Var3.f34185a;
                str = z1Var3.f34186b;
            }
            if (i4 >= 0) {
                bc0VarC.v("arec", String.valueOf(i4));
            }
            Pattern pattern = this.f10871b.f15357a;
            if (pattern == null || str == null) {
                strGroup = null;
            } else {
                Matcher matcher = pattern.matcher(str);
                if (matcher.find()) {
                    strGroup = matcher.group();
                } else {
                    strGroup = null;
                }
            }
            if (strGroup != null) {
                bc0VarC.v("areec", strGroup);
            }
            bc0VarC.w();
        }
    }

    @Override // com.google.android.gms.internal.ads.x80
    public final void k() {
        if (b()) {
            c("adapter_shown").w();
        }
    }

    @Override // v7.a
    public final void u() {
        if (this.f10874e.b()) {
            e(c("click"));
        }
    }

    @Override // com.google.android.gms.internal.ads.x80
    public final void w() {
        if (b()) {
            bc0 bc0VarC = c("adapter_impression");
            bc0VarC.v("imp_type", String.valueOf(this.f10874e.f8737e));
            if (this.H.get()) {
                bc0VarC.v("po", UnityAdsConstants.OpenMeasurement.OM_PARTNER_VERSION);
                u7.k.C.f33316k.getClass();
                bc0VarC.v("pil", String.valueOf(System.currentTimeMillis() - this.D));
            } else {
                bc0VarC.v("po", "0");
            }
            ul ulVar = yl.Df;
            v7.r rVar = v7.r.f34166e;
            if (((Boolean) rVar.f34169c.a(ulVar)).booleanValue() && f()) {
                z7.d0 d0Var = u7.k.C.f33309c;
                bc0VarC.v("foreground", true != z7.d0.g(this.f10870a) ? UnityAdsConstants.OpenMeasurement.OM_PARTNER_VERSION : "0");
                bc0VarC.v("fg_show", true != this.G.get() ? "0" : UnityAdsConstants.OpenMeasurement.OM_PARTNER_VERSION);
            }
            if (((Boolean) rVar.f34169c.a(yl.Ef)).booleanValue() && f()) {
                bc0VarC.v("fg_al", true == u7.k.C.f33313g.n() ? UnityAdsConstants.OpenMeasurement.OM_PARTNER_VERSION : "0");
            }
            bc0VarC.w();
        }
    }

    @Override // com.google.android.gms.internal.ads.t70
    public final void x() {
        boolean zB = b();
        hq0 hq0Var = this.f10874e;
        if (zB || hq0Var.b()) {
            bc0 bc0VarC = c("impression");
            bc0VarC.v("imp_type", String.valueOf(hq0Var.f8737e));
            if (this.D > 0) {
                u7.k.C.f33316k.getClass();
                bc0VarC.v("p_imp_l", String.valueOf(System.currentTimeMillis() - this.D));
            }
            if (((Boolean) v7.r.f34166e.f34169c.a(yl.Df)).booleanValue() && f()) {
                z7.d0 d0Var = u7.k.C.f33309c;
                bc0VarC.v("foreground", true != z7.d0.g(this.f10870a) ? UnityAdsConstants.OpenMeasurement.OM_PARTNER_VERSION : "0");
                bc0VarC.v("fg_show", true == this.G.get() ? UnityAdsConstants.OpenMeasurement.OM_PARTNER_VERSION : "0");
            }
            e(bc0VarC);
        }
    }

    @Override // com.google.android.gms.internal.ads.o70
    public final void zze() {
        if (this.F) {
            bc0 bc0VarC = c("ifts");
            bc0VarC.v("reason", "blocked");
            bc0VarC.w();
        }
    }

    @Override // com.google.android.gms.internal.ads.m80
    public final void zzk() {
        if (b()) {
            this.H.set(true);
            u7.k kVar = u7.k.C;
            kVar.f33316k.getClass();
            this.D = System.currentTimeMillis();
            bc0 bc0VarC = c("presentation");
            ul ulVar = yl.Df;
            v7.r rVar = v7.r.f34166e;
            boolean zBooleanValue = ((Boolean) rVar.f34169c.a(ulVar)).booleanValue();
            String str = UnityAdsConstants.OpenMeasurement.OM_PARTNER_VERSION;
            if (zBooleanValue && f()) {
                boolean z2 = !z7.d0.g(this.f10870a);
                AtomicBoolean atomicBoolean = this.G;
                atomicBoolean.set(z2);
                bc0VarC.v("foreground", true != atomicBoolean.get() ? "0" : UnityAdsConstants.OpenMeasurement.OM_PARTNER_VERSION);
            }
            if (((Boolean) rVar.f34169c.a(yl.Ef)).booleanValue() && f()) {
                if (true != kVar.f33313g.n()) {
                    str = "0";
                }
                bc0VarC.v("fg_al", str);
            }
            bc0VarC.w();
        }
    }
}
