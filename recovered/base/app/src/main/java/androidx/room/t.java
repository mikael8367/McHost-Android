package androidx.room;

import java.util.concurrent.locks.ReentrantLock;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class t {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long[] f1740b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean[] f1741c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public volatile boolean f1742d;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public volatile boolean f1744f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ReentrantLock f1739a = new ReentrantLock();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ReentrantLock f1743e = new ReentrantLock();

    public t(int i4) {
        this.f1740b = new long[i4];
        this.f1741c = new boolean[i4];
    }

    public final boolean a(int[] tableIds) {
        kotlin.jvm.internal.m.f(tableIds, "tableIds");
        ReentrantLock reentrantLock = this.f1739a;
        reentrantLock.lock();
        try {
            boolean z2 = false;
            for (int i4 : tableIds) {
                long[] jArr = this.f1740b;
                long j = jArr[i4];
                jArr[i4] = 1 + j;
                if (j == 0) {
                    this.f1742d = true;
                    z2 = true;
                }
            }
            return z2 || this.f1742d || this.f1744f;
        } finally {
            reentrantLock.unlock();
        }
    }

    public final boolean b(int[] tableIds) {
        kotlin.jvm.internal.m.f(tableIds, "tableIds");
        ReentrantLock reentrantLock = this.f1739a;
        reentrantLock.lock();
        try {
            boolean z2 = false;
            for (int i4 : tableIds) {
                long[] jArr = this.f1740b;
                long j = jArr[i4];
                jArr[i4] = j - 1;
                if (j == 1) {
                    this.f1742d = true;
                    z2 = true;
                }
            }
            return z2 || this.f1742d || this.f1744f;
        } finally {
            reentrantLock.unlock();
        }
    }
}
