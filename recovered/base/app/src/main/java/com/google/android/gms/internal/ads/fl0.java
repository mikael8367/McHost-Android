package com.google.android.gms.internal.ads;

import android.content.Context;
import android.media.MediaCodec;
import android.os.Bundle;
import android.os.Handler;
import android.view.View;
import com.unity3d.ads.core.domain.CommonGetHeaderBiddingToken;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import com.unity3d.services.UnityAdsConstants;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.EnumMap;
import java.util.Iterator;
import java.util.Locale;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class fl0 implements ja0, xl0, qp0, f90, uz0, i51, cn1, j51, ve0, sy1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f8038a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object f8039b;

    public /* synthetic */ fl0(fw1 fw1Var, nz1 nz1Var, sz1 sz1Var, IOException iOException, boolean z2) {
        this.f8038a = 19;
        this.f8039b = iOException;
    }

    @Override // com.google.android.gms.internal.ads.sy1
    public void a(int i4, yt1 yt1Var, long j, int i10) {
        ((MediaCodec) this.f8039b).queueSecureInputBuffer(i4, 0, yt1Var.f15388i, j, i10);
    }

    @Override // com.google.android.gms.internal.ads.sy1
    public void b(Bundle bundle) {
        ((MediaCodec) this.f8039b).setParameters(bundle);
    }

    @Override // com.google.android.gms.internal.ads.uz0
    public /* synthetic */ void c(Object obj, FileOutputStream fileOutputStream) {
        ((ho1) obj).c(fileOutputStream);
    }

    @Override // com.google.android.gms.internal.ads.i51
    public Iterator d(b1.p pVar, CharSequence charSequence) {
        return new f51(pVar, charSequence, new ps0(((z41) this.f8039b).O.matcher(charSequence)), 1);
    }

    @Override // com.google.android.gms.internal.ads.sy1
    public void e(int i4, int i10, int i11, long j) {
        ((MediaCodec) this.f8039b).queueInputBuffer(i4, 0, i10, j, i11);
    }

    @Override // com.google.android.gms.internal.ads.qp0
    public /* synthetic */ s20 f(pp0 pp0Var) {
        return ((cq0) this.f8039b).b(pp0Var);
    }

    public JSONObject g(View view) {
        JSONObject jSONObjectA = aw0.a(0, 0, 0, 0);
        int i4 = yv0.o() != 1 ? 2 : tt.M;
        int i10 = i4 - 1;
        if (i4 == 0) {
            throw null;
        }
        try {
            jSONObjectA.put("noOutputDevice", i10 == 0);
            return jSONObjectA;
        } catch (JSONException e10) {
            bp1.r("Error with setting output device status", e10);
            return jSONObjectA;
        }
    }

    @Override // com.google.android.gms.internal.ads.uz0
    public Object h(FileInputStream fileInputStream) {
        try {
            bq1 bq1VarR = fp1.r(((fp1) ((ho1) this.f8039b)).getClass());
            yo1 yo1Var = yo1.f15347a;
            int i4 = jo1.f9456a;
            yo1 yo1Var2 = yo1.f15348b;
            dp1 dp1Var = (dp1) bq1VarR;
            dp1Var.getClass();
            to1 to1Var = new to1(fileInputStream);
            fp1 fp1VarL = fp1.l(dp1Var.f7357a, to1Var, yo1Var2);
            to1Var.y(0);
            if (fp1.w(fp1VarL, true)) {
                return fp1VarL;
            }
            throw new qp1(new pq1().getMessage());
        } catch (qp1 e10) {
            throw new tz0("Cannot read proto.", e10);
        }
    }

    public void j(int i4, long j, ku0 ku0Var, String str) {
        bc0 bc0VarA = ((se0) this.f8039b).a();
        bc0VarA.v(HandleInvocationsFromAdViewer.KEY_ACTION, "start_preload");
        bc0VarA.v("sp_ts", Long.toString(j));
        bc0VarA.v("ad_format", ku0Var.a());
        bc0VarA.v("ad_unit_id", ku0Var.f9916a);
        bc0VarA.v("pid", ku0Var.f9918c);
        bc0VarA.v("max_ads", Integer.toString(i4));
        bc0VarA.v("pv", str);
        bc0VarA.w();
    }

    public void k(Exception exc) {
        yv0.I("MediaCodecAudioRenderer", "Audio sink error", exc);
        bc0 bc0Var = ((by1) this.f8039b).X0;
        Handler handler = (Handler) bc0Var.f6535b;
        if (handler != null) {
            handler.post(new ex1(bc0Var, exc, 5));
        }
    }

    public void m(EnumMap enumMap, long j) {
        bc0 bc0VarA = ((se0) this.f8039b).a();
        bc0VarA.v(HandleInvocationsFromAdViewer.KEY_ACTION, "start_preload");
        bc0VarA.v("sp_ts", Long.toString(j));
        bc0VarA.v("pv", UnityAdsConstants.OpenMeasurement.OM_PARTNER_VERSION);
        for (p7.a aVar : enumMap.keySet()) {
            String strValueOf = String.valueOf(aVar.name().toLowerCase(Locale.ENGLISH));
            bc0VarA.v(strValueOf.concat("_count"), Integer.toString(((Integer) enumMap.get(aVar)).intValue()));
        }
        bc0VarA.w();
    }

    public void n(int i4, int i10, long j, Long l10, String str, ku0 ku0Var, String str2) {
        bc0 bc0VarA = ((se0) this.f8039b).a();
        bc0VarA.v("plaac_ts", Long.toString(j));
        bc0VarA.v("max_ads", Integer.toString(i4));
        bc0VarA.v("cache_size", Integer.toString(i10));
        bc0VarA.v(HandleInvocationsFromAdViewer.KEY_ACTION, "is_ad_available");
        if (ku0Var != null) {
            bc0VarA.v("ad_unit_id", ku0Var.f9916a);
            bc0VarA.v("pid", ku0Var.f9918c);
            bc0VarA.v("ad_format", ku0Var.a());
        }
        if (l10 != null) {
            bc0VarA.v("plaay_ts", Long.toString(l10.longValue()));
        }
        if (str != null) {
            bc0VarA.v("gqi", str);
        }
        bc0VarA.v("pv", str2);
        bc0VarA.w();
    }

    public void o(long j, int i4, int i10, String str, ku0 ku0Var, String str2) {
        bc0 bc0VarA = ((se0) this.f8039b).a();
        bc0VarA.v("ppla_ts", Long.toString(j));
        bc0VarA.v("ad_format", ku0Var.a());
        bc0VarA.v("ad_unit_id", ku0Var.f9916a);
        bc0VarA.v("pid", ku0Var.f9918c);
        bc0VarA.v("max_ads", Integer.toString(i4));
        bc0VarA.v("cache_size", Integer.toString(i10));
        bc0VarA.v(HandleInvocationsFromAdViewer.KEY_ACTION, "poll_ad");
        if (str != null) {
            bc0VarA.v("gqi", str);
        }
        bc0VarA.v("pv", str2);
        bc0VarA.w();
    }

    @Override // com.google.android.gms.internal.ads.xl0
    public void p(q50 q50Var) {
        switch (this.f8038a) {
            case 1:
                ul0 ul0Var = (ul0) this.f8039b;
                ea0 ea0Var = (ea0) q50Var;
                synchronized (ul0Var) {
                    ul0Var.F = ea0Var;
                    ea0Var.a();
                    break;
                }
                return;
            default:
                t40 t40Var = (t40) q50Var;
                fp0 fp0Var = (fp0) this.f8039b;
                synchronized (fp0Var) {
                    try {
                        t40 t40Var2 = fp0Var.G;
                        if (t40Var2 != null) {
                            t40Var2.d();
                        }
                        fp0Var.G = t40Var;
                        u00 u00Var = t40Var.f13098l;
                        if (u00Var != null) {
                            u00Var.X(fp0Var);
                        }
                        fp0Var.f8066f.f(new u40(t40Var, fp0Var, fp0Var.f8066f, fp0Var.D));
                        t40Var.a();
                    } catch (Throwable th2) {
                        throw th2;
                    }
                    break;
                }
                return;
        }
    }

    public void q(int i4, Object obj, jq1 jq1Var) {
        xo1 xo1Var = (xo1) this.f8039b;
        ho1 ho1Var = (ho1) obj;
        xo1Var.F(i4, 2);
        xo1Var.s1(ho1Var.d(jq1Var));
        jq1Var.e(ho1Var, this);
    }

    public void r(long j, long j10, long j11, long j12, long j13) {
        bc0 bc0VarA = ((se0) this.f8039b).a();
        bc0VarA.v(HandleInvocationsFromAdViewer.KEY_ACTION, "iic");
        bc0VarA.v("pat", Long.toString(j));
        bc0VarA.v("bot", Long.toString(j10));
        bc0VarA.v("cim", Long.toString(j11));
        bc0VarA.v("mbot", Long.toString(j12));
        bc0VarA.v("mim", Long.toString(j13));
        bc0VarA.w();
    }

    public void s(String str, long j, String str2, String str3, p7.a aVar, int i4, int i10, int i11) {
        bc0 bc0VarA = ((se0) this.f8039b).a();
        bc0VarA.v(HandleInvocationsFromAdViewer.KEY_ACTION, str);
        bc0VarA.v("pat", Long.toString(j));
        bc0VarA.v("ad_format", aVar.name().toLowerCase(Locale.ENGLISH));
        bc0VarA.v("max_ads", Integer.toString(i4));
        bc0VarA.v("cache_size", Integer.toString(i10));
        bc0VarA.v("pas", Integer.toString(i11));
        bc0VarA.v("pv", CommonGetHeaderBiddingToken.HB_TOKEN_VERSION);
        bc0VarA.v("ad_unit_id", str3);
        bc0VarA.v("pid", str2);
        bc0VarA.w();
    }

    public void t(String str, String str2, long j, int i4, int i10, String str3, ku0 ku0Var, String str4) {
        bc0 bc0VarA = ((se0) this.f8039b).a();
        bc0VarA.v(str2, Long.toString(j));
        if (ku0Var != null) {
            bc0VarA.v("ad_unit_id", ku0Var.f9916a);
            bc0VarA.v("ad_format", ku0Var.a());
            bc0VarA.v("pid", ku0Var.f9918c);
        }
        bc0VarA.v(HandleInvocationsFromAdViewer.KEY_ACTION, str);
        if (str3 != null) {
            bc0VarA.v("gqi", str3);
        }
        if (i4 >= 0) {
            bc0VarA.v("max_ads", Integer.toString(i4));
        }
        if (i10 >= 0) {
            bc0VarA.v("cache_size", Integer.toString(i10));
        }
        bc0VarA.v("pv", str4);
        bc0VarA.w();
    }

    public void u(String str, long j, String str2, String str3, p7.a aVar, int i4, int i10, int i11, int i12, int i13) {
        bc0 bc0VarA = ((se0) this.f8039b).a();
        bc0VarA.v(HandleInvocationsFromAdViewer.KEY_ACTION, str);
        bc0VarA.v("pat", Long.toString(j));
        bc0VarA.v("pid", str2);
        bc0VarA.v("ad_unit_id", str3);
        bc0VarA.v("max_ads", Integer.toString(i4));
        bc0VarA.v("cache_size", Integer.toString(i10));
        bc0VarA.v("tpcnt", Integer.toString(i12));
        bc0VarA.v("mpl", Integer.toString(i13));
        if (aVar != null) {
            bc0VarA.v("ad_format", aVar.name().toLowerCase(Locale.ENGLISH));
        }
        if (i11 > 0) {
            bc0VarA.v("nptr", Integer.toString(i11));
        }
        bc0VarA.w();
    }

    @Override // com.google.android.gms.internal.ads.j51
    /* JADX INFO: renamed from: zza */
    public /* synthetic */ Object mo48zza() {
        int i4 = lu1.A;
        return (dl0) this.f8039b;
    }

    @Override // com.google.android.gms.internal.ads.ja0
    public hq0 zzb() {
        return (hq0) this.f8039b;
    }

    @Override // com.google.android.gms.internal.ads.uz0
    public /* synthetic */ Object zzc() {
        return (ho1) this.f8039b;
    }

    public /* synthetic */ fl0(Object obj, int i4) {
        this.f8038a = i4;
        this.f8039b = obj;
    }

    @Override // com.google.android.gms.internal.ads.cn1
    public Object zza(String str) {
        return ((fn1) this.f8039b).d(str, null);
    }

    public fl0(int i4) {
        this.f8038a = i4;
        switch (i4) {
            case 20:
                break;
            default:
                this.f8039b = b71.n(new Object[]{1, 5}, 2);
                break;
        }
    }

    @Override // com.google.android.gms.internal.ads.xl0, com.google.android.gms.internal.ads.sy1
    /* JADX INFO: renamed from: zza, reason: collision with other method in class */
    public void mo39zza() {
        switch (this.f8038a) {
            case 1:
                ul0 ul0Var = (ul0) this.f8039b;
                synchronized (ul0Var) {
                    ul0Var.F = null;
                    break;
                }
                return;
            case 2:
                fp0 fp0Var = (fp0) this.f8039b;
                synchronized (fp0Var) {
                    fp0Var.G = null;
                    break;
                }
                return;
            default:
                return;
        }
    }

    public fl0(tk0 tk0Var, hq0 hq0Var) {
        this.f8038a = 0;
        this.f8039b = hq0Var;
    }

    @Override // com.google.android.gms.internal.ads.f90
    /* JADX INFO: renamed from: zza */
    public void mo38zza(Object obj) {
        switch (this.f8038a) {
            case 5:
                bs0 bs0Var = (bs0) this.f8039b;
                ((fs0) obj).n((cs0) bs0Var.f6666a, bs0Var.f6667b);
                break;
            default:
                ((gw1) obj).o((IOException) this.f8039b);
                break;
        }
    }

    public fl0(xo1 xo1Var) {
        this.f8038a = 15;
        this.f8039b = xo1Var;
        xo1Var.f14613a = this;
    }

    private final void l() {
    }

    @Override // com.google.android.gms.internal.ads.sy1
    public void zze() {
    }

    @Override // com.google.android.gms.internal.ads.sy1
    public void zzf() {
    }

    @Override // com.google.android.gms.internal.ads.sy1
    public void zzg() {
    }

    @Override // com.google.android.gms.internal.ads.ja0
    public void i(boolean z2, Context context, q70 q70Var) {
    }
}
