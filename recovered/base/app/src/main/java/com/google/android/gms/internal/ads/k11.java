package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.Build;
import android.util.Base64;
import com.google.common.util.concurrent.ListenableFuture;
import java.lang.reflect.Method;
import java.nio.charset.StandardCharsets;
import java.util.Map;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class k11 extends t11 {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Map f9640f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Context f9641g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final jz0 f9642h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final a41 f9643i;
    public final long j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final long f9644k;

    public k11(zd zdVar, e11 e11Var, Map map, Context context, jz0 jz0Var, bz0 bz0Var, a41 a41Var) {
        super("kXv0ENGOypCSvw/QoVNHw70O+PaytBAWRDd5U4noknAjfuV1QTZ/52HgaGUZXFee", "O9fx1nhHvikvIrQ//tjUB0SSdZu8nQq/4KiqLm3acrQ=", zdVar, e11Var, a41Var.a(113));
        this.f9641g = context;
        this.f9640f = map;
        this.f9642h = jz0Var;
        this.f9643i = a41Var;
        this.j = bz0Var.b0();
        this.f9644k = bz0Var.c0();
    }

    @Override // com.google.android.gms.internal.ads.t11
    public final void a(Method method, zd zdVar) {
        String strEncodeToString;
        ne neVar;
        Object[] objArr = (Object[]) method.invoke("", this.f9641g, Integer.valueOf(this.f9642h.ordinal()));
        objArr.getClass();
        String strA0 = "E";
        try {
            ListenableFuture listenableFuture = (ListenableFuture) this.f9640f.get("gs");
            if (listenableFuture != null && ((Build.VERSION.SDK_INT < 31 || listenableFuture.isDone()) && (neVar = (ne) listenableFuture.get(this.j, TimeUnit.MILLISECONDS)) != null && neVar.A0().length() > 1)) {
                strA0 = neVar.A0();
            }
        } catch (ClassCastException | ExecutionException unused) {
        } catch (InterruptedException unused2) {
            Thread.currentThread().interrupt();
        } catch (TimeoutException unused3) {
            this.f9643i.b(128);
        }
        if (strA0.equals("E")) {
            try {
                ListenableFuture listenableFuture2 = (ListenableFuture) this.f9640f.get("ai");
                if (listenableFuture2 != null) {
                    String str = (String) listenableFuture2.get(this.f9644k, TimeUnit.MILLISECONDS);
                    if (!tt.n(str)) {
                        strA0 = str;
                    }
                }
            } catch (ClassCastException | ExecutionException unused4) {
            } catch (InterruptedException unused5) {
                Thread.currentThread().interrupt();
            } catch (TimeoutException unused6) {
                this.f9643i.b(129);
            }
        }
        Boolean bool = (Boolean) objArr[5];
        Long l10 = (Long) objArr[6];
        synchronized (zdVar) {
            try {
                Object obj = objArr[4];
                if (obj instanceof byte[]) {
                    byte[] bArr = (byte[]) obj;
                    strEncodeToString = Base64.encodeToString(j81.f9322f.f().g(bArr.length, bArr).getBytes(StandardCharsets.UTF_8), 11);
                } else {
                    strEncodeToString = (String) obj;
                }
                long jLongValue = ((Long) objArr[0]).longValue();
                zdVar.c();
                ((ne) zdVar.f6964b).G(jLongValue);
                String str2 = (String) objArr[1];
                zdVar.c();
                ((ne) zdVar.f6964b).F(str2);
                String str3 = (String) objArr[2];
                zdVar.c();
                ((ne) zdVar.f6964b).P(str3);
                String str4 = (String) objArr[3];
                zdVar.c();
                ((ne) zdVar.f6964b).Q(str4);
                zdVar.c();
                ((ne) zdVar.f6964b).B(strEncodeToString);
                zdVar.c();
                ((ne) zdVar.f6964b).A(strA0);
                if (bool != null) {
                    int i4 = bool.booleanValue() ? 2 : 1;
                    zdVar.c();
                    ((ne) zdVar.f6964b).l0(i4);
                }
                if (l10 != null) {
                    int iH = hc.h(l10.intValue());
                    if (iH == 0) {
                        throw null;
                    }
                    zdVar.c();
                    ((ne) zdVar.f6964b).x0(iH);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
