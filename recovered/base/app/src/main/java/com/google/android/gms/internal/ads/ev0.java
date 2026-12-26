package com.google.android.gms.internal.ads;

import android.content.Context;
import android.content.pm.PackageManager;
import com.amazon.privacypass.PrivacyPass;
import com.amazon.privacypass.VerificationContext;
import com.amazon.privacypass.callback.AttestAPICallback;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.Collections;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class ev0 implements cv0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f7740a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final fv0 f7741b;

    public ev0(Context context) {
        this.f7740a = context;
        this.f7741b = fv0.a(context);
    }

    public final void a(tk0 tk0Var) {
        boolean zHasSystemFeature;
        boolean zBooleanValue;
        Map map;
        fv0 fv0Var = this.f7741b;
        boolean z2 = false;
        if (fv0Var.f8099b != null) {
            zBooleanValue = fv0Var.f8099b.booleanValue();
        } else {
            synchronized (fv0Var) {
                try {
                    if (fv0Var.f8099b != null) {
                        zHasSystemFeature = fv0Var.f8099b.booleanValue();
                    } else {
                        if (fv0Var.b()) {
                            try {
                                PackageManager packageManager = fv0Var.f8100c.getPackageManager();
                                if (packageManager == null) {
                                    fv0Var.f8099b = Boolean.FALSE;
                                } else {
                                    zHasSystemFeature = packageManager.hasSystemFeature("com.amazon.privacypass");
                                    fv0Var.f8099b = Boolean.valueOf(zHasSystemFeature);
                                }
                            } catch (SecurityException e10) {
                                bp1.r("Security exception when checking attestation capability", e10);
                                fv0Var.f8099b = Boolean.FALSE;
                            } catch (Exception e11) {
                                bp1.r("Unexpected error when checking attestation capability", e11);
                                fv0Var.f8099b = Boolean.FALSE;
                            }
                        } else {
                            fv0Var.f8099b = Boolean.FALSE;
                        }
                        zBooleanValue = false;
                    }
                    zBooleanValue = zHasSystemFeature;
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        if (zBooleanValue && (map = (Map) tk0Var.f13270b) != null) {
            String str = (String) map.get("verifierurl");
            String str2 = (String) ((Map) tk0Var.f13270b).get("version");
            if (str2 == null || str2.trim().isEmpty()) {
                str2 = "1.0";
            }
            if (str == null || str.trim().isEmpty()) {
                return;
            }
            try {
                new URL(str);
                if (str.startsWith("https://") || str.startsWith("http://")) {
                    z2 = true;
                }
            } catch (MalformedURLException unused) {
            }
            if (z2) {
                try {
                    PrivacyPass.getInstance(this.f7740a).attest(new VerificationContext(Collections.singletonList(str)), (AttestAPICallback) null, str2);
                } catch (IllegalArgumentException e12) {
                    bp1.r("Attestation failed: Invalid input parameters", e12);
                } catch (Exception e13) {
                    bp1.r("Attestation failed: unexpected error", e13);
                }
            }
        }
    }
}
