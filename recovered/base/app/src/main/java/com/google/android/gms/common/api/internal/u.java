package com.google.android.gms.common.api.internal;

import android.os.SystemClock;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.internal.ads.tx0;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.unity3d.services.UnityAdsConstants;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class u implements OnCompleteListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final e f6042a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f6043b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final a f6044c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f6045d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f6046e;

    public u(e eVar, int i4, a aVar, long j, long j10) {
        this.f6042a = eVar;
        this.f6043b = i4;
        this.f6044c = aVar;
        this.f6045d = j;
        this.f6046e = j10;
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0031 A[RETURN] */
    public static w8.f a(p pVar, w8.e eVar, int i4) {
        w8.h0 h0Var = eVar.f34765w;
        w8.f fVar = h0Var == null ? null : h0Var.f34788d;
        if (fVar != null && fVar.f34770b) {
            int[] iArr = fVar.f34772d;
            int i10 = 0;
            if (iArr == null) {
                int[] iArr2 = fVar.f34774f;
                if (iArr2 != null) {
                    while (i10 < iArr2.length) {
                        if (iArr2[i10] != i4) {
                            i10++;
                        }
                    }
                    if (pVar.H < fVar.f34773e) {
                        return fVar;
                    }
                } else if (pVar.H < fVar.f34773e) {
                    return fVar;
                }
            } else {
                while (i10 < iArr.length) {
                    if (iArr[i10] != i4) {
                        i10++;
                    } else if (pVar.H < fVar.f34773e) {
                        return fVar;
                    }
                }
            }
        }
        return null;
    }

    @Override // com.google.android.gms.tasks.OnCompleteListener
    public final void onComplete(Task task) {
        int i4;
        int i10;
        int i11;
        int i12;
        int i13;
        long j;
        long j10;
        e eVar = this.f6042a;
        if (eVar.f()) {
            w8.m mVar = (w8.m) w8.l.b().f34810a;
            if (mVar == null || mVar.f34821b) {
                p pVar = (p) eVar.F.get(this.f6044c);
                if (pVar != null) {
                    Object obj = pVar.f6025b;
                    if (obj instanceof w8.e) {
                        w8.e eVar2 = (w8.e) obj;
                        long j11 = this.f6045d;
                        int i14 = 0;
                        boolean z2 = j11 > 0;
                        int i15 = eVar2.f34759q;
                        if (mVar != null) {
                            z2 &= mVar.f34822c;
                            i4 = mVar.f34823d;
                            i11 = mVar.f34824e;
                            i10 = mVar.f34820a;
                            if (eVar2.f34765w != null && !eVar2.r()) {
                                w8.f fVarA = a(pVar, eVar2, this.f6043b);
                                if (fVarA == null) {
                                    return;
                                }
                                boolean z8 = fVarA.f34771c && j11 > 0;
                                i11 = fVarA.f34773e;
                                z2 = z8;
                            }
                        } else {
                            i4 = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_DURATION;
                            i10 = 0;
                            i11 = 100;
                        }
                        int i16 = i4;
                        int iElapsedRealtime = -1;
                        if (task.isSuccessful()) {
                            i13 = 0;
                        } else if (task.isCanceled()) {
                            i14 = -1;
                            i13 = 100;
                        } else {
                            Exception exception = task.getException();
                            if (exception instanceof com.google.android.gms.common.api.e) {
                                Status status = ((com.google.android.gms.common.api.e) exception).getStatus();
                                i12 = status.f5938a;
                                v8.b bVar = status.f5941d;
                                if (bVar != null) {
                                    i13 = i12;
                                    i14 = bVar.f34195b;
                                }
                            } else {
                                i12 = 101;
                            }
                            i13 = i12;
                            i14 = -1;
                        }
                        if (z2) {
                            long j12 = this.f6046e;
                            long jCurrentTimeMillis = System.currentTimeMillis();
                            iElapsedRealtime = (int) (SystemClock.elapsedRealtime() - j12);
                            j10 = jCurrentTimeMillis;
                            j = j11;
                        } else {
                            j = 0;
                            j10 = 0;
                        }
                        v vVar = new v(new w8.k(this.f6043b, i13, i14, j, j10, null, null, i15, iElapsedRealtime), i10, i16, i11);
                        tx0 tx0Var = eVar.I;
                        tx0Var.sendMessage(tx0Var.obtainMessage(18, vVar));
                    }
                }
            }
        }
    }
}
