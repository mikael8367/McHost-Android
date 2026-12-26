package com.google.firebase;

import android.content.Context;
import android.os.Build;
import bb.a;
import bb.b;
import bb.k;
import bb.u;
import cf.l3;
import com.google.firebase.components.ComponentRegistrar;
import ic.m;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Executor;
import zb.c;
import zb.d;
import zb.e;
import zb.f;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public class FirebaseCommonRegistrar implements ComponentRegistrar {
    public static String a(String str) {
        return str.replace(' ', '_').replace('/', '_');
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    public final List getComponents() {
        String str;
        ArrayList arrayList = new ArrayList();
        a aVarB = b.b(xc.b.class);
        aVarB.a(new k(2, 0, xc.a.class));
        aVarB.C = new lb.a(17);
        arrayList.add(aVarB.b());
        u uVar = new u(xa.a.class, Executor.class);
        a aVar = new a(c.class, new Class[]{e.class, f.class});
        aVar.a(k.c(Context.class));
        aVar.a(k.c(ra.e.class));
        aVar.a(new k(2, 0, d.class));
        aVar.a(new k(1, 1, xc.b.class));
        aVar.a(new k(uVar, 1, 0));
        aVar.C = new m(uVar, 3);
        arrayList.add(aVar.b());
        arrayList.add(l3.s("fire-android", String.valueOf(Build.VERSION.SDK_INT)));
        arrayList.add(l3.s("fire-core", "22.2.1"));
        arrayList.add(l3.s("device-name", a(Build.PRODUCT)));
        arrayList.add(l3.s("device-model", a(Build.DEVICE)));
        arrayList.add(l3.s("device-brand", a(Build.BRAND)));
        arrayList.add(l3.x("android-target-sdk", new lb.a(5)));
        arrayList.add(l3.x("android-min-sdk", new lb.a(6)));
        arrayList.add(l3.x("android-platform", new lb.a(7)));
        arrayList.add(l3.x("android-installer", new lb.a(8)));
        try {
            vf.c.f34440b.getClass();
            str = "2.3.21";
        } catch (NoClassDefFoundError unused) {
            str = null;
        }
        if (str != null) {
            arrayList.add(l3.s("kotlin", str));
        }
        return arrayList;
    }
}
