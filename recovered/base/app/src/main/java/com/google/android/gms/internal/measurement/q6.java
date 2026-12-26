package com.google.android.gms.internal.measurement;

import android.os.Bundle;
import android.os.Parcel;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class q6 extends h6 implements v6 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AtomicReference f17578a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f17579b;

    public q6() {
        super("com.google.android.gms.measurement.api.internal.IBundleReceiver");
        this.f17578a = new AtomicReference();
    }

    /* JADX WARN: Code restructure failed: missing block: B:3:0x0002, code lost:
    
        r3 = r3.get(com.unity3d.ads.core.data.datasource.AndroidDynamicDeviceInfoDataSource.DIRECTORY_MODE_READ);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object Z(android.os.Bundle r3, java.lang.Class r4) {
        /*
            if (r3 == 0) goto L2a
            java.lang.String r0 = "r"
            java.lang.Object r3 = r3.get(r0)
            if (r3 == 0) goto L2a
            java.lang.Object r3 = r4.cast(r3)     // Catch: java.lang.ClassCastException -> Lf
            return r3
        Lf:
            r0 = move-exception
            java.lang.String r4 = r4.getCanonicalName()
            java.lang.Class r3 = r3.getClass()
            java.lang.String r3 = r3.getCanonicalName()
            java.lang.String r1 = "Unexpected object type. Expected, Received: "
            java.lang.String r2 = ", "
            java.lang.String r3 = com.google.android.recaptcha.internal.a.l(r1, r4, r2, r3)
            java.lang.String r4 = "AM"
            android.util.Log.w(r4, r3, r0)
            throw r0
        L2a:
            r3 = 0
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.measurement.q6.Z(android.os.Bundle, java.lang.Class):java.lang.Object");
    }

    public final Bundle M(long j) {
        Bundle bundle;
        AtomicReference atomicReference = this.f17578a;
        synchronized (atomicReference) {
            if (!this.f17579b) {
                try {
                    atomicReference.wait(j);
                } catch (InterruptedException unused) {
                    return null;
                }
            }
            bundle = (Bundle) this.f17578a.get();
        }
        return bundle;
    }

    @Override // com.google.android.gms.internal.measurement.v6
    public final void N2(Bundle bundle) {
        AtomicReference atomicReference = this.f17578a;
        synchronized (atomicReference) {
            try {
                try {
                    atomicReference.set(bundle);
                    this.f17579b = true;
                    this.f17578a.notify();
                } catch (Throwable th2) {
                    this.f17578a.notify();
                    throw th2;
                }
            } catch (Throwable th3) {
                throw th3;
            }
        }
    }

    @Override // com.google.android.gms.internal.measurement.h6
    public final boolean m(int i4, Parcel parcel, Parcel parcel2) {
        if (i4 != 1) {
            return false;
        }
        Bundle bundle = (Bundle) i6.a(parcel, Bundle.CREATOR);
        i6.d(parcel);
        N2(bundle);
        parcel2.writeNoException();
        return true;
    }
}
