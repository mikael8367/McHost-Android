package com.google.firebase.analytics.connector.internal;

import android.content.Context;
import android.os.Bundle;
import bb.a;
import bb.c;
import bb.k;
import bb.n;
import cf.l3;
import com.google.android.gms.internal.measurement.v7;
import com.google.firebase.components.ComponentRegistrar;
import java.util.Arrays;
import java.util.List;
import ra.e;
import u8.d;
import va.b;
import w8.z;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public class AnalyticsConnectorRegistrar implements ComponentRegistrar {
    /* JADX INFO: Access modifiers changed from: private */
    public static b lambda$getComponents$0(c cVar) {
        e eVar = (e) cVar.a(e.class);
        Context context = (Context) cVar.a(Context.class);
        yb.c cVar2 = (yb.c) cVar.a(yb.c.class);
        z.h(eVar);
        z.h(context);
        z.h(cVar2);
        z.h(context.getApplicationContext());
        if (va.c.f34264c == null) {
            synchronized (va.c.class) {
                try {
                    if (va.c.f34264c == null) {
                        Bundle bundle = new Bundle(1);
                        eVar.a();
                        if ("[DEFAULT]".equals(eVar.f31527b)) {
                            ((n) cVar2).a(d.f33350d, kj.e.f26116d);
                            bundle.putBoolean("dataCollectionDefaultEnabled", eVar.j());
                        }
                        va.c.f34264c = new va.c(v7.e(context, bundle).f17714b);
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return va.c.f34264c;
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    public List<bb.b> getComponents() {
        a aVarB = bb.b.b(b.class);
        aVarB.a(k.c(e.class));
        aVarB.a(k.c(Context.class));
        aVarB.a(k.c(yb.c.class));
        aVarB.C = kj.d.f26109c;
        aVarB.c(2);
        return Arrays.asList(aVarB.b(), l3.s("fire-analytics", "23.2.0"));
    }
}
