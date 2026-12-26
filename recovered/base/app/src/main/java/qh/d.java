package qh;

import java.io.IOException;
import kotlin.jvm.internal.m;
import ph.h;
import ph.h0;
import ph.p;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class d extends p {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f31190b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f31191c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f31192d;

    public d(h0 h0Var, long j, boolean z2) {
        super(h0Var);
        this.f31190b = j;
        this.f31191c = z2;
    }

    @Override // ph.p, ph.h0
    public final long y(long j, h sink) throws IOException {
        m.f(sink, "sink");
        long j10 = this.f31192d;
        long j11 = this.f31190b;
        if (j10 > j11) {
            j = 0;
        } else if (this.f31191c) {
            long j12 = j11 - j10;
            if (j12 == 0) {
                return -1L;
            }
            j = Math.min(j, j12);
        }
        long jY = super.y(j, sink);
        if (jY != -1) {
            this.f31192d += jY;
        }
        long j13 = this.f31192d;
        if ((j13 >= j11 || jY != -1) && j13 <= j11) {
            return jY;
        }
        if (jY > 0 && j13 > j11) {
            long j14 = sink.f30003b - (j13 - j11);
            h hVar = new h();
            hVar.z0(sink);
            sink.Y(j14, hVar);
            hVar.skip(hVar.f30003b);
        }
        throw new IOException("expected " + j11 + " bytes but got " + this.f31192d);
    }
}
