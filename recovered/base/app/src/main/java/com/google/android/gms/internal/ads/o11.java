package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.Build;
import android.view.InputEvent;
import com.google.common.util.concurrent.ListenableFuture;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Map;
import java.util.concurrent.ExecutionException;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class o11 extends t11 {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f11104f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Context f11105g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Map f11106h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o11(zd zdVar, e11 e11Var, Map map, Context context, a41 a41Var, int i4) {
        super("dPrB1FLd/Bbo5RxKgSdvfibnIOv6FMtX1AY/D2kPsF68xRbDLjx5GOOKLLT66SVV", "W8iCLPrCMGpmWfg7tHbzyws4cx7ybwue/Yte0DtmBT8=", zdVar, e11Var, a41Var.a(126));
        this.f11104f = i4;
        switch (i4) {
            case 1:
                super("vNyRaB4zU49iDzJI9btlnJqCQsi6E6aIS+iXWanlIyAREoli+vP8FFBlQwxQKV4e", "7M9jM0waRvG3HUTqX6pvU9vQVA2SV4G9z9f3c0DPHGQ=", zdVar, e11Var, a41Var.a(120));
                this.f11105g = context;
                this.f11106h = map;
                break;
            default:
                this.f11106h = map;
                this.f11105g = context;
                break;
        }
    }

    @Override // com.google.android.gms.internal.ads.t11
    public final void a(Method method, zd zdVar) throws IllegalAccessException, InvocationTargetException {
        ne neVar;
        switch (this.f11104f) {
            case 0:
                Object objInvoke = method.invoke("", (InputEvent) this.f11106h.get("evt"), this.f11105g);
                objInvoke.getClass();
                Object[] objArr = (Object[]) objInvoke;
                ce ceVarZ = de.z();
                long jLongValue = ((Long) objArr[0]).longValue();
                ceVarZ.c();
                ((de) ceVarZ.f6964b).A(jLongValue);
                int iH = hc.h(((Long) objArr[1]).intValue());
                if (iH == 0) {
                    throw null;
                }
                ceVarZ.c();
                ((de) ceVarZ.f6964b).B(iH);
                int iH2 = hc.h(((Long) objArr[2]).intValue());
                if (iH2 == 0) {
                    throw null;
                }
                ceVarZ.c();
                ((de) ceVarZ.f6964b).C(iH2);
                synchronized (zdVar) {
                    de deVar = (de) ceVarZ.e();
                    zdVar.c();
                    ((ne) zdVar.f6964b).s0(deVar);
                    break;
                }
                return;
            default:
                Long lValueOf = -1L;
                try {
                    if (Build.VERSION.SDK_INT >= 30) {
                        Long l10 = (Long) method.invoke("", this.f11105g);
                        if (l10 == null) {
                            throw null;
                        }
                        lValueOf = l10;
                    } else {
                        ListenableFuture listenableFuture = (ListenableFuture) this.f11106h.get("gs");
                        if (listenableFuture != null && listenableFuture.isDone() && (neVar = (ne) listenableFuture.get()) != null) {
                            lValueOf = Long.valueOf(neVar.D0());
                        }
                    }
                } catch (InterruptedException unused) {
                    Thread.currentThread().interrupt();
                } catch (ExecutionException unused2) {
                }
                synchronized (zdVar) {
                    long jLongValue2 = lValueOf.longValue();
                    zdVar.c();
                    ((ne) zdVar.f6964b).g0(jLongValue2);
                    break;
                }
                return;
        }
    }
}
