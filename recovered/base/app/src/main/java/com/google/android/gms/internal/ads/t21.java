package com.google.android.gms.internal.ads;

import android.app.Activity;
import android.content.Context;
import android.view.InputEvent;
import android.view.MotionEvent;
import android.view.View;
import com.google.common.util.concurrent.ListenableFuture;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class t21 implements n21 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final j01 f13065a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final l31 f13066b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final g31 f13067c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ExecutorService f13068d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Executor f13069e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final p31 f13070f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final a41 f13071g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Object f13072h = new Object();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final String f13073i;
    public final long j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final long f13074k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final boolean f13075l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final boolean f13076m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final boolean f13077n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public e6 f13078o;

    public t21(j01 j01Var, l31 l31Var, g31 g31Var, p31 p31Var, a41 a41Var, bz0 bz0Var, ExecutorService executorService) {
        this.f13065a = j01Var;
        this.f13066b = l31Var;
        this.f13067c = g31Var;
        this.f13068d = executorService;
        this.f13070f = p31Var;
        this.f13071g = a41Var;
        this.f13073i = bz0Var.U();
        this.j = bz0Var.c0();
        this.f13074k = bz0Var.b0();
        this.f13075l = bz0Var.S();
        this.f13076m = bz0Var.T();
        boolean zN0 = bz0Var.n0();
        this.f13077n = zN0;
        this.f13069e = zN0 ? new ya1(executorService) : executorService;
    }

    @Override // com.google.android.gms.internal.ads.n21
    public final db1 a(Context context, View view, Activity activity) {
        return r41.F(this.f13068d, new mc0(this, context, view, activity, 5));
    }

    @Override // com.google.android.gms.internal.ads.n21
    public final db1 b(Context context) {
        return r41.F(this.f13068d, new a6.u(14, this, context, false));
    }

    @Override // com.google.android.gms.internal.ads.n21
    public final void c(InputEvent inputEvent) {
        if (!this.f13077n) {
            f(inputEvent);
            return;
        }
        if (inputEvent instanceof MotionEvent) {
            inputEvent = MotionEvent.obtain((MotionEvent) inputEvent);
        }
        this.f13069e.execute(new cr0(3, this, inputEvent));
    }

    @Override // com.google.android.gms.internal.ads.n21
    public final db1 d(Context context, String str, View view) {
        return r41.F(this.f13069e, new mc0(this, context, str, view, 6));
    }

    /* JADX WARN: Code duplicated, block: B:118:0x016d  */
    /* JADX WARN: Code duplicated, block: B:120:0x0174  */
    /* JADX WARN: Code duplicated, block: B:122:0x017b  */
    /* JADX WARN: Code duplicated, block: B:79:0x00eb  */
    /* JADX WARN: Code duplicated, block: B:94:0x011f A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:98:0x013a  */
    public final void e(HashMap map) {
        String strC;
        Long lValueOf;
        String strA0;
        z31 z31VarA;
        String str;
        String strL;
        String str2;
        Throwable cause;
        map.put("v", this.f13073i);
        ListenableFuture listenableFuture = (ListenableFuture) map.get("gs");
        ListenableFuture listenableFuture2 = (ListenableFuture) map.get("ai");
        a41 a41Var = this.f13071g;
        long jC0 = -1;
        String str3 = null;
        if (listenableFuture != null) {
            z31 z31VarA2 = a41Var.a(20107);
            try {
                try {
                    z31VarA2.a();
                    ne neVar = (ne) listenableFuture.get(this.f13074k, TimeUnit.MILLISECONDS);
                    if (neVar != null) {
                        if (neVar.E0()) {
                            xe xeVarF0 = neVar.F0();
                            if (xeVarF0.D()) {
                                qo1 qo1VarE = xeVarF0.E();
                                Charset charset = StandardCharsets.ISO_8859_1;
                                qo1VarE.getClass();
                                strL = qo1VarE.f() == 0 ? "" : qo1VarE.l();
                            } else {
                                strL = null;
                            }
                            try {
                                lValueOf = xeVarF0.z() ? Long.valueOf(xeVarF0.A()) : null;
                                try {
                                    strC = xeVarF0.B() ? xeVarF0.C() : null;
                                    str3 = strL;
                                } catch (ClassCastException e10) {
                                    e = e10;
                                    str2 = "E";
                                    z31VarA2.b(e);
                                    z31VarA2.c();
                                    String str4 = str2;
                                    strC = str3;
                                    str3 = strL;
                                    strA0 = str4;
                                    if (strA0.equals("E")) {
                                        z31VarA = a41Var.a(20108);
                                        try {
                                            z31VarA.a();
                                            str = (String) listenableFuture2.get(this.j, TimeUnit.MILLISECONDS);
                                            if (true != tt.n(str)) {
                                                strA0 = str;
                                            }
                                        } catch (ClassCastException e11) {
                                            z31VarA.b(e11);
                                        } catch (TimeoutException unused) {
                                            a41Var.b(20112);
                                        } catch (InterruptedException unused2) {
                                            Thread.currentThread().interrupt();
                                        } catch (ExecutionException e12) {
                                            e = e12;
                                            Throwable cause2 = e.getCause();
                                            if (cause2 != null) {
                                                e = cause2;
                                            }
                                            z31VarA.b(e);
                                        } finally {
                                            z31VarA.c();
                                        }
                                    }
                                    map.put("int", strA0);
                                    if (str3 != null) {
                                        map.put("att", str3);
                                    }
                                    if (lValueOf != null) {
                                        map.put("attts", lValueOf);
                                    }
                                    if (strC != null) {
                                        map.put("attkid", strC);
                                    }
                                    map.put("gv", Long.valueOf(jC0));
                                } catch (InterruptedException unused3) {
                                    strC = null;
                                    str3 = strL;
                                    strA0 = "E";
                                    Thread.currentThread().interrupt();
                                    z31VarA2.c();
                                    if (strA0.equals("E")) {
                                        z31VarA = a41Var.a(20108);
                                        z31VarA.a();
                                        str = (String) listenableFuture2.get(this.j, TimeUnit.MILLISECONDS);
                                        if (true != tt.n(str)) {
                                            strA0 = str;
                                        }
                                    }
                                    map.put("int", strA0);
                                    if (str3 != null) {
                                        map.put("att", str3);
                                    }
                                    if (lValueOf != null) {
                                        map.put("attts", lValueOf);
                                    }
                                    if (strC != null) {
                                        map.put("attkid", strC);
                                    }
                                    map.put("gv", Long.valueOf(jC0));
                                } catch (ExecutionException e13) {
                                    e = e13;
                                    str2 = "E";
                                    cause = e.getCause();
                                    if (cause != null) {
                                        e = cause;
                                    }
                                    z31VarA2.b(e);
                                    z31VarA2.c();
                                    String str5 = str2;
                                    strC = str3;
                                    str3 = strL;
                                    strA0 = str5;
                                    if (strA0.equals("E")) {
                                        z31VarA = a41Var.a(20108);
                                        z31VarA.a();
                                        str = (String) listenableFuture2.get(this.j, TimeUnit.MILLISECONDS);
                                        if (true != tt.n(str)) {
                                            strA0 = str;
                                        }
                                    }
                                    map.put("int", strA0);
                                    if (str3 != null) {
                                        map.put("att", str3);
                                    }
                                    if (lValueOf != null) {
                                        map.put("attts", lValueOf);
                                    }
                                    if (strC != null) {
                                        map.put("attkid", strC);
                                    }
                                    map.put("gv", Long.valueOf(jC0));
                                } catch (TimeoutException unused4) {
                                    strC = null;
                                    str3 = strL;
                                    strA0 = "E";
                                    a41Var.b(20111);
                                    z31VarA2.c();
                                    if (strA0.equals("E")) {
                                        z31VarA = a41Var.a(20108);
                                        z31VarA.a();
                                        str = (String) listenableFuture2.get(this.j, TimeUnit.MILLISECONDS);
                                        if (true != tt.n(str)) {
                                            strA0 = str;
                                        }
                                    }
                                    map.put("int", strA0);
                                    if (str3 != null) {
                                        map.put("att", str3);
                                    }
                                    if (lValueOf != null) {
                                        map.put("attts", lValueOf);
                                    }
                                    if (strC != null) {
                                        map.put("attkid", strC);
                                    }
                                    map.put("gv", Long.valueOf(jC0));
                                }
                            } catch (ClassCastException e14) {
                                e = e14;
                                lValueOf = null;
                            } catch (InterruptedException unused5) {
                                strC = null;
                                lValueOf = null;
                            } catch (ExecutionException e15) {
                                e = e15;
                                lValueOf = null;
                            } catch (TimeoutException unused6) {
                                strC = null;
                                lValueOf = null;
                            }
                        } else {
                            strC = null;
                            lValueOf = null;
                        }
                        try {
                            strA0 = neVar.A0().length() > 1 ? neVar.A0() : "E";
                            try {
                                if (neVar.B0()) {
                                    jC0 = neVar.C0();
                                }
                            } catch (ClassCastException e16) {
                                e = e16;
                                String str6 = strA0;
                                strL = str3;
                                str3 = strC;
                                str2 = str6;
                                z31VarA2.b(e);
                                z31VarA2.c();
                                String str7 = str2;
                                strC = str3;
                                str3 = strL;
                                strA0 = str7;
                                if (strA0.equals("E")) {
                                    z31VarA = a41Var.a(20108);
                                    z31VarA.a();
                                    str = (String) listenableFuture2.get(this.j, TimeUnit.MILLISECONDS);
                                    if (true != tt.n(str)) {
                                        strA0 = str;
                                    }
                                }
                                map.put("int", strA0);
                                if (str3 != null) {
                                    map.put("att", str3);
                                }
                                if (lValueOf != null) {
                                    map.put("attts", lValueOf);
                                }
                                if (strC != null) {
                                    map.put("attkid", strC);
                                }
                                map.put("gv", Long.valueOf(jC0));
                            } catch (InterruptedException unused7) {
                                Thread.currentThread().interrupt();
                            } catch (ExecutionException e17) {
                                e = e17;
                                String str8 = strA0;
                                strL = str3;
                                str3 = strC;
                                str2 = str8;
                                cause = e.getCause();
                                if (cause != null) {
                                    e = cause;
                                }
                                z31VarA2.b(e);
                                z31VarA2.c();
                                String str9 = str2;
                                strC = str3;
                                str3 = strL;
                                strA0 = str9;
                                if (strA0.equals("E")) {
                                    z31VarA = a41Var.a(20108);
                                    z31VarA.a();
                                    str = (String) listenableFuture2.get(this.j, TimeUnit.MILLISECONDS);
                                    if (true != tt.n(str)) {
                                        strA0 = str;
                                    }
                                }
                                map.put("int", strA0);
                                if (str3 != null) {
                                    map.put("att", str3);
                                }
                                if (lValueOf != null) {
                                    map.put("attts", lValueOf);
                                }
                                if (strC != null) {
                                    map.put("attkid", strC);
                                }
                                map.put("gv", Long.valueOf(jC0));
                            } catch (TimeoutException unused8) {
                                a41Var.b(20111);
                            }
                        } catch (ClassCastException e18) {
                            e = e18;
                            strL = str3;
                            str3 = strC;
                            str2 = "E";
                            z31VarA2.b(e);
                            z31VarA2.c();
                            String str10 = str2;
                            strC = str3;
                            str3 = strL;
                            strA0 = str10;
                            if (strA0.equals("E")) {
                                z31VarA = a41Var.a(20108);
                                z31VarA.a();
                                str = (String) listenableFuture2.get(this.j, TimeUnit.MILLISECONDS);
                                if (true != tt.n(str)) {
                                    strA0 = str;
                                }
                            }
                            map.put("int", strA0);
                            if (str3 != null) {
                                map.put("att", str3);
                            }
                            if (lValueOf != null) {
                                map.put("attts", lValueOf);
                            }
                            if (strC != null) {
                                map.put("attkid", strC);
                            }
                            map.put("gv", Long.valueOf(jC0));
                        } catch (InterruptedException unused9) {
                            strA0 = "E";
                            Thread.currentThread().interrupt();
                            z31VarA2.c();
                            if (strA0.equals("E")) {
                                z31VarA = a41Var.a(20108);
                                z31VarA.a();
                                str = (String) listenableFuture2.get(this.j, TimeUnit.MILLISECONDS);
                                if (true != tt.n(str)) {
                                    strA0 = str;
                                }
                            }
                            map.put("int", strA0);
                            if (str3 != null) {
                                map.put("att", str3);
                            }
                            if (lValueOf != null) {
                                map.put("attts", lValueOf);
                            }
                            if (strC != null) {
                                map.put("attkid", strC);
                            }
                            map.put("gv", Long.valueOf(jC0));
                        } catch (ExecutionException e19) {
                            e = e19;
                            strL = str3;
                            str3 = strC;
                            str2 = "E";
                            cause = e.getCause();
                            if (cause != null) {
                                e = cause;
                            }
                            z31VarA2.b(e);
                            z31VarA2.c();
                            String str11 = str2;
                            strC = str3;
                            str3 = strL;
                            strA0 = str11;
                            if (strA0.equals("E")) {
                                z31VarA = a41Var.a(20108);
                                z31VarA.a();
                                str = (String) listenableFuture2.get(this.j, TimeUnit.MILLISECONDS);
                                if (true != tt.n(str)) {
                                    strA0 = str;
                                }
                            }
                            map.put("int", strA0);
                            if (str3 != null) {
                                map.put("att", str3);
                            }
                            if (lValueOf != null) {
                                map.put("attts", lValueOf);
                            }
                            if (strC != null) {
                                map.put("attkid", strC);
                            }
                            map.put("gv", Long.valueOf(jC0));
                        } catch (TimeoutException unused10) {
                            strA0 = "E";
                            a41Var.b(20111);
                            z31VarA2.c();
                            if (strA0.equals("E")) {
                                z31VarA = a41Var.a(20108);
                                z31VarA.a();
                                str = (String) listenableFuture2.get(this.j, TimeUnit.MILLISECONDS);
                                if (true != tt.n(str)) {
                                    strA0 = str;
                                }
                            }
                            map.put("int", strA0);
                            if (str3 != null) {
                                map.put("att", str3);
                            }
                            if (lValueOf != null) {
                                map.put("attts", lValueOf);
                            }
                            if (strC != null) {
                                map.put("attkid", strC);
                            }
                            map.put("gv", Long.valueOf(jC0));
                        }
                    } else {
                        strC = null;
                        lValueOf = null;
                        strA0 = "E";
                    }
                } catch (Throwable th2) {
                    z31VarA2.c();
                    throw th2;
                }
            } catch (ClassCastException e20) {
                e = e20;
                strL = null;
                lValueOf = null;
            } catch (InterruptedException unused11) {
                strC = null;
                lValueOf = null;
            } catch (ExecutionException e21) {
                e = e21;
                strL = null;
                lValueOf = null;
            } catch (TimeoutException unused12) {
                strC = null;
                lValueOf = null;
            }
            z31VarA2.c();
        } else {
            strC = null;
            lValueOf = null;
            strA0 = "E";
        }
        if (strA0.equals("E") && listenableFuture2 != null) {
            z31VarA = a41Var.a(20108);
            z31VarA.a();
            str = (String) listenableFuture2.get(this.j, TimeUnit.MILLISECONDS);
            if (true != tt.n(str)) {
                strA0 = str;
            }
        }
        map.put("int", strA0);
        if (str3 != null) {
            map.put("att", str3);
        }
        if (lValueOf != null) {
            map.put("attts", lValueOf);
        }
        if (strC != null) {
            map.put("attkid", strC);
        }
        map.put("gv", Long.valueOf(jC0));
    }

    public final void f(InputEvent inputEvent) {
        try {
            synchronized (this.f13072h) {
                try {
                    e6 e6Var = this.f13078o;
                    if (e6Var != null) {
                        HashMap map = new HashMap();
                        map.put("evt", inputEvent);
                        ((ab.g) e6Var.f7566d).q(e6Var.f7564b, Optional.of(map));
                    } else {
                        this.f13071g.b(20105);
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        } catch (dc | gc e10) {
            this.f13071g.d(20104, e10);
        }
    }

    public final void g(ab.g gVar, byte[] bArr, boolean z2) {
        z31 z31VarA = this.f13071g.a(20102);
        try {
            try {
                z31VarA.a();
                synchronized (this.f13072h) {
                    this.f13078o = e6.a(gVar, bArr, z2);
                }
                z31VarA.c();
            } catch (dc e10) {
                e = e10;
                z31VarA.b(e);
                throw new bb.m(3, "r: 2", e);
            } catch (gc e11) {
                e = e11;
                z31VarA.b(e);
                throw new bb.m(3, "r: 2", e);
            } catch (Throwable th2) {
                z31VarA.b(th2);
                throw th2;
            }
        } catch (Throwable th3) {
            z31VarA.c();
            throw th3;
        }
    }

    public final String h(HashMap map) {
        String strG;
        a41 a41Var = this.f13071g;
        z31 z31VarA = a41Var.a(20110);
        try {
            z31VarA.a();
            synchronized (this.f13072h) {
                try {
                    e6 e6Var = this.f13078o;
                    if (e6Var == null) {
                        a41Var.b(20109);
                        strG = "";
                    } else {
                        byte[] bArr = (byte[]) ((ab.g) e6Var.f7566d).q(e6Var.f7563a, Optional.of(map));
                        h81 h81Var = j81.f9321e;
                        if (h81Var.f9324b != null) {
                            h81Var = new h81(h81Var.f9323a, (Character) null);
                        }
                        strG = h81Var.g(bArr.length, bArr);
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            z31VarA.c();
            return strG;
        } catch (Throwable th3) {
            try {
                z31VarA.b(th3);
                throw th3;
            } catch (Throwable th4) {
                z31VarA.c();
                throw th4;
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.n21
    public final String zza() {
        synchronized (this.f13072h) {
            try {
                e6 e6Var = this.f13078o;
                if (e6Var == null) {
                    return "3.960507516.-1";
                }
                return (String) e6Var.f7565c;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.n21
    public final ga1 zzb() {
        boolean z2 = this.f13076m;
        da1 da1Var = da1.f7227a;
        g31 g31Var = this.f13067c;
        if (z2) {
            return r41.V(g31Var.zzf(), new s21(this, 1), da1Var);
        }
        ga1 ga1VarS = ga1.s(g31Var.zzb());
        f21 f21Var = f21.f7837f;
        ExecutorService executorService = this.f13068d;
        final int i4 = 0;
        q91 q91VarT = r41.T(r41.N(ga1VarS, Throwable.class, f21Var, executorService), new y91(this) { // from class: com.google.android.gms.internal.ads.q21

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ t21 f11885b;

            {
                this.f11885b = this;
            }

            @Override // com.google.android.gms.internal.ads.y91
            public final ListenableFuture zza(Object obj) {
                switch (i4) {
                    case 0:
                        t21 t21Var = this.f11885b;
                        h01 h01Var = (h01) obj;
                        if (h01Var != null) {
                            j01 j01Var = t21Var.f13065a;
                            List listC = h01Var.C();
                            d01 d01Var = (d01) j01Var;
                            synchronized (d01Var.f7084m) {
                                od odVar = d01Var.f7087p;
                                odVar.c();
                                ((pd) odVar.f6964b).M((jp1) listC);
                                break;
                            }
                        }
                        if (t21Var.f13066b.a(h01Var)) {
                            return r41.V(t21Var.f13067c.zze(), new s21(t21Var, 0), da1.f7227a);
                        }
                        t21Var.f13071g.b(20103);
                        throw new bb.m(1);
                    default:
                        t21 t21Var2 = this.f11885b;
                        return t21Var2.f13075l ? r41.V(t21Var2.f13067c.zzf(), new s21(t21Var2, 1), da1.f7227a) : r41.z((Throwable) obj);
                }
            }
        }, executorService);
        final int i10 = 1;
        return r41.Q(q91VarT, Throwable.class, new y91(this) { // from class: com.google.android.gms.internal.ads.q21

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ t21 f11885b;

            {
                this.f11885b = this;
            }

            @Override // com.google.android.gms.internal.ads.y91
            public final ListenableFuture zza(Object obj) {
                switch (i10) {
                    case 0:
                        t21 t21Var = this.f11885b;
                        h01 h01Var = (h01) obj;
                        if (h01Var != null) {
                            j01 j01Var = t21Var.f13065a;
                            List listC = h01Var.C();
                            d01 d01Var = (d01) j01Var;
                            synchronized (d01Var.f7084m) {
                                od odVar = d01Var.f7087p;
                                odVar.c();
                                ((pd) odVar.f6964b).M((jp1) listC);
                                break;
                            }
                        }
                        if (t21Var.f13066b.a(h01Var)) {
                            return r41.V(t21Var.f13067c.zze(), new s21(t21Var, 0), da1.f7227a);
                        }
                        t21Var.f13071g.b(20103);
                        throw new bb.m(1);
                    default:
                        t21 t21Var2 = this.f11885b;
                        return t21Var2.f13075l ? r41.V(t21Var2.f13067c.zzf(), new s21(t21Var2, 1), da1.f7227a) : r41.z((Throwable) obj);
                }
            }
        }, da1Var);
    }

    @Override // com.google.android.gms.internal.ads.n21
    public final int zzg() {
        return 4;
    }
}
