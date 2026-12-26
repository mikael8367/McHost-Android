package okhttp3.internal.ws;

import java.io.Closeable;
import java.io.IOException;
import java.util.Random;
import kotlin.jvm.internal.m;
import ph.b;
import ph.c0;
import ph.g;
import ph.h;
import ph.i;
import ph.k;
import ph.l;
import v6.a;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class WebSocketWriter implements Closeable {
    public final h C;
    public boolean D;
    public MessageDeflater E;
    public final byte[] F;
    public final g G;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final i f29510a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Random f29511b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f29512c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f29513d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f29514e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final h f29515f;

    public WebSocketWriter(i sink, Random random, boolean z2, boolean z8, long j) {
        m.f(sink, "sink");
        this.f29510a = sink;
        this.f29511b = random;
        this.f29512c = z2;
        this.f29513d = z8;
        this.f29514e = j;
        this.f29515f = new h();
        this.C = sink.c();
        this.F = new byte[4];
        this.G = new g();
    }

    public final void I(k kVar) throws IOException {
        int i4;
        if (this.D) {
            throw new IOException("closed");
        }
        h hVar = this.f29515f;
        hVar.y0(kVar);
        if (!this.f29512c || kVar.f30009a.length < this.f29514e) {
            i4 = 129;
        } else {
            MessageDeflater messageDeflater = this.E;
            if (messageDeflater == null) {
                messageDeflater = new MessageDeflater(this.f29513d);
                this.E = messageDeflater;
            }
            l lVar = messageDeflater.f29457d;
            h hVar2 = messageDeflater.f29455b;
            if (hVar2.f30003b != 0) {
                throw new IllegalArgumentException("Failed requirement.");
            }
            if (messageDeflater.f29454a) {
                messageDeflater.f29456c.reset();
            }
            lVar.Y(hVar.f30003b, hVar);
            lVar.flush();
            k kVar2 = MessageDeflaterKt.f29458a;
            if (hVar2.q0(hVar2.f30003b - ((long) kVar2.f30009a.length), kVar2)) {
                long j = hVar2.f30003b - ((long) 4);
                g gVarR0 = hVar2.r0(b.f29966a);
                try {
                    gVarR0.k(j);
                    gVarR0.close();
                } catch (Throwable th2) {
                    try {
                        throw th2;
                    } catch (Throwable th3) {
                        a.e(gVarR0, th2);
                        throw th3;
                    }
                }
            } else {
                hVar2.A0(0);
            }
            hVar.Y(hVar2.f30003b, hVar2);
            i4 = 193;
        }
        long j10 = hVar.f30003b;
        h hVar3 = this.C;
        hVar3.A0(i4);
        if (j10 <= 125) {
            hVar3.A0(((int) j10) | 128);
        } else if (j10 <= 65535) {
            hVar3.A0(254);
            hVar3.D0((int) j10);
        } else {
            hVar3.A0(255);
            c0 c0VarW0 = hVar3.w0(8);
            byte[] bArr = c0VarW0.f29973a;
            int i10 = c0VarW0.f29975c;
            bArr[i10] = (byte) ((j10 >>> 56) & 255);
            bArr[i10 + 1] = (byte) ((j10 >>> 48) & 255);
            bArr[i10 + 2] = (byte) ((j10 >>> 40) & 255);
            bArr[i10 + 3] = (byte) ((j10 >>> 32) & 255);
            bArr[i10 + 4] = (byte) ((j10 >>> 24) & 255);
            bArr[i10 + 5] = (byte) ((j10 >>> 16) & 255);
            bArr[i10 + 6] = (byte) ((j10 >>> 8) & 255);
            bArr[i10 + 7] = (byte) (j10 & 255);
            c0VarW0.f29975c = i10 + 8;
            hVar3.f30003b += 8;
        }
        byte[] bArr2 = this.F;
        m.c(bArr2);
        this.f29511b.nextBytes(bArr2);
        hVar3.m344write(bArr2);
        if (j10 > 0) {
            g gVar = this.G;
            m.c(gVar);
            hVar.r0(gVar);
            gVar.I(0L);
            WebSocketProtocol.f29503a.getClass();
            WebSocketProtocol.b(gVar, bArr2);
            gVar.close();
        }
        hVar3.Y(j10, hVar);
        this.f29510a.p();
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws Throwable {
        MessageDeflater messageDeflater = this.E;
        if (messageDeflater != null) {
            messageDeflater.close();
        }
    }

    public final void k(int i4, k kVar) throws IOException {
        if (this.D) {
            throw new IOException("closed");
        }
        int iD = kVar.d();
        if (iD > 125) {
            throw new IllegalArgumentException("Payload size must be less than or equal to 125");
        }
        h hVar = this.C;
        hVar.A0(i4 | 128);
        hVar.A0(iD | 128);
        byte[] bArr = this.F;
        m.c(bArr);
        this.f29511b.nextBytes(bArr);
        hVar.m344write(bArr);
        if (iD > 0) {
            long j = hVar.f30003b;
            hVar.y0(kVar);
            g gVar = this.G;
            m.c(gVar);
            hVar.r0(gVar);
            gVar.I(j);
            WebSocketProtocol.f29503a.getClass();
            WebSocketProtocol.b(gVar, bArr);
            gVar.close();
        }
        this.f29510a.flush();
    }
}
