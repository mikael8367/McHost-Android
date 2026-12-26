package com.unity3d.coherence;

import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.locks.ReentrantReadWriteLock;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class g implements e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f18861a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ReentrantReadWriteLock f18862b = new ReentrantReadWriteLock();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final AtomicInteger f18863c = new AtomicInteger();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public byte[] f18864d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public long[] f18865e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f18866f;

    public g(long j, byte[] bArr) throws b {
        if (bArr.length == 0) {
            throw new b("wasmBytes is null or empty");
        }
        this.f18861a = j;
        this.f18864d = (byte[]) bArr.clone();
        this.f18865e = new long[1];
        try {
            k();
        } catch (b e10) {
            long[] jArr = this.f18865e;
            if (jArr != null) {
                for (int i4 = 0; i4 < jArr.length; i4++) {
                    long j10 = jArr[i4];
                    if (j10 != 0) {
                        CoherenceBridge.vmDrop(this.f18861a, j10);
                        jArr[i4] = 0;
                    }
                }
            }
            throw e10;
        }
    }

    public final byte[] I(byte[] bArr) {
        ReentrantReadWriteLock reentrantReadWriteLock = this.f18862b;
        reentrantReadWriteLock.readLock().lock();
        try {
            if (this.f18866f) {
                throw new b("pipeline closed");
            }
            if (this.f18865e.length == 0) {
                throw new b("no VMs");
            }
            int iFloorMod = Math.floorMod(this.f18863c.getAndIncrement(), this.f18865e.length);
            long j = this.f18865e[iFloorMod];
            if (j == 0) {
                throw new b("slot " + iFloorMod + " has no VM");
            }
            try {
                VmInvokeResult vmInvokeResultVmInvokeMain = CoherenceBridge.vmInvokeMain(this.f18861a, j, bArr);
                if (vmInvokeResultVmInvokeMain.status != 0) {
                    String str = vmInvokeResultVmInvokeMain.errorMessage;
                    if (str == null) {
                        str = "";
                    }
                    throw new b(str);
                }
                byte[] bArr2 = vmInvokeResultVmInvokeMain.bytes;
                if (bArr2 == null) {
                    bArr2 = new byte[0];
                }
                reentrantReadWriteLock.readLock().unlock();
                return bArr2;
            } catch (Throwable th2) {
                throw new b(th2.toString());
            }
        } catch (Throwable th3) {
            reentrantReadWriteLock.readLock().unlock();
            throw th3;
        }
    }

    public final void Q(byte[] bArr) throws b {
        if (bArr.length == 0) {
            throw new b("wasmBytes is null or empty");
        }
        ReentrantReadWriteLock reentrantReadWriteLock = this.f18862b;
        reentrantReadWriteLock.writeLock().lock();
        try {
            if (this.f18866f) {
                throw new b("pipeline closed");
            }
            this.f18864d = (byte[]) bArr.clone();
            String strVmLastError = null;
            int i4 = -1;
            int i10 = 0;
            while (true) {
                long[] jArr = this.f18865e;
                if (i10 >= jArr.length) {
                    break;
                }
                long j = jArr[i10];
                long j10 = this.f18861a;
                if (j != 0) {
                    CoherenceBridge.vmDrop(j10, j);
                    this.f18865e[i10] = 0;
                }
                long jVmCreate = CoherenceBridge.vmCreate(j10, this.f18864d);
                if (jVmCreate == 0 && strVmLastError == null) {
                    strVmLastError = CoherenceBridge.vmLastError(j10);
                    i4 = i10;
                }
                this.f18865e[i10] = jVmCreate;
                i10++;
            }
            if (strVmLastError == null) {
                reentrantReadWriteLock.writeLock().unlock();
                return;
            }
            throw new b("create_vm failed on slot " + i4 + ": " + strVmLastError);
        } catch (Throwable th2) {
            reentrantReadWriteLock.writeLock().unlock();
            throw th2;
        }
    }

    @Override // java.lang.AutoCloseable
    public final void close() {
        ReentrantReadWriteLock reentrantReadWriteLock = this.f18862b;
        reentrantReadWriteLock.writeLock().lock();
        try {
            if (!this.f18866f) {
                this.f18866f = true;
                long[] jArr = this.f18865e;
                if (jArr != null) {
                    for (int i4 = 0; i4 < jArr.length; i4++) {
                        long j = jArr[i4];
                        if (j != 0) {
                            CoherenceBridge.vmDrop(this.f18861a, j);
                            jArr[i4] = 0;
                        }
                    }
                }
                this.f18865e = new long[0];
            }
        } finally {
            reentrantReadWriteLock.writeLock().unlock();
        }
    }

    public final void k() throws b {
        for (int i4 = 0; i4 < this.f18865e.length; i4++) {
            byte[] bArr = this.f18864d;
            long j = this.f18861a;
            long jVmCreate = CoherenceBridge.vmCreate(j, bArr);
            if (jVmCreate == 0) {
                throw new b("create_vm failed on slot " + i4 + ": " + CoherenceBridge.vmLastError(j));
            }
            this.f18865e[i4] = jVmCreate;
        }
    }
}
