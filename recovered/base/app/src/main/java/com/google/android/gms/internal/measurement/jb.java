package com.google.android.gms.internal.measurement;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import cf.hj;
import java.util.ArrayList;
import java.util.Collections;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class jb implements ka.j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f17362a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Context f17363b;

    public /* synthetic */ jb(Context context, int i4) {
        this.f17362a = i4;
        this.f17363b = context;
    }

    @Override // ka.j
    public Object get() {
        int i4 = this.f17362a;
        Context context = this.f17363b;
        switch (i4) {
            case 0:
                Object obj = ib.j;
                final v7.n nVar = new v7.n();
                nVar.f34143a = context;
                context.getClass();
                if (((ka.j) nVar.f34144b) == null) {
                    nVar.f34144b = ib.f17323m;
                }
                final int i10 = 1;
                if (((ka.j) nVar.f34145c) == null) {
                    nVar.f34145c = hj.m(new jb((Context) nVar.f34143a, i10));
                }
                if (((hb) nVar.f34146d) == null) {
                    nVar.f34146d = new ka.j() { // from class: com.google.android.gms.internal.measurement.hb
                        @Override // ka.j
                        public final Object get() {
                            int i11 = i10;
                            v7.n nVar2 = nVar;
                            switch (i11) {
                                case 0:
                                    Context context2 = (Context) nVar2.f34143a;
                                    Object obj2 = ib.j;
                                    try {
                                        ApplicationInfo applicationInfo = context2.getPackageManager().getApplicationInfo("com.google.android.gms", 0);
                                        applicationInfo.getClass();
                                        return new ka.h(applicationInfo);
                                    } catch (PackageManager.NameNotFoundException unused) {
                                        return ka.a.f25511a;
                                    }
                                default:
                                    return new ka.h(new wd((ka.j) nVar2.f34144b));
                            }
                        }
                    };
                }
                final int i11 = 0;
                if (((ka.j) nVar.f34147e) == null) {
                    Context context2 = (Context) nVar.f34143a;
                    ArrayList arrayList = new ArrayList();
                    pe peVar = new pe(new jb(context2));
                    new ConcurrentHashMap();
                    Collections.addAll(arrayList, peVar, new se());
                    nVar.f34147e = hj.m(new m6(arrayList, 11));
                }
                if (((hb) nVar.f34148f) == null) {
                    nVar.f34148f = new ka.j() { // from class: com.google.android.gms.internal.measurement.hb
                        @Override // ka.j
                        public final Object get() {
                            int i12 = i11;
                            v7.n nVar2 = nVar;
                            switch (i12) {
                                case 0:
                                    Context context3 = (Context) nVar2.f34143a;
                                    Object obj2 = ib.j;
                                    try {
                                        ApplicationInfo applicationInfo = context3.getPackageManager().getApplicationInfo("com.google.android.gms", 0);
                                        applicationInfo.getClass();
                                        return new ka.h(applicationInfo);
                                    } catch (PackageManager.NameNotFoundException unused) {
                                        return ka.a.f25511a;
                                    }
                                default:
                                    return new ka.h(new wd((ka.j) nVar2.f34144b));
                            }
                        }
                    };
                }
                return new ib((Context) nVar.f34143a, (ka.j) nVar.f34144b, (ka.j) nVar.f34145c, (hb) nVar.f34146d, (ka.j) nVar.f34147e, (hb) nVar.f34148f);
            case 1:
                Object obj2 = ib.j;
                return new zb(new va(context, b1.f17061a, com.google.android.gms.common.api.b.f5942l, com.google.android.gms.common.api.h.f5951c));
            default:
                Object obj3 = mb.f17462a;
                return fb.d(context);
        }
    }

    public jb(Context context) {
        this.f17362a = 3;
        new ConcurrentHashMap();
        h.e(context != null, "Context cannot be null", new Object[0]);
        this.f17363b = context.getApplicationContext();
    }
}
