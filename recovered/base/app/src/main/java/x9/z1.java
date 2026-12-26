package x9;

import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Bundle;
import android.os.RemoteException;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Pair;
import com.google.android.gms.internal.ads.xs;
import com.unity3d.ads.core.domain.WebViewScreenCapture;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.HashMap;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class z1 extends n {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f35870e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ k2 f35871f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z1(k2 k2Var, r1 r1Var, int i4) {
        super(r1Var);
        this.f35870e = i4;
        switch (i4) {
            case 1:
                Objects.requireNonNull(k2Var);
                this.f35871f = k2Var;
                super(r1Var);
                break;
            case 2:
                Objects.requireNonNull(k2Var);
                this.f35871f = k2Var;
                super(r1Var);
                break;
            case 3:
                this.f35871f = k2Var;
                super(r1Var);
                break;
            default:
                Objects.requireNonNull(k2Var);
                this.f35871f = k2Var;
                break;
        }
    }

    /* JADX WARN: Code duplicated, block: B:47:0x0128  */
    /* JADX WARN: Code duplicated, block: B:49:0x0146  */
    /* JADX WARN: Code duplicated, block: B:51:0x0157  */
    /* JADX WARN: Code duplicated, block: B:57:0x0173  */
    /* JADX WARN: Code duplicated, block: B:58:0x0176  */
    /* JADX WARN: Code duplicated, block: B:61:0x017a  */
    /* JADX WARN: Code duplicated, block: B:63:0x0184  */
    /* JADX WARN: Code duplicated, block: B:66:0x0198  */
    /* JADX WARN: Code duplicated, block: B:67:0x019b  */
    /* JADX WARN: Code duplicated, block: B:69:0x01ae  */
    /* JADX WARN: Code duplicated, block: B:71:0x01dd  */
    /* JADX WARN: Code duplicated, block: B:74:0x01f6  */
    /* JADX WARN: Code duplicated, block: B:76:0x01f9  */
    /* JADX WARN: Code duplicated, block: B:77:0x01fb  */
    /* JADX WARN: Code duplicated, block: B:82:0x0289 A[Catch: IllegalArgumentException -> 0x0290, MalformedURLException -> 0x0292, TryCatch #5 {IllegalArgumentException -> 0x0290, MalformedURLException -> 0x0292, blocks: (B:80:0x0241, B:82:0x0289, B:87:0x0294, B:89:0x029a, B:91:0x02a2, B:92:0x02a8, B:93:0x02ac), top: B:116:0x0241 }] */
    /* JADX WARN: Code duplicated, block: B:89:0x029a A[Catch: IllegalArgumentException -> 0x0290, MalformedURLException -> 0x0292, TryCatch #5 {IllegalArgumentException -> 0x0290, MalformedURLException -> 0x0292, blocks: (B:80:0x0241, B:82:0x0289, B:87:0x0294, B:89:0x029a, B:91:0x02a2, B:92:0x02a8, B:93:0x02ac), top: B:116:0x0241 }] */
    /* JADX WARN: Code duplicated, block: B:91:0x02a2 A[Catch: IllegalArgumentException -> 0x0290, MalformedURLException -> 0x0292, TryCatch #5 {IllegalArgumentException -> 0x0290, MalformedURLException -> 0x0292, blocks: (B:80:0x0241, B:82:0x0289, B:87:0x0294, B:89:0x029a, B:91:0x02a2, B:92:0x02a8, B:93:0x02ac), top: B:116:0x0241 }] */
    /* JADX WARN: Code duplicated, block: B:97:0x02c6  */
    @Override // x9.n
    public final void a() {
        Pair pair;
        NetworkInfo activeNetworkInfo;
        c3 c3VarO;
        j1 j1Var;
        h0 h0Var;
        i iVarX2;
        Bundle bundle;
        String str;
        Boolean bool;
        int iOrdinal;
        int i4;
        String str2;
        String string;
        j1 j1Var2;
        URL url;
        String strConcat;
        switch (this.f35870e) {
            case 0:
                k2 k2Var = ((j1) this.f35871f.f20791a).I;
                j1.k(k2Var);
                new Thread(new y1(k2Var, 0)).start();
                break;
            case 1:
                this.f35871f.Y();
                break;
            case 2:
                this.f35871f.E();
                break;
            default:
                k2 k2Var2 = this.f35871f;
                j1 j1Var3 = (j1) k2Var2.f20791a;
                a1 a1Var = j1Var3.f35598e;
                t0 t0Var = j1Var3.f35599f;
                h1 h1Var = j1Var3.C;
                j1.l(h1Var);
                h1Var.x();
                n2 n2Var = j1Var3.K;
                j1.l(n2Var);
                j1 j1Var4 = (j1) n2Var.f20791a;
                j1.l(n2Var);
                String strE = j1Var3.q().E();
                Boolean boolM = j1Var3.f35597d.M("google_analytics_adid_collection_enabled");
                boolean z2 = false;
                if (boolM == null || boolM.booleanValue()) {
                    j1.j(a1Var);
                    j1 j1Var5 = (j1) a1Var.f20791a;
                    a1Var.x();
                    if (a1Var.F().i(u1.AD_STORAGE)) {
                        j1Var5.G.getClass();
                        long jElapsedRealtime = SystemClock.elapsedRealtime();
                        String str3 = a1Var.D;
                        if (str3 == null || jElapsedRealtime >= a1Var.F) {
                            a1Var.F = j1Var5.f35597d.G(strE, e0.f35452b) + jElapsedRealtime;
                            try {
                                t7.a aVarA = t7.b.a(j1Var5.f35593a);
                                a1Var.D = "";
                                String str4 = aVarA.f32862a;
                                if (str4 != null) {
                                    a1Var.D = str4;
                                }
                                a1Var.E = aVarA.f32863b;
                            } catch (Exception e10) {
                                t0 t0Var2 = j1Var5.f35599f;
                                j1.l(t0Var2);
                                t0Var2.I.f(e10, "Unable to get advertising id");
                                a1Var.D = "";
                            }
                            pair = new Pair(a1Var.D, Boolean.valueOf(a1Var.E));
                        } else {
                            pair = new Pair(str3, Boolean.valueOf(a1Var.E));
                        }
                    } else {
                        pair = new Pair("", Boolean.FALSE);
                    }
                    if (!((Boolean) pair.second).booleanValue() && !TextUtils.isEmpty((CharSequence) pair.first)) {
                        j1.l(n2Var);
                        n2Var.z();
                        ConnectivityManager connectivityManager = (ConnectivityManager) j1Var4.f35593a.getSystemService("connectivity");
                        if (connectivityManager != null) {
                            try {
                                activeNetworkInfo = connectivityManager.getActiveNetworkInfo();
                            } catch (SecurityException unused) {
                                activeNetworkInfo = null;
                            }
                        } else {
                            activeNetworkInfo = null;
                        }
                        if (activeNetworkInfo != null && activeNetworkInfo.isConnected()) {
                            StringBuilder sb2 = new StringBuilder();
                            c3 c3VarO2 = j1Var3.o();
                            c3VarO2.x();
                            c3VarO2.y();
                            if (!c3VarO2.F()) {
                                k2 k2Var3 = j1Var3.I;
                                j1.k(k2Var3);
                                j1 j1Var6 = (j1) k2Var3.f20791a;
                                k2Var3.x();
                                c3VarO = j1Var6.o();
                                j1Var = (j1) c3VarO.f20791a;
                                c3VarO.x();
                                c3VarO.y();
                                h0Var = c3VarO.f35411d;
                                if (h0Var == null) {
                                    c3VarO.E();
                                    t0 t0Var3 = j1Var.f35599f;
                                    j1.l(t0Var3);
                                    t0Var3.I.e("Failed to get consents; not connected to service yet.");
                                } else {
                                    try {
                                        iVarX2 = h0Var.x2(c3VarO.P(false));
                                        c3VarO.M();
                                    } catch (RemoteException e11) {
                                        t0 t0Var4 = j1Var.f35599f;
                                        j1.l(t0Var4);
                                        t0Var4.f35750f.f(e11, "Failed to get consents; remote exception");
                                        iVarX2 = null;
                                    }
                                    if (iVarX2 != null) {
                                        bundle = iVarX2.f35577a;
                                    } else {
                                        bundle = null;
                                    }
                                    if (bundle == null) {
                                        i4 = j1Var3.X;
                                        j1Var3.X = i4 + 1;
                                        z2 = i4 < 10;
                                        j1.l(t0Var);
                                        xs xsVar = t0Var.I;
                                        StringBuilder sb3 = new StringBuilder(69);
                                        sb3.append("Failed to retrieve DMA consent from the service, ");
                                        if (i4 < 10) {
                                            str2 = "Retrying.";
                                        } else {
                                            str2 = "Skipping.";
                                        }
                                        xsVar.f(Integer.valueOf(j1Var3.X), l.c.n(sb3, str2, " retryCount"));
                                    } else {
                                        v1 v1VarB = v1.b(100, bundle);
                                        sb2.append("&gcs=");
                                        sb2.append(v1VarB.f());
                                        o oVarC = o.c(100, bundle);
                                        str = oVarC.f35657d;
                                        sb2.append("&dma=");
                                        Boolean bool2 = oVarC.f35656c;
                                        bool = Boolean.FALSE;
                                        sb2.append(!Objects.equals(bool2, bool) ? 1 : 0);
                                        if (!TextUtils.isEmpty(str)) {
                                            sb2.append("&dma_cps=");
                                            sb2.append(str);
                                        }
                                        iOrdinal = v1.d(bundle.getString("ad_personalization")).ordinal();
                                        if (iOrdinal != 2) {
                                            if (iOrdinal != 3) {
                                                bool = null;
                                            } else {
                                                bool = Boolean.TRUE;
                                            }
                                        }
                                        int i10 = !Objects.equals(bool, Boolean.TRUE) ? 1 : 0;
                                        sb2.append("&npa=");
                                        sb2.append(i10);
                                        j1.l(t0Var);
                                        t0Var.J.f(sb2, "Consent query parameters to Bow");
                                        e4 e4Var = j1Var3.E;
                                        j1.j(e4Var);
                                        ((j1) j1Var3.q().f20791a).f35597d.E();
                                        String str5 = (String) pair.first;
                                        long jA = a1Var.Q.a() - 1;
                                        string = sb2.toString();
                                        j1Var2 = (j1) e4Var.f20791a;
                                        try {
                                            w8.z.e(str5);
                                            w8.z.e(strE);
                                            strConcat = "https://www.googleadservices.com/pagead/conversion/app/deeplink?id_type=adid&sdk_version=" + ("v161000." + e4Var.j0()) + "&rdid=" + str5 + "&bundleid=" + strE + "&retry=" + jA;
                                            if (strE.equals(j1Var2.f35597d.B("debug.deferred.deeplink"))) {
                                                strConcat = strConcat.concat("&ddl_test=1");
                                            }
                                            if (!string.isEmpty()) {
                                                if (string.charAt(0) != '&') {
                                                    strConcat = strConcat.concat("&");
                                                }
                                                strConcat = strConcat.concat(string);
                                            }
                                            url = new URL(strConcat);
                                        } catch (IllegalArgumentException e12) {
                                            e = e12;
                                            t0 t0Var5 = j1Var2.f35599f;
                                            j1.l(t0Var5);
                                            t0Var5.f35750f.f(e.getMessage(), "Failed to create BOW URL for Deferred Deep Link. exception");
                                            url = null;
                                        } catch (MalformedURLException e13) {
                                            e = e13;
                                            t0 t0Var6 = j1Var2.f35599f;
                                            j1.l(t0Var6);
                                            t0Var6.f35750f.f(e.getMessage(), "Failed to create BOW URL for Deferred Deep Link. exception");
                                            url = null;
                                        }
                                        if (url != null) {
                                            j1.l(n2Var);
                                            b1 b1Var = new b1(j1Var3);
                                            n2Var.z();
                                            h1 h1Var2 = j1Var4.C;
                                            j1.l(h1Var2);
                                            h1Var2.L(new v0(n2Var, strE, url, (byte[]) null, (HashMap) null, b1Var));
                                        }
                                    }
                                }
                                iVarX2 = null;
                                if (iVarX2 != null) {
                                    bundle = iVarX2.f35577a;
                                } else {
                                    bundle = null;
                                }
                                if (bundle == null) {
                                    i4 = j1Var3.X;
                                    j1Var3.X = i4 + 1;
                                    if (i4 < 10) {
                                    }
                                    j1.l(t0Var);
                                    xs xsVar2 = t0Var.I;
                                    StringBuilder sb4 = new StringBuilder(69);
                                    sb4.append("Failed to retrieve DMA consent from the service, ");
                                    if (i4 < 10) {
                                        str2 = "Retrying.";
                                    } else {
                                        str2 = "Skipping.";
                                    }
                                    xsVar2.f(Integer.valueOf(j1Var3.X), l.c.n(sb4, str2, " retryCount"));
                                } else {
                                    v1 v1VarB2 = v1.b(100, bundle);
                                    sb2.append("&gcs=");
                                    sb2.append(v1VarB2.f());
                                    o oVarC2 = o.c(100, bundle);
                                    str = oVarC2.f35657d;
                                    sb2.append("&dma=");
                                    Boolean bool3 = oVarC2.f35656c;
                                    bool = Boolean.FALSE;
                                    sb2.append(!Objects.equals(bool3, bool) ? 1 : 0);
                                    if (!TextUtils.isEmpty(str)) {
                                        sb2.append("&dma_cps=");
                                        sb2.append(str);
                                    }
                                    iOrdinal = v1.d(bundle.getString("ad_personalization")).ordinal();
                                    if (iOrdinal != 2) {
                                        if (iOrdinal != 3) {
                                            bool = null;
                                        } else {
                                            bool = Boolean.TRUE;
                                        }
                                    }
                                    int i11 = !Objects.equals(bool, Boolean.TRUE) ? 1 : 0;
                                    sb2.append("&npa=");
                                    sb2.append(i11);
                                    j1.l(t0Var);
                                    t0Var.J.f(sb2, "Consent query parameters to Bow");
                                    e4 e4Var2 = j1Var3.E;
                                    j1.j(e4Var2);
                                    ((j1) j1Var3.q().f20791a).f35597d.E();
                                    String str6 = (String) pair.first;
                                    long jA2 = a1Var.Q.a() - 1;
                                    string = sb2.toString();
                                    j1Var2 = (j1) e4Var2.f20791a;
                                    w8.z.e(str6);
                                    w8.z.e(strE);
                                    strConcat = "https://www.googleadservices.com/pagead/conversion/app/deeplink?id_type=adid&sdk_version=" + ("v161000." + e4Var2.j0()) + "&rdid=" + str6 + "&bundleid=" + strE + "&retry=" + jA2;
                                    if (strE.equals(j1Var2.f35597d.B("debug.deferred.deeplink"))) {
                                        strConcat = strConcat.concat("&ddl_test=1");
                                    }
                                    if (!string.isEmpty()) {
                                        if (string.charAt(0) != '&') {
                                            strConcat = strConcat.concat("&");
                                        }
                                        strConcat = strConcat.concat(string);
                                    }
                                    url = new URL(strConcat);
                                    if (url != null) {
                                        j1.l(n2Var);
                                        b1 b1Var2 = new b1(j1Var3);
                                        n2Var.z();
                                        h1 h1Var3 = j1Var4.C;
                                        j1.l(h1Var3);
                                        h1Var3.L(new v0(n2Var, strE, url, (byte[]) null, (HashMap) null, b1Var2));
                                    }
                                }
                                break;
                            } else {
                                e4 e4Var3 = ((j1) c3VarO2.f20791a).E;
                                j1.j(e4Var3);
                                if (e4Var3.j0() >= 234200) {
                                    k2 k2Var4 = j1Var3.I;
                                    j1.k(k2Var4);
                                    j1 j1Var7 = (j1) k2Var4.f20791a;
                                    k2Var4.x();
                                    c3VarO = j1Var7.o();
                                    j1Var = (j1) c3VarO.f20791a;
                                    c3VarO.x();
                                    c3VarO.y();
                                    h0Var = c3VarO.f35411d;
                                    if (h0Var == null) {
                                        c3VarO.E();
                                        t0 t0Var7 = j1Var.f35599f;
                                        j1.l(t0Var7);
                                        t0Var7.I.e("Failed to get consents; not connected to service yet.");
                                    } else {
                                        iVarX2 = h0Var.x2(c3VarO.P(false));
                                        c3VarO.M();
                                        if (iVarX2 != null) {
                                            bundle = iVarX2.f35577a;
                                        } else {
                                            bundle = null;
                                        }
                                        if (bundle == null) {
                                            i4 = j1Var3.X;
                                            j1Var3.X = i4 + 1;
                                            if (i4 < 10) {
                                            }
                                            j1.l(t0Var);
                                            xs xsVar3 = t0Var.I;
                                            StringBuilder sb5 = new StringBuilder(69);
                                            sb5.append("Failed to retrieve DMA consent from the service, ");
                                            if (i4 < 10) {
                                                str2 = "Retrying.";
                                            } else {
                                                str2 = "Skipping.";
                                            }
                                            xsVar3.f(Integer.valueOf(j1Var3.X), l.c.n(sb5, str2, " retryCount"));
                                        } else {
                                            v1 v1VarB3 = v1.b(100, bundle);
                                            sb2.append("&gcs=");
                                            sb2.append(v1VarB3.f());
                                            o oVarC3 = o.c(100, bundle);
                                            str = oVarC3.f35657d;
                                            sb2.append("&dma=");
                                            Boolean bool4 = oVarC3.f35656c;
                                            bool = Boolean.FALSE;
                                            sb2.append(!Objects.equals(bool4, bool) ? 1 : 0);
                                            if (!TextUtils.isEmpty(str)) {
                                                sb2.append("&dma_cps=");
                                                sb2.append(str);
                                            }
                                            iOrdinal = v1.d(bundle.getString("ad_personalization")).ordinal();
                                            if (iOrdinal != 2) {
                                                if (iOrdinal != 3) {
                                                    bool = null;
                                                } else {
                                                    bool = Boolean.TRUE;
                                                }
                                            }
                                            int i12 = !Objects.equals(bool, Boolean.TRUE) ? 1 : 0;
                                            sb2.append("&npa=");
                                            sb2.append(i12);
                                            j1.l(t0Var);
                                            t0Var.J.f(sb2, "Consent query parameters to Bow");
                                            e4 e4Var4 = j1Var3.E;
                                            j1.j(e4Var4);
                                            ((j1) j1Var3.q().f20791a).f35597d.E();
                                            String str7 = (String) pair.first;
                                            long jA3 = a1Var.Q.a() - 1;
                                            string = sb2.toString();
                                            j1Var2 = (j1) e4Var4.f20791a;
                                            w8.z.e(str7);
                                            w8.z.e(strE);
                                            strConcat = "https://www.googleadservices.com/pagead/conversion/app/deeplink?id_type=adid&sdk_version=" + ("v161000." + e4Var4.j0()) + "&rdid=" + str7 + "&bundleid=" + strE + "&retry=" + jA3;
                                            if (strE.equals(j1Var2.f35597d.B("debug.deferred.deeplink"))) {
                                                strConcat = strConcat.concat("&ddl_test=1");
                                            }
                                            if (!string.isEmpty()) {
                                                if (string.charAt(0) != '&') {
                                                    strConcat = strConcat.concat("&");
                                                }
                                                strConcat = strConcat.concat(string);
                                            }
                                            url = new URL(strConcat);
                                            if (url != null) {
                                                j1.l(n2Var);
                                                b1 b1Var3 = new b1(j1Var3);
                                                n2Var.z();
                                                h1 h1Var4 = j1Var4.C;
                                                j1.l(h1Var4);
                                                h1Var4.L(new v0(n2Var, strE, url, (byte[]) null, (HashMap) null, b1Var3));
                                            }
                                        }
                                    }
                                    iVarX2 = null;
                                    if (iVarX2 != null) {
                                        bundle = iVarX2.f35577a;
                                    } else {
                                        bundle = null;
                                    }
                                    if (bundle == null) {
                                        i4 = j1Var3.X;
                                        j1Var3.X = i4 + 1;
                                        if (i4 < 10) {
                                        }
                                        j1.l(t0Var);
                                        xs xsVar4 = t0Var.I;
                                        StringBuilder sb6 = new StringBuilder(69);
                                        sb6.append("Failed to retrieve DMA consent from the service, ");
                                        if (i4 < 10) {
                                            str2 = "Retrying.";
                                        } else {
                                            str2 = "Skipping.";
                                        }
                                        xsVar4.f(Integer.valueOf(j1Var3.X), l.c.n(sb6, str2, " retryCount"));
                                    } else {
                                        v1 v1VarB4 = v1.b(100, bundle);
                                        sb2.append("&gcs=");
                                        sb2.append(v1VarB4.f());
                                        o oVarC4 = o.c(100, bundle);
                                        str = oVarC4.f35657d;
                                        sb2.append("&dma=");
                                        Boolean bool5 = oVarC4.f35656c;
                                        bool = Boolean.FALSE;
                                        sb2.append(!Objects.equals(bool5, bool) ? 1 : 0);
                                        if (!TextUtils.isEmpty(str)) {
                                            sb2.append("&dma_cps=");
                                            sb2.append(str);
                                        }
                                        iOrdinal = v1.d(bundle.getString("ad_personalization")).ordinal();
                                        if (iOrdinal != 2) {
                                            if (iOrdinal != 3) {
                                                bool = null;
                                            } else {
                                                bool = Boolean.TRUE;
                                            }
                                        }
                                        int i13 = !Objects.equals(bool, Boolean.TRUE) ? 1 : 0;
                                        sb2.append("&npa=");
                                        sb2.append(i13);
                                        j1.l(t0Var);
                                        t0Var.J.f(sb2, "Consent query parameters to Bow");
                                        e4 e4Var5 = j1Var3.E;
                                        j1.j(e4Var5);
                                        ((j1) j1Var3.q().f20791a).f35597d.E();
                                        String str8 = (String) pair.first;
                                        long jA4 = a1Var.Q.a() - 1;
                                        string = sb2.toString();
                                        j1Var2 = (j1) e4Var5.f20791a;
                                        w8.z.e(str8);
                                        w8.z.e(strE);
                                        strConcat = "https://www.googleadservices.com/pagead/conversion/app/deeplink?id_type=adid&sdk_version=" + ("v161000." + e4Var5.j0()) + "&rdid=" + str8 + "&bundleid=" + strE + "&retry=" + jA4;
                                        if (strE.equals(j1Var2.f35597d.B("debug.deferred.deeplink"))) {
                                            strConcat = strConcat.concat("&ddl_test=1");
                                        }
                                        if (!string.isEmpty()) {
                                            if (string.charAt(0) != '&') {
                                                strConcat = strConcat.concat("&");
                                            }
                                            strConcat = strConcat.concat(string);
                                        }
                                        url = new URL(strConcat);
                                        if (url != null) {
                                            j1.l(n2Var);
                                            b1 b1Var4 = new b1(j1Var3);
                                            n2Var.z();
                                            h1 h1Var5 = j1Var4.C;
                                            j1.l(h1Var5);
                                            h1Var5.L(new v0(n2Var, strE, url, (byte[]) null, (HashMap) null, b1Var4));
                                        }
                                    }
                                } else {
                                    e4 e4Var6 = j1Var3.E;
                                    j1.j(e4Var6);
                                    ((j1) j1Var3.q().f20791a).f35597d.E();
                                    String str9 = (String) pair.first;
                                    long jA5 = a1Var.Q.a() - 1;
                                    string = sb2.toString();
                                    j1Var2 = (j1) e4Var6.f20791a;
                                    w8.z.e(str9);
                                    w8.z.e(strE);
                                    strConcat = "https://www.googleadservices.com/pagead/conversion/app/deeplink?id_type=adid&sdk_version=" + ("v161000." + e4Var6.j0()) + "&rdid=" + str9 + "&bundleid=" + strE + "&retry=" + jA5;
                                    if (strE.equals(j1Var2.f35597d.B("debug.deferred.deeplink"))) {
                                        strConcat = strConcat.concat("&ddl_test=1");
                                    }
                                    if (!string.isEmpty()) {
                                        if (string.charAt(0) != '&') {
                                            strConcat = strConcat.concat("&");
                                        }
                                        strConcat = strConcat.concat(string);
                                    }
                                    url = new URL(strConcat);
                                    if (url != null) {
                                        j1.l(n2Var);
                                        b1 b1Var5 = new b1(j1Var3);
                                        n2Var.z();
                                        h1 h1Var6 = j1Var4.C;
                                        j1.l(h1Var6);
                                        h1Var6.L(new v0(n2Var, strE, url, (byte[]) null, (HashMap) null, b1Var5));
                                    }
                                }
                            }
                        } else {
                            j1.l(t0Var);
                            t0Var.E.e("Network is not available for Deferred Deep Link request. Skipping");
                        }
                    } else {
                        j1.l(t0Var);
                        t0Var.J.e("ADID unavailable to retrieve Deferred Deep Link. Skipping");
                    }
                } else {
                    j1.l(t0Var);
                    t0Var.J.e("ADID collection is disabled from Manifest. Skipping");
                }
                if (z2) {
                    k2Var2.O.b(WebViewScreenCapture.CACHE_TTL_MS);
                }
                break;
        }
    }
}
