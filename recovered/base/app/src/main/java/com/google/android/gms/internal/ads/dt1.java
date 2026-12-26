package com.google.android.gms.internal.ads;

import java.io.IOException;
import java.nio.ByteBuffer;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public abstract class dt1 implements yb {
    public static final ft1 D = ft1.e(dt1.class);
    public mz C;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f7373a;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public ByteBuffer f7376d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public long f7377e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public long f7378f = -1;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f7375c = true;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f7374b = true;

    public dt1(String str) {
        this.f7373a = str;
    }

    public final synchronized void a() {
        try {
            if (this.f7375c) {
                return;
            }
            try {
                ft1 ft1Var = D;
                String str = this.f7373a;
                ft1Var.b(str.length() != 0 ? "mem mapping ".concat(str) : new String("mem mapping "));
                mz mzVar = this.C;
                long j = this.f7377e;
                long j10 = this.f7378f;
                ByteBuffer byteBuffer = mzVar.f10724a;
                int iPosition = byteBuffer.position();
                byteBuffer.position((int) j);
                ByteBuffer byteBufferSlice = byteBuffer.slice();
                byteBufferSlice.limit((int) j10);
                byteBuffer.position(iPosition);
                this.f7376d = byteBufferSlice;
                this.f7375c = true;
            } catch (IOException e10) {
                throw new RuntimeException(e10);
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public abstract void b(ByteBuffer byteBuffer);

    public final synchronized void c() {
        try {
            a();
            ft1 ft1Var = D;
            String str = this.f7373a;
            ft1Var.b(str.length() != 0 ? "parsing details of ".concat(str) : new String("parsing details of "));
            ByteBuffer byteBuffer = this.f7376d;
            if (byteBuffer != null) {
                this.f7374b = true;
                byteBuffer.rewind();
                b(byteBuffer);
                if (byteBuffer.remaining() > 0) {
                    byteBuffer.slice();
                }
                this.f7376d = null;
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    @Override // com.google.android.gms.internal.ads.yb
    public final void k(mz mzVar, ByteBuffer byteBuffer, long j, vb vbVar) {
        this.f7377e = mzVar.I();
        byteBuffer.remaining();
        this.f7378f = j;
        this.C = mzVar;
        mzVar.f10724a.position((int) (mzVar.I() + j));
        this.f7375c = false;
        this.f7374b = false;
        c();
    }
}
