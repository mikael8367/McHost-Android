package com.google.android.gms.internal.ads;

import android.text.TextUtils;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class up implements tp {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f13655a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final gg0 f13656b;

    public /* synthetic */ up(gg0 gg0Var, int i4) {
        this.f13655a = i4;
        this.f13656b = gg0Var;
    }

    @Override // com.google.android.gms.internal.ads.tp
    public final void e(Object obj, Map map) {
        switch (this.f13655a) {
            case 0:
                if (map == null || !map.containsKey("persistentData") || TextUtils.isEmpty((CharSequence) map.get("persistentData"))) {
                    return;
                }
                gg0 gg0Var = this.f13656b;
                String str = (String) map.get("persistentData");
                synchronized (gg0Var) {
                    gg0Var.f8293x = str;
                    u7.k.C.f33314h.g().g(gg0Var.f8293x);
                }
                return;
            default:
                if (map == null || !map.containsKey(HandleInvocationsFromAdViewer.KEY_EXTRAS)) {
                    return;
                }
                long j = Long.MAX_VALUE;
                if (map.containsKey("expires")) {
                    try {
                        j = Long.parseLong((String) map.get("expires"));
                        break;
                    } catch (NumberFormatException unused) {
                    }
                }
                gg0 gg0Var2 = this.f13656b;
                String str2 = (String) map.get(HandleInvocationsFromAdViewer.KEY_EXTRAS);
                synchronized (gg0Var2) {
                    gg0Var2.f8284o = str2;
                    gg0Var2.f8286q = j;
                    gg0Var2.m();
                }
                return;
        }
    }
}
