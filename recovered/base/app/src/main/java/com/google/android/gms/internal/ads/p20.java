package com.google.android.gms.internal.ads;

import android.net.Uri;
import com.google.common.util.concurrent.ListenableFuture;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class p20 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Object f11494a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object f11495b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object f11496c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Object f11497d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Object f11498e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Object f11499f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Object f11500g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Object f11501h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Object f11502i;
    public Object j;

    public p20(q20 q20Var, a8.g gVar) {
        this.f11495b = q20Var;
        this.f11494a = gVar;
        wo0 wo0Var = new wo0(0, gVar);
        this.f11496c = new q30(wo0Var, 21);
        mt1 mt1Var = q20Var.f11841d;
        e20 e20Var = q20Var.f11847g;
        int i4 = 10;
        this.f11497d = new d50(mt1Var, e20Var, i4);
        wo0 wo0Var2 = new wo0(1, gVar);
        wo0 wo0Var3 = new wo0(2, gVar);
        wo0 wo0Var4 = new wo0(3, gVar);
        this.f11498e = new j50(e20Var, mt1Var, wo0Var2, wo0Var3, wo0Var4, 14);
        this.f11499f = new mn0(e20Var, 9);
        mt1 mt1Var2 = q20Var.F;
        this.f11500g = new fx(wo0Var, mt1Var2, mt1Var, 28);
        this.f11501h = new j50(mt1Var2, wo0Var4, wo0Var, mt1Var, new wo0(5, gVar), 15);
        this.f11502i = mt1.a(new mn0(q20Var.f11878x, 13));
        wo0 wo0Var5 = new wo0(4, gVar);
        mt1 mt1VarA = mt1.a(s80.C);
        mt1 mt1VarA2 = mt1.a(iz.f9215l);
        mt1 mt1VarA3 = mt1.a(yv0.g0);
        mt1 mt1VarA4 = mt1.a(r41.H);
        int i10 = pt1.f11738b;
        LinkedHashMap linkedHashMapD = hn1.d(4);
        linkedHashMapD.put(cs0.GMS_SIGNALS, mt1VarA);
        linkedHashMapD.put(cs0.BUILD_URL, mt1VarA2);
        linkedHashMapD.put(cs0.HTTP, mt1VarA3);
        linkedHashMapD.put(cs0.PRE_PROCESS, mt1VarA4);
        mt1 mt1VarA5 = mt1.a(new fx(wo0Var5, q20Var.f11847g, new pt1(linkedHashMapD), i4));
        int i11 = st1.f12923c;
        List list = Collections.EMPTY_LIST;
        ArrayList arrayList = new ArrayList(1);
        arrayList.add(mt1VarA5);
        this.j = mt1.a(new kn0(q20Var.f11841d, new j70(new st1(list, arrayList), 25)));
    }

    public void a(String str, String str2) {
        HashMap map = (HashMap) this.f11499f;
        if (map == null) {
            throw new IllegalStateException("Property \"autoMetadata\" has not been set");
        }
        map.put(str, str2);
    }

    public d7.h b() {
        String strY = ((String) this.f11494a) == null ? " transportName" : "";
        if (((d7.m) this.f11496c) == null) {
            strY = strY.concat(" encodedPayload");
        }
        if (((Long) this.f11497d) == null) {
            strY = l.c.y(strY, " eventMillis");
        }
        if (((Long) this.f11498e) == null) {
            strY = l.c.y(strY, " uptimeMillis");
        }
        if (((HashMap) this.f11499f) == null) {
            strY = l.c.y(strY, " autoMetadata");
        }
        if (strY.isEmpty()) {
            return new d7.h((String) this.f11494a, (Integer) this.f11495b, (d7.m) this.f11496c, ((Long) this.f11497d).longValue(), ((Long) this.f11498e).longValue(), (HashMap) this.f11499f, (Integer) this.f11500g, (String) this.f11501h, (byte[]) this.f11502i, (byte[]) this.j);
        }
        throw new IllegalStateException("Missing required properties:".concat(strY));
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0023 A[Catch: all -> 0x0017, TryCatch #1 {, blocks: (B:4:0x0003, B:6:0x0009, B:8:0x000f, B:13:0x001b, B:14:0x001d, B:16:0x0023, B:17:0x003f, B:18:0x0044), top: B:25:0x0003, inners: #0 }] */
    public ListenableFuture c(com.google.android.gms.internal.measurement.td tdVar, Executor executor) {
        ListenableFuture listenableFuture;
        synchronized (this.f11501h) {
            ListenableFuture listenableFuture2 = (ListenableFuture) this.j;
            if (listenableFuture2 == null || !listenableFuture2.isDone()) {
                if (((ListenableFuture) this.j) == null) {
                    this.j = pa.m0.e(((com.google.android.gms.internal.p000firebaseauthapi.j7) this.f11502i).N(com.google.android.gms.internal.measurement.lg.a(new com.google.android.gms.internal.measurement.jf(this, 0)), (pa.w0) this.f11497d));
                }
                listenableFuture = (ListenableFuture) this.j;
            } else {
                try {
                    pa.m0.b((ListenableFuture) this.j);
                } catch (ExecutionException unused) {
                    this.j = null;
                }
                if (((ListenableFuture) this.j) == null) {
                    this.j = pa.m0.e(((com.google.android.gms.internal.p000firebaseauthapi.j7) this.f11502i).N(com.google.android.gms.internal.measurement.lg.a(new com.google.android.gms.internal.measurement.jf(this, 0)), (pa.w0) this.f11497d));
                }
                listenableFuture = (ListenableFuture) this.j;
            }
            throw th;
        }
        return ((com.google.android.gms.internal.p000firebaseauthapi.j7) this.f11502i).N(com.google.android.gms.internal.measurement.lg.a(new com.google.android.gms.internal.measurement.w7(this, listenableFuture, tdVar, executor, 2)), pa.d0.f29830a);
    }

    public com.google.android.gms.internal.measurement.l0 d(Uri uri) throws IOException {
        com.google.android.gms.internal.measurement.nf nfVar = (com.google.android.gms.internal.measurement.nf) this.f11496c;
        String str = (String) this.f11494a;
        com.google.android.gms.internal.measurement.ne neVar = (com.google.android.gms.internal.measurement.ne) this.f11498e;
        try {
            try {
                com.google.android.gms.internal.measurement.c1 c1Var = (com.google.android.gms.internal.measurement.c1) this.f11500g;
                StringBuilder sb2 = new StringBuilder(String.valueOf(str).length() + 5);
                sb2.append("Read ");
                sb2.append(str);
                String string = sb2.toString();
                c1Var.getClass();
                com.google.android.gms.internal.measurement.dg dgVarB = com.google.android.gms.internal.measurement.c1.b(string);
                try {
                    InputStream inputStreamD = com.google.android.gms.internal.measurement.b1.d(neVar.b(uri));
                    try {
                        com.google.android.gms.internal.measurement.f1 f1VarA = ((com.google.android.gms.internal.measurement.e1) ((com.google.android.gms.internal.measurement.f2) nfVar.f17496a.s(7))).a(inputStreamD, nfVar.f17497b);
                        if (inputStreamD != null) {
                            inputStreamD.close();
                        }
                        dgVarB.close();
                        return f1VarA;
                    } catch (Throwable th2) {
                        if (inputStreamD != null) {
                            try {
                                inputStreamD.close();
                            } catch (Throwable th3) {
                                th2.addSuppressed(th3);
                            }
                        }
                        throw th2;
                    }
                } catch (Throwable th4) {
                    try {
                        dgVarB.close();
                    } catch (Throwable th5) {
                        th4.addSuppressed(th5);
                    }
                    throw th4;
                }
            } catch (FileNotFoundException e10) {
                com.google.android.gms.internal.measurement.le leVarB = neVar.b(uri);
                if (leVarB.f17426a.b(leVarB.f17429d)) {
                    throw e10;
                }
                return nfVar.f17496a;
            }
        } catch (IOException e11) {
            throw com.google.android.gms.internal.measurement.za.a(neVar, uri, e11, str);
        }
    }

    public void e(Uri uri, Object obj) throws IOException {
        String str = (String) this.f11494a;
        com.google.android.gms.internal.measurement.ne neVar = (com.google.android.gms.internal.measurement.ne) this.f11498e;
        Uri uriBuild = uri.buildUpon().path(String.valueOf(uri.getPath()).concat(".tmp")).build();
        try {
            com.google.android.gms.internal.measurement.c1 c1Var = (com.google.android.gms.internal.measurement.c1) this.f11500g;
            StringBuilder sb2 = new StringBuilder(String.valueOf(str).length() + 6);
            sb2.append("Write ");
            sb2.append(str);
            String string = sb2.toString();
            c1Var.getClass();
            com.google.android.gms.internal.measurement.dg dgVarB = com.google.android.gms.internal.measurement.c1.b(string);
            try {
                com.google.android.gms.internal.measurement.d6 d6Var = new com.google.android.gms.internal.measurement.d6(7);
                try {
                    com.google.android.gms.internal.measurement.le leVarB = neVar.b(uriBuild);
                    ArrayList arrayListA = leVarB.a(leVarB.f17426a.d(leVarB.f17429d));
                    new com.google.android.gms.internal.measurement.d6[]{d6Var}[0].d(arrayListA);
                    OutputStream outputStream = (OutputStream) arrayListA.get(0);
                    try {
                        ((com.google.android.gms.internal.measurement.l0) obj).b(outputStream);
                        if (((com.google.android.gms.internal.measurement.we) d6Var.f17114c) == null) {
                            throw new androidx.datastore.preferences.protobuf.l("Cannot sync underlying stream");
                        }
                        ((OutputStream) d6Var.f17113b).flush();
                        ((com.google.android.gms.internal.measurement.we) d6Var.f17114c).f17761a.getFD().sync();
                        outputStream.close();
                        dgVarB.close();
                        com.google.android.gms.internal.measurement.le leVarB2 = neVar.b(uriBuild);
                        com.google.android.gms.internal.measurement.le leVarB3 = neVar.b(uri);
                        com.google.android.gms.internal.measurement.cf cfVar = leVarB2.f17426a;
                        if (cfVar != leVarB3.f17426a) {
                            throw new androidx.datastore.preferences.protobuf.l("Cannot rename file across backends");
                        }
                        cfVar.f(leVarB2.f17429d, leVarB3.f17429d);
                    } catch (Throwable th2) {
                        if (outputStream != null) {
                            try {
                                outputStream.close();
                            } catch (Throwable th3) {
                                th2.addSuppressed(th3);
                            }
                        }
                        throw th2;
                    }
                } catch (IOException e10) {
                    throw com.google.android.gms.internal.measurement.za.a(neVar, uri, e10, str);
                }
            } catch (Throwable th4) {
                try {
                    dgVarB.close();
                } catch (Throwable th5) {
                    th4.addSuppressed(th5);
                }
                throw th4;
            }
        } catch (IOException e11) {
            com.google.android.gms.internal.measurement.le leVarB4 = neVar.b(uriBuild);
            if (leVarB4.f17426a.b(leVarB4.f17429d)) {
                try {
                    com.google.android.gms.internal.measurement.le leVarB5 = neVar.b(uriBuild);
                    leVarB5.f17426a.e(leVarB5.f17429d);
                } catch (IOException e12) {
                    e11.addSuppressed(e12);
                }
            }
            throw e11;
        }
    }
}
