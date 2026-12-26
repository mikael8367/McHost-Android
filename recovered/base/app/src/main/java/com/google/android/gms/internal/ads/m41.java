package com.google.android.gms.internal.ads;

import android.content.Context;
import android.content.Intent;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class m41 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final wb1 f10464c = new wb1("OverlayDisplayService");

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final Intent f10465d = new Intent("com.google.android.play.core.lmd.BIND_OVERLAY_DISPLAY_SERVICE").setPackage("com.android.vending");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final uj0 f10466a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f10467b;

    public m41(Context context) {
        if (p41.a(context)) {
            this.f10466a = new uj0(context.getApplicationContext(), f10464c, f10465d);
        } else {
            this.f10466a = null;
        }
        this.f10467b = context.getPackageName();
    }

    public static boolean b(String str) {
        if (str == null) {
            str = "";
        }
        return str.trim().isEmpty();
    }

    public static boolean c(n6.d dVar, String str, List list) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            if (!b((String) it.next())) {
                return true;
            }
        }
        f10464c.c(str, new Object[0]);
        byte b10 = (byte) (((byte) (((byte) (0 | 1)) | 2)) | 1);
        if (b10 == 3) {
            dVar.r(new i41(8160, null, 0, null));
            return false;
        }
        StringBuilder sb2 = new StringBuilder();
        if ((b10 & 1) == 0) {
            sb2.append(" statusCode");
        }
        if ((b10 & 2) == 0) {
            sb2.append(" uiMode");
        }
        throw new IllegalStateException("Missing required properties:".concat(sb2.toString()));
    }

    public final void a(j41 j41Var, n6.d dVar, int i4) {
        uj0 uj0Var = this.f10466a;
        if (uj0Var == null) {
            f10464c.c("error: %s", "Play Store not found.");
        } else if (c(dVar, "Failed to apply OverlayDisplayUpdateRequest: missing appId and sessionToken.", Arrays.asList(j41Var.f9274a, j41Var.f9275b))) {
            uj0Var.f(new yo0(9, uj0Var, new vz(this, j41Var, i4, dVar)));
        }
    }
}
