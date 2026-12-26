package x9;

import android.net.Uri;
import android.os.Bundle;
import android.os.RemoteException;
import android.text.TextUtils;
import com.google.android.gms.internal.ads.lz0;
import com.google.android.gms.internal.ads.xs;
import com.google.android.gms.internal.measurement.v6;
import com.google.android.gms.measurement.internal.AppMeasurementDynamiteService;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class a2 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f35357a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f35358b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f35359c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f35360d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f35361e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Object f35362f;

    public a2(AppMeasurementDynamiteService appMeasurementDynamiteService, v6 v6Var, String str, String str2, boolean z2) {
        this.f35361e = v6Var;
        this.f35358b = str;
        this.f35359c = str2;
        this.f35360d = z2;
        this.f35362f = appMeasurementDynamiteService;
    }

    /* JADX WARN: Code duplicated, block: B:53:0x010b A[Catch: RuntimeException -> 0x00e5, TRY_ENTER, TryCatch #1 {RuntimeException -> 0x00e5, blocks: (B:53:0x010b, B:55:0x0116, B:58:0x0123, B:60:0x0129, B:62:0x0143, B:64:0x014c, B:66:0x0152, B:69:0x016b, B:71:0x017a, B:70:0x0172, B:72:0x018d, B:74:0x0193, B:76:0x0199, B:78:0x019f, B:80:0x01a5, B:82:0x01ad, B:84:0x01b5, B:86:0x01bb, B:87:0x01cd, B:26:0x0094, B:28:0x009a, B:30:0x00a4, B:32:0x00aa, B:34:0x00b0, B:36:0x00b6, B:38:0x00be, B:40:0x00c6, B:42:0x00ce, B:44:0x00d6, B:48:0x00ec, B:50:0x00fa), top: B:101:0x0094 }] */
    /* JADX WARN: Code duplicated, block: B:55:0x0116 A[Catch: RuntimeException -> 0x00e5, TryCatch #1 {RuntimeException -> 0x00e5, blocks: (B:53:0x010b, B:55:0x0116, B:58:0x0123, B:60:0x0129, B:62:0x0143, B:64:0x014c, B:66:0x0152, B:69:0x016b, B:71:0x017a, B:70:0x0172, B:72:0x018d, B:74:0x0193, B:76:0x0199, B:78:0x019f, B:80:0x01a5, B:82:0x01ad, B:84:0x01b5, B:86:0x01bb, B:87:0x01cd, B:26:0x0094, B:28:0x009a, B:30:0x00a4, B:32:0x00aa, B:34:0x00b0, B:36:0x00b6, B:38:0x00be, B:40:0x00c6, B:42:0x00ce, B:44:0x00d6, B:48:0x00ec, B:50:0x00fa), top: B:101:0x0094 }] */
    /* JADX WARN: Code duplicated, block: B:57:0x0121 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:61:0x0141  */
    /* JADX WARN: Code duplicated, block: B:63:0x014a  */
    /* JADX WARN: Code duplicated, block: B:66:0x0152 A[Catch: RuntimeException -> 0x00e5, TryCatch #1 {RuntimeException -> 0x00e5, blocks: (B:53:0x010b, B:55:0x0116, B:58:0x0123, B:60:0x0129, B:62:0x0143, B:64:0x014c, B:66:0x0152, B:69:0x016b, B:71:0x017a, B:70:0x0172, B:72:0x018d, B:74:0x0193, B:76:0x0199, B:78:0x019f, B:80:0x01a5, B:82:0x01ad, B:84:0x01b5, B:86:0x01bb, B:87:0x01cd, B:26:0x0094, B:28:0x009a, B:30:0x00a4, B:32:0x00aa, B:34:0x00b0, B:36:0x00b6, B:38:0x00be, B:40:0x00c6, B:42:0x00ce, B:44:0x00d6, B:48:0x00ec, B:50:0x00fa), top: B:101:0x0094 }] */
    /* JADX WARN: Code duplicated, block: B:68:0x0169 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:69:0x016b A[Catch: RuntimeException -> 0x00e5, TryCatch #1 {RuntimeException -> 0x00e5, blocks: (B:53:0x010b, B:55:0x0116, B:58:0x0123, B:60:0x0129, B:62:0x0143, B:64:0x014c, B:66:0x0152, B:69:0x016b, B:71:0x017a, B:70:0x0172, B:72:0x018d, B:74:0x0193, B:76:0x0199, B:78:0x019f, B:80:0x01a5, B:82:0x01ad, B:84:0x01b5, B:86:0x01bb, B:87:0x01cd, B:26:0x0094, B:28:0x009a, B:30:0x00a4, B:32:0x00aa, B:34:0x00b0, B:36:0x00b6, B:38:0x00be, B:40:0x00c6, B:42:0x00ce, B:44:0x00d6, B:48:0x00ec, B:50:0x00fa), top: B:101:0x0094 }] */
    /* JADX WARN: Code duplicated, block: B:70:0x0172 A[Catch: RuntimeException -> 0x00e5, TryCatch #1 {RuntimeException -> 0x00e5, blocks: (B:53:0x010b, B:55:0x0116, B:58:0x0123, B:60:0x0129, B:62:0x0143, B:64:0x014c, B:66:0x0152, B:69:0x016b, B:71:0x017a, B:70:0x0172, B:72:0x018d, B:74:0x0193, B:76:0x0199, B:78:0x019f, B:80:0x01a5, B:82:0x01ad, B:84:0x01b5, B:86:0x01bb, B:87:0x01cd, B:26:0x0094, B:28:0x009a, B:30:0x00a4, B:32:0x00aa, B:34:0x00b0, B:36:0x00b6, B:38:0x00be, B:40:0x00c6, B:42:0x00ce, B:44:0x00d6, B:48:0x00ec, B:50:0x00fa), top: B:101:0x0094 }] */
    /* JADX WARN: Code duplicated, block: B:72:0x018d A[Catch: RuntimeException -> 0x00e5, TryCatch #1 {RuntimeException -> 0x00e5, blocks: (B:53:0x010b, B:55:0x0116, B:58:0x0123, B:60:0x0129, B:62:0x0143, B:64:0x014c, B:66:0x0152, B:69:0x016b, B:71:0x017a, B:70:0x0172, B:72:0x018d, B:74:0x0193, B:76:0x0199, B:78:0x019f, B:80:0x01a5, B:82:0x01ad, B:84:0x01b5, B:86:0x01bb, B:87:0x01cd, B:26:0x0094, B:28:0x009a, B:30:0x00a4, B:32:0x00aa, B:34:0x00b0, B:36:0x00b6, B:38:0x00be, B:40:0x00c6, B:42:0x00ce, B:44:0x00d6, B:48:0x00ec, B:50:0x00fa), top: B:101:0x0094 }] */
    /* JADX WARN: Code duplicated, block: B:74:0x0193 A[Catch: RuntimeException -> 0x00e5, TryCatch #1 {RuntimeException -> 0x00e5, blocks: (B:53:0x010b, B:55:0x0116, B:58:0x0123, B:60:0x0129, B:62:0x0143, B:64:0x014c, B:66:0x0152, B:69:0x016b, B:71:0x017a, B:70:0x0172, B:72:0x018d, B:74:0x0193, B:76:0x0199, B:78:0x019f, B:80:0x01a5, B:82:0x01ad, B:84:0x01b5, B:86:0x01bb, B:87:0x01cd, B:26:0x0094, B:28:0x009a, B:30:0x00a4, B:32:0x00aa, B:34:0x00b0, B:36:0x00b6, B:38:0x00be, B:40:0x00c6, B:42:0x00ce, B:44:0x00d6, B:48:0x00ec, B:50:0x00fa), top: B:101:0x0094 }] */
    @Override // java.lang.Runnable
    public final void run() throws Throwable {
        t0 t0Var;
        Bundle bundleZ0;
        String str;
        t0 t0Var2;
        xs xsVar;
        Bundle bundleZ1;
        switch (this.f35357a) {
            case 0:
                c3 c3VarO = ((AppMeasurementDynamiteService) this.f35362f).f18181a.o();
                v6 v6Var = (v6) this.f35361e;
                String str2 = (String) this.f35358b;
                String str3 = (String) this.f35359c;
                c3VarO.x();
                c3VarO.y();
                c3VarO.N(new lz0(c3VarO, str2, str3, c3VarO.P(false), this.f35360d, v6Var));
                break;
            case 1:
                String str4 = (String) this.f35358b;
                String str5 = (String) this.f35359c;
                c3 c3VarO2 = ((j1) ((k2) this.f35362f).f20791a).o();
                AtomicReference atomicReference = (AtomicReference) this.f35361e;
                c3VarO2.x();
                c3VarO2.y();
                c3VarO2.N(new lz0(c3VarO2, atomicReference, str4, str5, c3VarO2.P(false), this.f35360d));
                break;
            case 2:
                ic.i iVar = (ic.i) this.f35362f;
                k2 k2Var = (k2) iVar.f23786b;
                k2Var.x();
                j1 j1Var = (j1) k2Var.f20791a;
                n6.a aVar = k2Var.M;
                String str6 = (String) this.f35359c;
                Uri uri = (Uri) this.f35361e;
                try {
                    e4 e4Var = j1Var.E;
                    t0 t0Var3 = j1Var.f35599f;
                    j1.j(e4Var);
                    try {
                        String str7 = "Activity created with data 'referrer' without required params";
                        if (TextUtils.isEmpty(str6)) {
                            t0Var = t0Var3;
                        } else {
                            try {
                                if (!str6.contains("gclid")) {
                                    t0Var = t0Var3;
                                    if (!str6.contains("gbraid") && !str6.contains("utm_campaign") && !str6.contains("utm_source") && !str6.contains("utm_medium") && !str6.contains("utm_id") && !str6.contains("dclid") && !str6.contains("srsltid") && !str6.contains("sfmc_id")) {
                                        t0 t0Var4 = ((j1) e4Var.f20791a).f35599f;
                                        j1.l(t0Var4);
                                        t0Var4.I.e("Activity created with data 'referrer' without required params");
                                    }
                                    str = (String) this.f35358b;
                                    if (this.f35360d) {
                                        e4 e4Var2 = j1Var.E;
                                        j1.j(e4Var2);
                                        bundleZ1 = e4Var2.z0(uri);
                                        if (bundleZ1 != null) {
                                            bundleZ1.putString("_cis", "intent");
                                            if (bundleZ1.containsKey("gclid") && bundleZ0 != null && bundleZ0.containsKey("gclid")) {
                                                bundleZ1.putString("_cer", "gclid=" + bundleZ0.getString("gclid"));
                                            }
                                            k2Var.F(str, bundleZ1, "_cmp");
                                            aVar.x(bundleZ1, str);
                                        } else {
                                            str7 = "Activity created with data 'referrer' without required params";
                                        }
                                    } else {
                                        str7 = "Activity created with data 'referrer' without required params";
                                    }
                                    if (!TextUtils.isEmpty(str6)) {
                                        j1.l(t0Var);
                                        t0Var2 = t0Var;
                                        xsVar = t0Var2.I;
                                        xsVar.f(str6, "Activity created with referrer");
                                        if (j1Var.f35597d.K(null, e0.G0)) {
                                            if (bundleZ0 != null) {
                                                k2Var.F(str, bundleZ0, "_cmp");
                                                aVar.x(bundleZ0, str);
                                            } else {
                                                j1.l(t0Var2);
                                                xsVar.f(str6, "Referrer does not contain valid parameters");
                                            }
                                            j1Var.G.getClass();
                                            k2Var.J("auto", "_ldl", null, true, System.currentTimeMillis());
                                        } else if (str6.contains("gclid") || (!str6.contains("utm_campaign") && !str6.contains("utm_source") && !str6.contains("utm_medium") && !str6.contains("utm_term") && !str6.contains("utm_content"))) {
                                            j1.l(t0Var2);
                                            xsVar.e(str7);
                                        } else if (!TextUtils.isEmpty(str6)) {
                                            j1Var.G.getClass();
                                            k2Var.J("auto", "_ldl", str6, true, System.currentTimeMillis());
                                        }
                                    }
                                } else {
                                    t0Var = t0Var3;
                                }
                                bundleZ0 = e4Var.z0(Uri.parse("https://google.com/search?".concat(str6)));
                                if (bundleZ0 != null) {
                                    bundleZ0.putString("_cis", "referrer");
                                }
                                str = (String) this.f35358b;
                                if (this.f35360d) {
                                    e4 e4Var3 = j1Var.E;
                                    j1.j(e4Var3);
                                    bundleZ1 = e4Var3.z0(uri);
                                    if (bundleZ1 != null) {
                                        bundleZ1.putString("_cis", "intent");
                                        if (bundleZ1.containsKey("gclid")) {
                                        }
                                        k2Var.F(str, bundleZ1, "_cmp");
                                        aVar.x(bundleZ1, str);
                                    } else {
                                        str7 = "Activity created with data 'referrer' without required params";
                                    }
                                } else {
                                    str7 = "Activity created with data 'referrer' without required params";
                                }
                                if (!TextUtils.isEmpty(str6)) {
                                    j1.l(t0Var);
                                    t0Var2 = t0Var;
                                    xsVar = t0Var2.I;
                                    xsVar.f(str6, "Activity created with referrer");
                                    if (j1Var.f35597d.K(null, e0.G0)) {
                                        if (str6.contains("gclid")) {
                                        }
                                        j1.l(t0Var2);
                                        xsVar.e(str7);
                                    } else {
                                        if (bundleZ0 != null) {
                                            k2Var.F(str, bundleZ0, "_cmp");
                                            aVar.x(bundleZ0, str);
                                        } else {
                                            j1.l(t0Var2);
                                            xsVar.f(str6, "Referrer does not contain valid parameters");
                                        }
                                        j1Var.G.getClass();
                                        k2Var.J("auto", "_ldl", null, true, System.currentTimeMillis());
                                    }
                                }
                            } catch (RuntimeException e10) {
                                e = e10;
                                iVar = iVar;
                                t0 t0Var5 = ((j1) ((k2) iVar.f23786b).f20791a).f35599f;
                                j1.l(t0Var5);
                                t0Var5.f35750f.f(e, "Throwable caught in handleReferrerForOnActivityCreated");
                                return;
                            }
                        }
                        bundleZ0 = null;
                        str = (String) this.f35358b;
                        if (this.f35360d) {
                            e4 e4Var4 = j1Var.E;
                            j1.j(e4Var4);
                            bundleZ1 = e4Var4.z0(uri);
                            if (bundleZ1 != null) {
                                bundleZ1.putString("_cis", "intent");
                                if (bundleZ1.containsKey("gclid")) {
                                }
                                k2Var.F(str, bundleZ1, "_cmp");
                                aVar.x(bundleZ1, str);
                            } else {
                                str7 = "Activity created with data 'referrer' without required params";
                            }
                        } else {
                            str7 = "Activity created with data 'referrer' without required params";
                        }
                        if (!TextUtils.isEmpty(str6)) {
                            j1.l(t0Var);
                            t0Var2 = t0Var;
                            xsVar = t0Var2.I;
                            xsVar.f(str6, "Activity created with referrer");
                            if (j1Var.f35597d.K(null, e0.G0)) {
                                if (str6.contains("gclid")) {
                                }
                                j1.l(t0Var2);
                                xsVar.e(str7);
                            } else {
                                if (bundleZ0 != null) {
                                    k2Var.F(str, bundleZ0, "_cmp");
                                    aVar.x(bundleZ0, str);
                                } else {
                                    j1.l(t0Var2);
                                    xsVar.f(str6, "Referrer does not contain valid parameters");
                                }
                                j1Var.G.getClass();
                                k2Var.J("auto", "_ldl", null, true, System.currentTimeMillis());
                            }
                        }
                    } catch (RuntimeException e11) {
                        e = e11;
                        t0 t0Var6 = ((j1) ((k2) iVar.f23786b).f20791a).f35599f;
                        j1.l(t0Var6);
                        t0Var6.f35750f.f(e, "Throwable caught in handleReferrerForOnActivityCreated");
                        return;
                    }
                } catch (RuntimeException e12) {
                    e = e12;
                }
                break;
            default:
                g4 g4Var = (g4) this.f35361e;
                c3 c3Var = (c3) this.f35362f;
                h0 h0Var = c3Var.f35411d;
                j1 j1Var2 = (j1) c3Var.f20791a;
                if (h0Var == null) {
                    t0 t0Var7 = j1Var2.f35599f;
                    j1.l(t0Var7);
                    t0Var7.f35750f.e("Failed to send default event parameters to service");
                } else if (j1Var2.f35597d.K(null, e0.W0)) {
                    c3Var.R(h0Var, this.f35360d ? null : (t) this.f35358b, g4Var);
                } else {
                    try {
                        h0Var.I2((Bundle) this.f35359c, g4Var);
                        c3Var.M();
                    } catch (RemoteException e13) {
                        t0 t0Var8 = j1Var2.f35599f;
                        j1.l(t0Var8);
                        t0Var8.f35750f.f(e13, "Failed to send default event parameters to service");
                    }
                }
                break;
        }
    }

    public a2(ic.i iVar, boolean z2, Uri uri, String str, String str2) {
        this.f35360d = z2;
        this.f35361e = uri;
        this.f35358b = str;
        this.f35359c = str2;
        this.f35362f = iVar;
    }

    public a2(k2 k2Var, AtomicReference atomicReference, String str, String str2, boolean z2) {
        this.f35361e = atomicReference;
        this.f35358b = str;
        this.f35359c = str2;
        this.f35360d = z2;
        Objects.requireNonNull(k2Var);
        this.f35362f = k2Var;
    }

    public a2(c3 c3Var, g4 g4Var, boolean z2, t tVar, Bundle bundle) {
        this.f35361e = g4Var;
        this.f35360d = z2;
        this.f35358b = tVar;
        this.f35359c = bundle;
        Objects.requireNonNull(c3Var);
        this.f35362f = c3Var;
    }
}
