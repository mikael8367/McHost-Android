package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.Build;
import com.google.common.util.concurrent.ListenableFuture;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class k21 implements kx0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f9652a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p31 f9653b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f9654c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f9655d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f9656e;

    public k21(Context context, bz0 bz0Var, p31 p31Var) {
        this.f9652a = context;
        this.f9654c = bz0Var.U();
        this.f9655d = bz0Var.b0();
        this.f9656e = bz0Var.c0();
        this.f9653b = p31Var;
    }

    /* JADX WARN: Code duplicated, block: B:10:0x002d  */
    /* JADX WARN: Code duplicated, block: B:56:0x00c9 A[Catch: InterruptedException -> 0x00db, ClassCastException | ExecutionException | TimeoutException -> 0x00e2, TRY_LEAVE, TryCatch #11 {ClassCastException | ExecutionException | TimeoutException -> 0x00e2, InterruptedException -> 0x00db, blocks: (B:54:0x00bf, B:56:0x00c9), top: B:77:0x00bf }] */
    /* JADX WARN: Code duplicated, block: B:58:0x00d9  */
    /* JADX WARN: Code duplicated, block: B:62:0x00e9  */
    /* JADX WARN: Code duplicated, block: B:64:0x00f0  */
    /* JADX WARN: Code duplicated, block: B:66:0x00f7  */
    /* JADX WARN: Code duplicated, block: B:77:0x00bf A[EXC_TOP_SPLITTER, SYNTHETIC] */
    public final void a(HashMap map) {
        String strA0;
        String strC;
        Long lValueOf;
        ListenableFuture listenableFuture;
        String str;
        String strL;
        map.put("v", this.f9654c);
        map.put("t", new Throwable());
        long jC0 = -1;
        String str2 = null;
        try {
            ListenableFuture listenableFuture2 = (ListenableFuture) map.get("gs");
            if (listenableFuture2 == null || (Build.VERSION.SDK_INT >= 31 && !listenableFuture2.isDone())) {
                strA0 = "E";
                strC = null;
                lValueOf = null;
            } else {
                ne neVar = (ne) listenableFuture2.get(this.f9655d, TimeUnit.MILLISECONDS);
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
                                str2 = strL;
                            } catch (ClassCastException | ExecutionException | TimeoutException unused) {
                                strC = null;
                                str2 = strL;
                                strA0 = "E";
                                if (strA0.equals("E")) {
                                    try {
                                        listenableFuture = (ListenableFuture) map.get("ai");
                                        if (listenableFuture != null) {
                                            str = (String) listenableFuture.get(this.f9656e, TimeUnit.MILLISECONDS);
                                            if (!tt.n(str)) {
                                                strA0 = str;
                                            }
                                        }
                                    } catch (ClassCastException | ExecutionException | TimeoutException unused2) {
                                    } catch (InterruptedException unused3) {
                                        Thread.currentThread().interrupt();
                                    }
                                }
                                map.put("int", strA0);
                                if (str2 != null) {
                                    map.put("att", str2);
                                }
                                if (lValueOf != null) {
                                    map.put("attts", lValueOf);
                                }
                                if (strC != null) {
                                    map.put("attkid", strC);
                                }
                                map.put("gv", Long.valueOf(jC0));
                            } catch (InterruptedException unused4) {
                                strC = null;
                                str2 = strL;
                                strA0 = "E";
                                Thread.currentThread().interrupt();
                                if (strA0.equals("E")) {
                                    listenableFuture = (ListenableFuture) map.get("ai");
                                    if (listenableFuture != null) {
                                        str = (String) listenableFuture.get(this.f9656e, TimeUnit.MILLISECONDS);
                                        if (!tt.n(str)) {
                                            strA0 = str;
                                        }
                                    }
                                }
                                map.put("int", strA0);
                                if (str2 != null) {
                                    map.put("att", str2);
                                }
                                if (lValueOf != null) {
                                    map.put("attts", lValueOf);
                                }
                                if (strC != null) {
                                    map.put("attkid", strC);
                                }
                                map.put("gv", Long.valueOf(jC0));
                            }
                        } catch (ClassCastException | ExecutionException | TimeoutException unused5) {
                            strC = null;
                            lValueOf = null;
                        } catch (InterruptedException unused6) {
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
                        } catch (ClassCastException | ExecutionException | TimeoutException unused7) {
                        } catch (InterruptedException unused8) {
                            Thread.currentThread().interrupt();
                        }
                    } catch (ClassCastException | ExecutionException | TimeoutException unused9) {
                        strA0 = "E";
                    } catch (InterruptedException unused10) {
                        strA0 = "E";
                        Thread.currentThread().interrupt();
                        if (strA0.equals("E")) {
                            listenableFuture = (ListenableFuture) map.get("ai");
                            if (listenableFuture != null) {
                                str = (String) listenableFuture.get(this.f9656e, TimeUnit.MILLISECONDS);
                                if (!tt.n(str)) {
                                    strA0 = str;
                                }
                            }
                        }
                        map.put("int", strA0);
                        if (str2 != null) {
                            map.put("att", str2);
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
                    strA0 = "E";
                    strC = null;
                    lValueOf = null;
                }
            }
        } catch (ClassCastException | ExecutionException | TimeoutException unused11) {
        } catch (InterruptedException unused12) {
            strA0 = "E";
            strC = null;
            lValueOf = null;
        }
        if (strA0.equals("E")) {
            listenableFuture = (ListenableFuture) map.get("ai");
            if (listenableFuture != null) {
                str = (String) listenableFuture.get(this.f9656e, TimeUnit.MILLISECONDS);
                if (!tt.n(str)) {
                    strA0 = str;
                }
            }
        }
        map.put("int", strA0);
        if (str2 != null) {
            map.put("att", str2);
        }
        if (lValueOf != null) {
            map.put("attts", lValueOf);
        }
        if (strC != null) {
            map.put("attkid", strC);
        }
        map.put("gv", Long.valueOf(jC0));
    }

    @Override // com.google.android.gms.internal.ads.kx0
    public final HashMap zzb() {
        HashMap mapA = this.f9653b.a();
        a(mapA);
        return mapA;
    }

    @Override // com.google.android.gms.internal.ads.kx0
    public final HashMap zzc() {
        HashMap mapB = this.f9653b.b(this.f9652a, null);
        a(mapB);
        return mapB;
    }

    @Override // com.google.android.gms.internal.ads.kx0
    public final HashMap zzd() {
        HashMap mapC = this.f9653b.c();
        a(mapC);
        return mapC;
    }

    @Override // com.google.android.gms.internal.ads.kx0
    public final HashMap zze() {
        HashMap map = new HashMap();
        map.put("t", new Throwable());
        return map;
    }
}
