package com.unity3d.ads.core.data.datasource;

import af.i;
import android.content.Context;
import com.google.android.gms.internal.p000firebaseauthapi.f;
import kotlin.jvm.internal.m;
import vf.r;
import xg.h1;
import xg.k;
import xg.q0;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class AndroidAppSetIdDataSource {
    private final q0 _appSetIdFlow;
    private final Context applicationContext;
    private final q0 isCollecting;

    public AndroidAppSetIdDataSource(Context applicationContext) {
        m.f(applicationContext, "applicationContext");
        this.applicationContext = applicationContext;
        this.isCollecting = k.c(Boolean.FALSE);
        this._appSetIdFlow = k.c(null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final r invoke$lambda$1(AndroidAppSetIdDataSource androidAppSetIdDataSource, n8.b bVar) {
        String str = bVar.f28412a;
        m.e(str, "getId(...)");
        h1 h1Var = (h1) androidAppSetIdDataSource._appSetIdFlow;
        h1Var.getClass();
        h1Var.k(null, str);
        return r.f34459a;
    }

    public final String getAppSetId() {
        return (String) ((h1) this._appSetIdFlow).getValue();
    }

    public final void invoke() {
        h1 h1Var;
        Object value;
        Boolean bool;
        q0 q0Var = this.isCollecting;
        do {
            h1Var = (h1) q0Var;
            value = h1Var.getValue();
            bool = (Boolean) value;
            bool.getClass();
        } while (!h1Var.i(value, Boolean.TRUE));
        if (bool.booleanValue()) {
            return;
        }
        try {
            m.c(new f(this.applicationContext).a().addOnSuccessListener(new b7.b(new i(this, 12), 3)));
        } catch (Throwable unused) {
        }
    }
}
