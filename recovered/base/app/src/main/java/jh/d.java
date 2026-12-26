package jh;

import androidx.room.i0;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class d {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final long[] f25082e = new long[0];

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final hh.d f25083a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final i0 f25084b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f25085c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long[] f25086d;

    public d(hh.d descriptor, i0 i0Var) {
        kotlin.jvm.internal.m.f(descriptor, "descriptor");
        this.f25083a = descriptor;
        this.f25084b = i0Var;
        int iE = descriptor.e();
        if (iE <= 64) {
            this.f25085c = iE != 64 ? (-1) << iE : 0L;
            this.f25086d = f25082e;
            return;
        }
        this.f25085c = 0L;
        int i4 = (iE - 1) >>> 6;
        long[] jArr = new long[i4];
        if ((iE & 63) != 0) {
            jArr[i4 - 1] = (-1) << iE;
        }
        this.f25086d = jArr;
    }
}
