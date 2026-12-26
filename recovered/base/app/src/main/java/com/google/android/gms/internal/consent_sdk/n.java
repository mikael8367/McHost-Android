package com.google.android.gms.internal.consent_sdk;

import java.util.Objects;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class n implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f16033a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f16034b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f16035c;

    public /* synthetic */ n(int i4, Object obj, Object obj2) {
        this.f16033a = i4;
        this.f16034b = obj;
        this.f16035c = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean zBooleanValue;
        switch (this.f16033a) {
            case 0:
                q qVar = (q) this.f16034b;
                m mVar = (m) this.f16035c;
                AtomicReference atomicReference = qVar.f16068d;
                Objects.requireNonNull(atomicReference);
                mVar.b(new y5(atomicReference, 1), new m4(22));
                return;
            default:
                t tVar = (t) this.f16034b;
                String str = (String) this.f16035c;
                synchronized (h0.class) {
                    if (h0.f15957a == null) {
                        try {
                            tVar.evaluateJavascript("(function(){})()", null);
                            h0.f15957a = Boolean.TRUE;
                        } catch (IllegalStateException unused) {
                            h0.f15957a = Boolean.FALSE;
                        }
                        zBooleanValue = h0.f15957a.booleanValue();
                        break;
                    } else {
                        zBooleanValue = h0.f15957a.booleanValue();
                        break;
                    }
                    throw th;
                }
                if (zBooleanValue) {
                    tVar.evaluateJavascript(str, null);
                    return;
                } else {
                    tVar.loadUrl("javascript:".concat(str));
                    return;
                }
        }
    }
}
