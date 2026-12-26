package u7;

import a8.m;
import android.content.Context;
import android.content.pm.PackageManager;
import android.os.AsyncTask;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.ViewGroup;
import android.webkit.WebView;
import com.google.ads.mediation.admob.AdMobAdapter;
import com.google.android.gms.internal.ads.bj;
import com.google.android.gms.internal.ads.fm;
import com.google.android.gms.internal.ads.hw0;
import com.google.android.gms.internal.ads.rm;
import com.google.android.gms.internal.ads.yv;
import java.util.TreeMap;
import v7.a0;
import v7.a1;
import v7.a2;
import v7.b3;
import v7.e3;
import v7.h3;
import v7.j0;
import v7.n;
import v7.r1;
import v7.u;
import v7.v0;
import v7.w1;
import v7.x;
import v7.x2;
import v7.y0;
import v7.y2;
import z7.z;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class j extends j0 {
    public AsyncTask C;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final a8.a f33301a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final e3 f33302b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Context f33303c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final n f33304d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public WebView f33305e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public x f33306f;

    public j(Context context, e3 e3Var, String str, a8.a aVar) {
        String strConcat;
        this.f33303c = context;
        this.f33301a = aVar;
        this.f33302b = e3Var;
        this.f33305e = new WebView(context);
        n nVar = new n();
        nVar.f34143a = context.getApplicationContext();
        nVar.f34144b = str;
        nVar.f34145c = new TreeMap();
        String packageName = context.getPackageName();
        try {
            String str2 = d9.b.a(context).c(0, context.getPackageName()).versionName;
            StringBuilder sb2 = new StringBuilder(String.valueOf(packageName).length() + 1 + String.valueOf(str2).length());
            sb2.append(packageName);
            sb2.append("-");
            sb2.append(str2);
            strConcat = sb2.toString();
        } catch (PackageManager.NameNotFoundException e10) {
            int i4 = z.f37050b;
            m.d("Unable to get package version name for reporting", e10);
            strConcat = String.valueOf(packageName).concat("-missing");
        }
        nVar.f34148f = strConcat;
        this.f33304d = nVar;
        i4(0);
        this.f33305e.setVerticalScrollBarEnabled(false);
        this.f33305e.getSettings().setJavaScriptEnabled(true);
        this.f33305e.setWebViewClient(new hw0(this, 3));
        this.f33305e.setOnTouchListener(new h());
    }

    @Override // v7.k0
    public final a2 B() {
        return null;
    }

    @Override // v7.k0
    public final void D1(y2 y2Var) {
        throw new IllegalStateException("Unused method");
    }

    @Override // v7.k0
    public final void G0(e3 e3Var) {
        throw new IllegalStateException("AdSize must be set before initialization");
    }

    @Override // v7.k0
    public final void I0() {
        throw new IllegalStateException("Unused method");
    }

    @Override // v7.k0
    public final void M2(yv yvVar) {
        throw new IllegalStateException("Unused method");
    }

    @Override // v7.k0
    public final long N() {
        return 0L;
    }

    @Override // v7.k0
    public final boolean P1(b3 b3Var) {
        w8.z.i(this.f33305e, "This Search Ad has already been torn down");
        n nVar = this.f33304d;
        TreeMap treeMap = (TreeMap) nVar.f34145c;
        x2 x2Var = b3Var.F;
        if (x2Var != null) {
            nVar.f34146d = x2Var.f34181a;
        }
        Bundle bundle = b3Var.I;
        Bundle bundle2 = bundle != null ? bundle.getBundle(AdMobAdapter.class.getName()) : null;
        if (bundle2 != null) {
            String str = (String) rm.f12447c.o();
            for (String str2 : bundle2.keySet()) {
                if (str.equals(str2)) {
                    nVar.f34147e = bundle2.getString(str2);
                } else if (str2.startsWith("csa_")) {
                    treeMap.put(str2.substring(4), bundle2.getString(str2));
                }
            }
            treeMap.put("SDKVersion", this.f33301a.f274a);
            if (((Boolean) rm.f12445a.o()).booleanValue()) {
                Bundle bundleU = f9.f.u((Context) nVar.f34143a, (String) rm.f12446b.o());
                for (String str3 : bundleU.keySet()) {
                    treeMap.put(str3, bundleU.get(str3).toString());
                }
            }
        }
        this.C = new i(this).execute(new Void[0]);
        return true;
    }

    @Override // v7.k0
    public final void R1(h3 h3Var) {
        throw new IllegalStateException("Unused method");
    }

    @Override // v7.k0
    public final void U2(String str) {
        throw new IllegalStateException("Unused method");
    }

    @Override // v7.k0
    public final void V(boolean z2) {
        throw new IllegalStateException("Unused method");
    }

    @Override // v7.k0
    public final void W2(fm fmVar) {
        throw new IllegalStateException("Unused method");
    }

    @Override // v7.k0
    public final String a() {
        return null;
    }

    @Override // v7.k0
    public final void b4(x xVar) {
        this.f33306f = xVar;
    }

    @Override // v7.k0
    public final boolean d() {
        return false;
    }

    @Override // v7.k0
    public final void e3(v0 v0Var) {
        throw new IllegalStateException("Unused method");
    }

    @Override // v7.k0
    public final v0 g() {
        throw new IllegalStateException("getIAppEventListener not implemented");
    }

    @Override // v7.k0
    public final void g2(bj bjVar) {
        throw new IllegalStateException("Unused method");
    }

    @Override // v7.k0
    public final void h() {
        w8.z.d("destroy must be called on the main UI thread.");
        this.C.cancel(true);
        this.f33305e.destroy();
        this.f33305e = null;
    }

    @Override // v7.k0
    public final String i() {
        throw new IllegalStateException("getAdUnitId not implemented");
    }

    public final void i4(int i4) {
        if (this.f33305e == null) {
            return;
        }
        this.f33305e.setLayoutParams(new ViewGroup.LayoutParams(-1, i4));
    }

    public final String j4() {
        String str = (String) this.f33304d.f34147e;
        if (true == TextUtils.isEmpty(str)) {
            str = "www.google.com";
        }
        String str2 = (String) rm.f12448d.o();
        return a4.a.j(new StringBuilder(String.valueOf(str).length() + 8 + String.valueOf(str2).length()), "https://", str, str2);
    }

    @Override // v7.k0
    public final void k0(u uVar) {
        throw new IllegalStateException("Unused method");
    }

    @Override // v7.k0
    public final void k2() {
        throw new IllegalStateException("Unused method");
    }

    @Override // v7.k0
    public final void o3(y0 y0Var) {
        throw new IllegalStateException("Unused method");
    }

    @Override // v7.k0
    public final x p() {
        throw new IllegalStateException("getIAdListener not implemented");
    }

    @Override // v7.k0
    public final void q() {
        throw new IllegalStateException("Unused method");
    }

    @Override // v7.k0
    public final boolean s() {
        return false;
    }

    @Override // v7.k0
    public final e9.a zza() {
        w8.z.d("getAdFrame must be called on the main UI thread.");
        return new e9.b(this.f33305e);
    }

    @Override // v7.k0
    public final boolean zzc() {
        return false;
    }

    @Override // v7.k0
    public final void zze() {
        w8.z.d("pause must be called on the main UI thread.");
    }

    @Override // v7.k0
    public final void zzf() {
        w8.z.d("resume must be called on the main UI thread.");
    }

    @Override // v7.k0
    public final Bundle zzj() {
        throw new IllegalStateException("Unused method");
    }

    @Override // v7.k0
    public final void zzk() {
        throw new IllegalStateException("Unused method");
    }

    @Override // v7.k0
    public final void zzl() {
        throw new IllegalStateException("Unused method");
    }

    @Override // v7.k0
    public final e3 zzm() {
        return this.f33302b;
    }

    @Override // v7.k0
    public final void zzo() {
        throw new IllegalStateException("Unused method");
    }

    @Override // v7.k0
    public final void zzp() {
        throw new IllegalStateException("Unused method");
    }

    @Override // v7.k0
    public final String zzr() {
        return null;
    }

    @Override // v7.k0
    public final w1 zzs() {
        return null;
    }

    @Override // v7.k0
    public final void L1(r1 r1Var) {
    }

    @Override // v7.k0
    public final void Z1(a1 a1Var) {
    }

    @Override // v7.k0
    public final void c0(long j) {
    }

    @Override // v7.k0
    public final void h0(e9.a aVar) {
    }

    @Override // v7.k0
    public final void h2(boolean z2) {
    }

    @Override // v7.k0
    public final void R3(b3 b3Var, a0 a0Var) {
    }
}
