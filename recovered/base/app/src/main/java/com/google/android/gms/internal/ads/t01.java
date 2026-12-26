package com.google.android.gms.internal.ads;

import android.util.Base64;
import com.google.common.util.concurrent.ListenableFuture;
import com.google.protobuf.CodedOutputStream;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.Callable;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class t01 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ra1 f13021a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final u01 f13022b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Set f13023c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f13024d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final zd f13025e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final e11 f13026f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final a41 f13027g;

    public t01(ra1 ra1Var, u01 u01Var, e11 e11Var, jz0 jz0Var, String str, zd zdVar, st1 st1Var, st1 st1Var2, st1 st1Var3, a41 a41Var) {
        this.f13021a = ra1Var;
        this.f13022b = u01Var;
        this.f13024d = str;
        this.f13026f = e11Var;
        this.f13025e = zdVar;
        this.f13027g = a41Var;
        int iOrdinal = jz0Var.ordinal();
        if (iOrdinal == 0) {
            this.f13023c = st1Var.zzb();
        } else if (iOrdinal == 1) {
            this.f13023c = st1Var2.zzb();
        } else {
            if (iOrdinal != 2) {
                throw new IllegalStateException();
            }
            this.f13023c = st1Var3.zzb();
        }
    }

    public final ListenableFuture a() {
        boolean z2;
        boolean z8;
        u01 u01Var = this.f13022b;
        synchronized (u01Var) {
            z2 = u01Var.f13399d;
        }
        if (!z2) {
            return r41.f(Integer.toString(7));
        }
        e11 e11Var = this.f13026f;
        synchronized (e11Var) {
            z8 = e11Var.j;
        }
        if (!z8) {
            final int i4 = 1;
            return r41.F(this.f13021a, new Callable(this) { // from class: com.google.android.gms.internal.ads.s01

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public final /* synthetic */ t01 f12586b;

                {
                    this.f12586b = this;
                }

                @Override // java.util.concurrent.Callable
                public final Object call() {
                    String strEncodeToString;
                    switch (i4) {
                        case 0:
                            t01 t01Var = this.f12586b;
                            z31 z31VarA = t01Var.f13027g.a(101);
                            try {
                                z31VarA.a();
                                ne neVar = (ne) t01Var.f13025e.e();
                                String str = t01Var.f13024d;
                                u01 u01Var2 = t01Var.f13022b;
                                try {
                                    strEncodeToString = Base64.encodeToString(((af) u01Var2.d(str, neVar.b()).e()).b(), 11);
                                    break;
                                } catch (IllegalArgumentException unused) {
                                    u01Var2.getClass();
                                    zd zdVarH0 = ne.H0();
                                    zdVarH0.i(CodedOutputStream.DEFAULT_BUFFER_SIZE);
                                    strEncodeToString = Base64.encodeToString(u01Var2.b(str, true, ((ne) zdVarH0.e()).b()), 11);
                                }
                                z31VarA.c();
                                return strEncodeToString;
                            } catch (Throwable th2) {
                                try {
                                    z31VarA.b(th2);
                                    throw th2;
                                } catch (Throwable th3) {
                                    z31VarA.c();
                                    throw th3;
                                }
                            }
                        default:
                            t01 t01Var2 = this.f12586b;
                            String str2 = t01Var2.f13024d;
                            u01 u01Var3 = t01Var2.f13022b;
                            u01Var3.getClass();
                            zd zdVarH1 = ne.H0();
                            zdVarH1.i(16384);
                            return Base64.encodeToString(u01Var3.b(str2, true, ((ne) zdVarH1.e()).b()), 11);
                    }
                }
            });
        }
        Set set = this.f13023c;
        ArrayList arrayList = new ArrayList(set.size());
        Iterator it = set.iterator();
        while (it.hasNext()) {
            arrayList.add(((jy) this.f13021a).I((s11) it.next()));
        }
        v61 v61VarN = v61.n(arrayList);
        final int i10 = 0;
        Callable callable = new Callable(this) { // from class: com.google.android.gms.internal.ads.s01

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ t01 f12586b;

            {
                this.f12586b = this;
            }

            @Override // java.util.concurrent.Callable
            public final Object call() {
                String strEncodeToString;
                switch (i10) {
                    case 0:
                        t01 t01Var = this.f12586b;
                        z31 z31VarA = t01Var.f13027g.a(101);
                        try {
                            z31VarA.a();
                            ne neVar = (ne) t01Var.f13025e.e();
                            String str = t01Var.f13024d;
                            u01 u01Var2 = t01Var.f13022b;
                            try {
                                strEncodeToString = Base64.encodeToString(((af) u01Var2.d(str, neVar.b()).e()).b(), 11);
                                break;
                            } catch (IllegalArgumentException unused) {
                                u01Var2.getClass();
                                zd zdVarH0 = ne.H0();
                                zdVarH0.i(CodedOutputStream.DEFAULT_BUFFER_SIZE);
                                strEncodeToString = Base64.encodeToString(u01Var2.b(str, true, ((ne) zdVarH0.e()).b()), 11);
                            }
                            z31VarA.c();
                            return strEncodeToString;
                        } catch (Throwable th2) {
                            try {
                                z31VarA.b(th2);
                                throw th2;
                            } catch (Throwable th3) {
                                z31VarA.c();
                                throw th3;
                            }
                        }
                    default:
                        t01 t01Var2 = this.f12586b;
                        String str2 = t01Var2.f13024d;
                        u01 u01Var3 = t01Var2.f13022b;
                        u01Var3.getClass();
                        zd zdVarH1 = ne.H0();
                        zdVarH1.i(16384);
                        return Base64.encodeToString(u01Var3.b(str2, true, ((ne) zdVarH1.e()).b()), 11);
                }
            }
        };
        da1 da1Var = da1.f7227a;
        ca1 ca1Var = new ca1(v61VarN, false, false);
        ca1Var.L = new ba1(ca1Var, callable, da1Var);
        ca1Var.w();
        return ca1Var;
    }
}
