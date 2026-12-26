package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.RemoteException;
import android.view.View;
import android.webkit.WebView;
import com.unity3d.services.core.device.MimeTypes;
import java.util.Collections;
import java.util.Set;
import java.util.concurrent.Executor;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class o90 implements f90, ja1, p7.o, vr0, vr, wr, p50, lp0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f11246a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ o90 f11241b = new o90(0);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ o90 f11242c = new o90(1);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ o90 f11243d = new o90(2);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ o90 f11244e = new o90(3);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ o90 f11245f = new o90(4);
    public static final /* synthetic */ o90 C = new o90(5);
    public static final /* synthetic */ o90 D = new o90(6);
    public static final /* synthetic */ o90 E = new o90(7);
    public static final /* synthetic */ o90 F = new o90(8);
    public static final /* synthetic */ o90 G = new o90(9);
    public static final /* synthetic */ o90 H = new o90(10);
    public static final /* synthetic */ o90 I = new o90(11);
    public static final /* synthetic */ o90 J = new o90(12);
    public static final /* synthetic */ o90 K = new o90(16);
    public static final /* synthetic */ o90 L = new o90(17);
    public static final /* synthetic */ o90 M = new o90(18);
    public static final /* synthetic */ o90 N = new o90(19);
    public static final /* synthetic */ o90 O = new o90(22);
    public static final /* synthetic */ o90 P = new o90(23);
    public static final /* synthetic */ o90 Q = new o90(24);
    public static final /* synthetic */ o90 R = new o90(25);
    public static final /* synthetic */ o90 S = new o90(26);
    public static final /* synthetic */ o90 T = new o90(27);
    public static final /* synthetic */ o90 U = new o90(28);
    public static final /* synthetic */ o90 V = new o90(29);

    public /* synthetic */ o90(int i4) {
        this.f11246a = i4;
    }

    public static boolean e(Context context) {
        if (((Boolean) v7.r.f34166e.f34169c.a(yl.x6)).booleanValue()) {
            Boolean bool = (Boolean) o(new rl(context, 3));
            return bool != null && bool.booleanValue();
        }
        int i4 = z7.z.f37050b;
        a8.m.f("Omid flag is disabled");
        return false;
    }

    public static String f() {
        if (((Boolean) v7.r.f34166e.f34169c.a(yl.x6)).booleanValue()) {
            return "a.1.6.9-google_20260729";
        }
        return null;
    }

    public static void h(uu0 uu0Var) {
        if (((Boolean) v7.r.f34166e.f34169c.a(yl.x6)).booleanValue() && bp1.F.f11534b) {
            p(new pi0(uu0Var, 0));
        }
    }

    public static void i(uu0 uu0Var, View view) {
        p(new pa.k0(24, uu0Var, view));
    }

    public static final Set j(bf0 bf0Var, Executor executor) {
        return ((Boolean) en.f7677a.o()).booleanValue() ? Collections.singleton(new s90(bf0Var, executor)) : Collections.EMPTY_SET;
    }

    public static final ti0 k(int i4, int i10, WebView webView, String str, String str2, String str3) {
        if (((Boolean) v7.r.f34166e.f34169c.a(yl.x6)).booleanValue() && bp1.F.f11534b) {
            return (ti0) o(new qi0(i10, i4, webView, str, str2, str3));
        }
        return null;
    }

    public static bv0 l(String str) {
        if ("native".equals(str)) {
            return bv0.NATIVE;
        }
        return "javascript".equals(str) ? bv0.JAVASCRIPT : bv0.NONE;
    }

    public static zu0 m(String str) {
        int iHashCode = str.hashCode();
        if (iHashCode != -1104128070) {
            if (iHashCode != 1318088141) {
                if (iHashCode == 1988248512 && str.equals("onePixel")) {
                    return zu0.ONE_PIXEL;
                }
            } else if (str.equals("definedByJavascript")) {
                return zu0.DEFINED_BY_JAVASCRIPT;
            }
        } else if (str.equals("beginToRender")) {
            return zu0.BEGIN_TO_RENDER;
        }
        return zu0.UNSPECIFIED;
    }

    public static xu0 n(String str) {
        int iHashCode = str.hashCode();
        if (iHashCode == -382745961) {
            if (str.equals("htmlDisplay")) {
                return xu0.HTML_DISPLAY;
            }
            return null;
        }
        if (iHashCode == 112202875) {
            if (str.equals(MimeTypes.BASE_TYPE_VIDEO)) {
                return xu0.VIDEO;
            }
            return null;
        }
        if (iHashCode == 714893483 && str.equals("nativeDisplay")) {
            return xu0.NATIVE_DISPLAY;
        }
        return null;
    }

    public static final Object o(ri0 ri0Var) {
        try {
            return ri0Var.zza();
        } catch (RuntimeException e10) {
            u7.k.C.f33314h.e("omid exception", e10);
            return null;
        }
    }

    public static final void p(Runnable runnable) {
        try {
            runnable.run();
        } catch (RuntimeException e10) {
            u7.k.C.f33314h.e("omid exception", e10);
        }
    }

    @Override // com.google.android.gms.internal.ads.vr
    public /* synthetic */ Object a(JSONObject jSONObject) {
        return new rv(jSONObject);
    }

    @Override // p7.o
    public /* synthetic */ void b(mr mrVar) {
        int i4 = this.f11246a;
    }

    @Override // com.google.android.gms.internal.ads.p50
    /* JADX INFO: renamed from: zza */
    public /* synthetic */ v7.a2 mo44zza() {
        return null;
    }

    @Override // com.google.android.gms.internal.ads.wr
    public JSONObject zzb(Object obj) throws JSONException {
        uh0 uh0Var = (uh0) obj;
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        JSONObject jSONObject3 = new JSONObject();
        if (((Boolean) v7.r.f34166e.f34169c.a(yl.Va)).booleanValue()) {
            rv rvVar = uh0Var.f13593c;
            jSONObject2.put("ad_request_url", rvVar.f12531f);
            jSONObject2.put("ad_request_post_body", rvVar.f12528c);
        }
        rv rvVar2 = uh0Var.f13593c;
        jSONObject2.put("base_url", rvVar2.f12527b);
        jSONObject2.put("signals", uh0Var.f13592b);
        yh0 yh0Var = uh0Var.f13591a;
        jSONObject3.put("body", yh0Var.f14874c);
        jSONObject3.put("headers", v7.p.f34156g.f34157a.k(yh0Var.f14873b));
        jSONObject3.put("response_code", yh0Var.f14872a);
        jSONObject3.put("latency", yh0Var.f14875d);
        jSONObject.put("request", jSONObject2);
        jSONObject.put("response", jSONObject3);
        jSONObject.put("flags", rvVar2.f12533h);
        return jSONObject;
    }

    @Override // com.google.android.gms.internal.ads.f90
    /* JADX INFO: renamed from: zza */
    public void mo38zza(Object obj) {
        v7.b2 b2VarZzo = null;
        switch (this.f11246a) {
            case 0:
                ((n90) obj).h();
                break;
            case 1:
                ((n90) obj).c();
                break;
            case 2:
                ((r90) obj).zzi();
                break;
            case 3:
                ((v90) obj).r();
                break;
            case 4:
                ((v90) obj).w();
                break;
            case 5:
                x90 x90Var = (x90) obj;
                if (!x90Var.f14502d) {
                    x90Var.f14500b.a(x90Var.f14499a, x90Var.f14501c);
                    x90Var.f14502d = true;
                }
                break;
            case 6:
                ((fq) obj).l();
                break;
            case 7:
                ((fq) obj).c();
                break;
            case 8:
                v7.a2 a2VarR = ((od0) obj).f11295a.r();
                if (a2VarR != null) {
                    try {
                        b2VarZzo = a2VarR.zzo();
                        break;
                    } catch (RemoteException unused) {
                    }
                }
                if (b2VarZzo != null) {
                    try {
                        b2VarZzo.zzh();
                    } catch (RemoteException e10) {
                        int i4 = z7.z.f37050b;
                        a8.m.g("Unable to call onVideoEnd()", e10);
                        return;
                    }
                    break;
                }
                break;
            case 9:
                ((od0) obj).a();
                break;
            case 10:
                ((od0) obj).getClass();
                break;
            case 11:
                ((od0) obj).a();
                break;
            case 12:
                v7.a2 a2VarR2 = ((od0) obj).f11295a.r();
                if (a2VarR2 != null) {
                    try {
                        b2VarZzo = a2VarR2.zzo();
                        break;
                    } catch (RemoteException unused2) {
                    }
                }
                if (b2VarZzo != null) {
                    try {
                        b2VarZzo.zzg();
                    } catch (RemoteException e11) {
                        int i10 = z7.z.f37050b;
                        a8.m.g("Unable to call onVideoEnd()", e11);
                        return;
                    }
                    break;
                }
                break;
            case 13:
            case 14:
            case 15:
            case 16:
            case 17:
            case 18:
            case 19:
            case 20:
            case 21:
            case 22:
            default:
                ((v7.a1) obj).zzd();
                break;
            case 23:
                ((v7.x) obj).zze();
                break;
            case 24:
                ((v7.x) obj).zzf();
                break;
            case 25:
                ((v7.x) obj).zzi();
                break;
            case 26:
                ((v7.x) obj).c();
                break;
            case 27:
                ((v7.a0) obj).c();
                break;
            case 28:
                ((v7.a1) obj).h();
                break;
        }
    }

    @Override // com.google.android.gms.internal.ads.ja1
    /* JADX INFO: renamed from: zzb */
    public /* synthetic */ void mo41zzb(Object obj) {
        ((u00) obj).destroy();
    }

    private final /* synthetic */ void c(mr mrVar) {
    }

    private final /* synthetic */ void d(mr mrVar) {
    }

    @Override // com.google.android.gms.internal.ads.ja1
    public void g(Throwable th2) {
    }

    @Override // com.google.android.gms.internal.ads.vr0
    public /* synthetic */ Object zza(Object obj) {
        JSONObject jSONObject = (JSONObject) obj;
        z7.z.k("Ad request signals:");
        z7.z.k(jSONObject.toString(2));
        return jSONObject;
    }
}
