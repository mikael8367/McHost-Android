package com.google.android.gms.internal.measurement;

import android.content.Context;
import android.net.Uri;
import android.util.Log;
import com.google.android.gms.internal.ads.ur;
import com.google.common.util.concurrent.ListenableFuture;
import java.io.IOException;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.logging.Level;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public abstract class ad implements ka.j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f17047a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final v8.j f17048b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public volatile int f17049c = -1;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public m6 f17050d;

    public ad(String str, v8.j jVar) {
        this.f17047a = str;
        this.f17048b = jVar;
    }

    public abstract Object a();

    public abstract Object b(String str);

    public abstract Object c(Object obj);

    public abstract Object d();

    public abstract void e(Object obj);

    /* JADX WARN: Code duplicated, block: B:48:0x00f6  */
    @Override // ka.j
    public final Object get() {
        ld ldVarC;
        Object objA;
        q.u uVar;
        ib ibVar;
        if (za.f17860e == null) {
            Object obj = ib.j;
            za.f17860e = new ur(4);
        }
        Context context = (Context) ib.f17321k.get();
        if (context == null) {
            synchronized (za.f17858c) {
            }
            throw new IllegalStateException("Must call PhenotypeContext.setContext() first");
        }
        ib ibVar2 = ib.f17322l;
        Object objC = null;
        if (ibVar2 == null) {
            Context context2 = context.getApplicationContext();
            try {
                kotlin.jvm.internal.m.f(context2, "context");
                Context applicationContext = context2.getApplicationContext();
                kotlin.jvm.internal.m.e(applicationContext, "getApplicationContext(...)");
                Class<?> cls = applicationContext.getClass();
                new StringBuilder(String.valueOf(cls).length() + 72);
                cls.toString();
                throw new IllegalStateException("Given application context does not implement GeneratedComponentManager: ".concat(String.valueOf(cls)));
            } catch (IllegalStateException unused) {
                synchronized (ib.j) {
                    try {
                        if (ib.f17322l != null) {
                            ibVar = ib.f17322l;
                        } else {
                            ibVar = (ib) new jb(context2, 0).get();
                            ib.f17322l = ibVar;
                            za.g(Level.CONFIG, ibVar.a(), null, "Application doesn't implement PhenotypeApplication interface, falling back to globally set context. See go/phenotype-flag#process-stable-init for more info.", new Object[0]);
                        }
                        ibVar2 = ibVar;
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
            }
        }
        int i4 = this.f17049c;
        if (i4 == -1 || i4 < ((AtomicInteger) this.f17050d.f17458b).get()) {
            synchronized (this) {
                try {
                    int i10 = this.f17049c;
                    if (i10 == -1) {
                        ib.b();
                        ibVar2.getClass();
                        ldVarC = this.f17048b.c(ibVar2);
                        this.f17050d = ldVarC.f17424g;
                    } else {
                        ldVarC = null;
                    }
                    int i11 = ((AtomicInteger) this.f17050d.f17458b).get();
                    if (i10 < i11) {
                        ib.b();
                        ibVar2.getClass();
                        ka.f fVarD = fb.d(ibVar2.f17325b);
                        if (fVarD.b()) {
                            eb ebVar = (eb) fVarD.a();
                            Uri uriA = gb.a();
                            String str = this.f17047a;
                            if (uriA != null) {
                                uVar = (q.u) ebVar.f17146a.get(uriA.toString());
                            } else {
                                ebVar.getClass();
                                uVar = null;
                            }
                            String str2 = uVar == null ? null : (String) uVar.get(str);
                            if (str2 == null) {
                                objA = null;
                            } else {
                                try {
                                    objA = b(str2);
                                } catch (IOException | IllegalArgumentException e10) {
                                    Log.e("FilePhenotypeFlags", "Invalid Phenotype flag value for flag ".concat(this.f17047a), e10);
                                    objA = null;
                                }
                            }
                        } else {
                            objA = null;
                        }
                        if (ldVarC == null) {
                            ldVarC = this.f17048b.c(ibVar2);
                        }
                        String str3 = ldVarC.f17420c;
                        int i12 = 1;
                        if (!ibVar2.f17325b.getPackageName().equals("com.android.vending") && !str3.startsWith("com.google.android.gms.measurement#")) {
                            ListenableFuture listenableFutureK = ((pa.v0) ibVar2.a()).k(new nd(ibVar2, str3));
                            listenableFutureK.a(new rd(listenableFutureK, i12), pa.d0.f29830a);
                        }
                        Object obj2 = ((la.x) ldVarC.a().f6010d).get(this.f17047a);
                        if (obj2 != null) {
                            try {
                                objC = c(obj2);
                            } catch (IOException | ClassCastException e11) {
                                Log.e("FilePhenotypeFlags", "Invalid Phenotype flag value for flag ".concat(this.f17047a), e11);
                            }
                        }
                        if (true != fVarD.b()) {
                            objA = objC;
                        }
                        if (objA == null) {
                            objA = a();
                        }
                        if (objA != null) {
                            e(objA);
                            this.f17049c = i11;
                        }
                    } else {
                        objA = d();
                    }
                } catch (Throwable th3) {
                    throw th3;
                }
            }
        } else {
            objA = d();
        }
        objA.getClass();
        return objA;
    }
}
