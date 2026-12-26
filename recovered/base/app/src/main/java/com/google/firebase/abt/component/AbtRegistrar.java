package com.google.firebase.abt.component;

import android.content.Context;
import bb.c;
import bb.k;
import cf.l3;
import com.google.firebase.components.ComponentRegistrar;
import java.util.Arrays;
import java.util.List;
import ta.a;
import va.b;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public class AbtRegistrar implements ComponentRegistrar {
    private static final String LIBRARY_NAME = "fire-abt";

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ a lambda$getComponents$0(c cVar) {
        return new a((Context) cVar.a(Context.class), cVar.c(b.class));
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    public List<bb.b> getComponents() {
        bb.a aVarB = bb.b.b(a.class);
        aVarB.f2227a = LIBRARY_NAME;
        aVarB.a(k.c(Context.class));
        aVarB.a(k.a(b.class));
        aVarB.C = new lb.a(13);
        return Arrays.asList(aVarB.b(), l3.s(LIBRARY_NAME, "21.1.1"));
    }
}
