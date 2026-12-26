package com.google.android.gms.internal.ads;

import android.content.Context;
import android.content.SharedPreferences;
import android.preference.PreferenceManager;
import com.unity3d.ads.core.data.datasource.AndroidTcfDataSource;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class cx implements SharedPreferences.OnSharedPreferenceChangeListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f7031a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final SharedPreferences f7032b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final z7.b0 f7033c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public String f7034d = "-1";

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f7035e = -1;

    public cx(Context context, z7.b0 b0Var) {
        this.f7032b = PreferenceManager.getDefaultSharedPreferences(context);
        this.f7033c = b0Var;
        this.f7031a = context;
    }

    public final void a(int i4, String str) {
        Context context;
        ul ulVar = yl.f15211t1;
        v7.r rVar = v7.r.f34166e;
        wl wlVar = rVar.f34169c;
        wl wlVar2 = rVar.f34169c;
        boolean zBooleanValue = ((Boolean) wlVar.a(ulVar)).booleanValue();
        boolean z2 = true;
        boolean z8 = (zBooleanValue && this.f7032b.getInt("IABTCF_gdprApplies", -1) == 0) ? false : true;
        if (!((Boolean) wlVar2.a(yl.f15160q1)).booleanValue() ? !((str.isEmpty() || str.charAt(0) != '1') && z8) : !(i4 == 0 || ((str.isEmpty() || (str.charAt(0) != '1' && !str.equals("-1"))) && z8))) {
            z2 = false;
        }
        this.f7033c.s(z2);
        if (((Boolean) wlVar2.a(yl.f15231u7)).booleanValue() && z2 && (context = this.f7031a) != null) {
            context.deleteDatabase("OfflineUpload.db");
        }
    }

    @Override // android.content.SharedPreferences.OnSharedPreferenceChangeListener
    public final void onSharedPreferenceChanged(SharedPreferences sharedPreferences, String str) {
        try {
            ul ulVar = yl.f15194s1;
            v7.r rVar = v7.r.f34166e;
            wl wlVar = rVar.f34169c;
            wl wlVar2 = rVar.f34169c;
            if (!((Boolean) wlVar.a(ulVar)).booleanValue()) {
                String string = sharedPreferences.getString("IABTCF_PurposeConsents", "-1");
                int i4 = sharedPreferences.getInt("gad_has_consent_for_cookies", -1);
                String strValueOf = String.valueOf(str);
                int iHashCode = strValueOf.hashCode();
                if (iHashCode == -2004976699) {
                    if (!strValueOf.equals("IABTCF_PurposeConsents") || string.equals("-1") || this.f7034d.equals(string)) {
                        return;
                    }
                    this.f7034d = string;
                    a(i4, string);
                    return;
                }
                if (iHashCode == -527267622 && strValueOf.equals("gad_has_consent_for_cookies") && ((Boolean) wlVar2.a(yl.f15160q1)).booleanValue() && i4 != -1 && this.f7035e != i4) {
                    this.f7035e = i4;
                    a(i4, string);
                    return;
                }
                return;
            }
            boolean zEquals = Objects.equals(str, "gad_has_consent_for_cookies");
            Context context = this.f7031a;
            z7.b0 b0Var = this.f7033c;
            if (zEquals) {
                int i10 = sharedPreferences.getInt("gad_has_consent_for_cookies", -1);
                b0Var.i();
                if (i10 != b0Var.f36956m) {
                    b0Var.s(true);
                    f9.f.t(context);
                }
                b0Var.b(i10);
                return;
            }
            if (Objects.equals(str, AndroidTcfDataSource.TCF_TCSTRING_KEY)) {
                String string2 = sharedPreferences.getString(str, "-1");
                b0Var.i();
                String str2 = b0Var.f36955l;
                b0Var.a(string2);
                if ((((Boolean) wlVar2.a(yl.f15211t1)).booleanValue() && sharedPreferences.getInt("IABTCF_gdprApplies", -1) == 0) || Objects.equals(string2, str2)) {
                    return;
                }
                b0Var.s(true);
                f9.f.t(context);
            }
        } catch (Throwable th2) {
            u7.k.C.f33314h.d("AdMobPlusIdlessListener.onSharedPreferenceChanged", th2);
            z7.z.l("onSharedPreferenceChanged, errorMessage = ", th2);
        }
    }
}
