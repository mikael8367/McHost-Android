package com.google.android.gms.internal.ads;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class sr0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f12914a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f12915b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f12916c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f12917d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f12918e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Object f12919f;

    public sr0(int i4) {
        switch (i4) {
            case 1:
                this.f12919f = ByteBuffer.allocate(23).order(ByteOrder.LITTLE_ENDIAN);
                this.f12914a = 16;
                this.f12915b = 16;
                long j = 0;
                this.f12916c = j;
                this.f12917d = j;
                this.f12918e = 0;
                break;
            default:
                this.f12919f = new rr0();
                this.f12914a = 0;
                this.f12915b = 0;
                this.f12918e = 0;
                u7.k.C.f33316k.getClass();
                long jCurrentTimeMillis = System.currentTimeMillis();
                this.f12916c = jCurrentTimeMillis;
                this.f12917d = jCurrentTimeMillis;
                break;
        }
    }

    public void a() {
        ByteBuffer byteBuffer = (ByteBuffer) this.f12919f;
        byteBuffer.flip();
        while (byteBuffer.remaining() >= this.f12915b) {
            b(byteBuffer);
        }
        byteBuffer.compact();
    }

    public void b(ByteBuffer byteBuffer) {
        long j = byteBuffer.getLong();
        long j10 = byteBuffer.getLong();
        long jRotateLeft = (Long.rotateLeft(j * (-8663945395140668459L), 31) * 5545529020109919103L) ^ this.f12916c;
        this.f12916c = jRotateLeft;
        long jRotateLeft2 = Long.rotateLeft(jRotateLeft, 27);
        long j11 = this.f12917d;
        this.f12916c = ((jRotateLeft2 + j11) * 5) + 1390208809;
        long jRotateLeft3 = (Long.rotateLeft(j10 * 5545529020109919103L, 33) * (-8663945395140668459L)) ^ j11;
        this.f12917d = jRotateLeft3;
        this.f12917d = ((Long.rotateLeft(jRotateLeft3, 31) + this.f12916c) * 5) + 944331445;
        this.f12918e += 16;
    }

    public sr0 c(byte[] bArr) {
        ByteBuffer byteBufferOrder = ByteBuffer.wrap(bArr, 0, bArr.length).order(ByteOrder.LITTLE_ENDIAN);
        int iRemaining = byteBufferOrder.remaining();
        ByteBuffer byteBuffer = (ByteBuffer) this.f12919f;
        if (iRemaining <= byteBuffer.remaining()) {
            byteBuffer.put(byteBufferOrder);
            if (byteBuffer.remaining() < 8) {
                a();
            }
            return this;
        }
        int iPosition = this.f12914a - byteBuffer.position();
        for (int i4 = 0; i4 < iPosition; i4++) {
            byteBuffer.put(byteBufferOrder.get());
        }
        a();
        while (byteBufferOrder.remaining() >= this.f12915b) {
            b(byteBufferOrder);
        }
        byteBuffer.put(byteBufferOrder);
        return this;
    }
}
