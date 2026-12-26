package com.google.android.gms.internal.ads;

import android.text.TextUtils;
import com.unity3d.ads.core.domain.AndroidGetIsModulesInitEnabled;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class n30 implements k30 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f10756a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final gg0 f10757b;

    public /* synthetic */ n30(gg0 gg0Var, int i4) {
        this.f10756a = i4;
        this.f10757b = gg0Var;
    }

    @Override // com.google.android.gms.internal.ads.k30
    public final void a(HashMap map) {
        switch (this.f10756a) {
            case 0:
                String str = (String) map.get("gesture");
                if (!TextUtils.isEmpty(str)) {
                    int iHashCode = str.hashCode();
                    gg0 gg0Var = this.f10757b;
                    if (iHashCode == 97520651) {
                        if (str.equals("flick")) {
                            gg0Var.h(cg0.f6869c, true);
                        }
                    } else if (iHashCode == 109399814 && str.equals("shake")) {
                        gg0Var.h(cg0.f6868b, true);
                    }
                    gg0Var.h(cg0.f6867a, true);
                    break;
                }
                break;
            default:
                String str2 = (String) map.get("test_mode_enabled");
                if (!TextUtils.isEmpty(str2)) {
                    this.f10757b.b(str2.equals(AndroidGetIsModulesInitEnabled.ENABLE_MODULES_INIT_VALUE));
                    break;
                }
                break;
        }
    }
}
