package ph;

import java.nio.ByteBuffer;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class a0 implements i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final f0 f29963a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final h f29964b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f29965c;

    public a0(f0 sink) {
        kotlin.jvm.internal.m.f(sink, "sink");
        this.f29963a = sink;
        this.f29964b = new h();
    }

    public final i I(long j) {
        boolean z2;
        if (this.f29965c) {
            throw new IllegalStateException("closed");
        }
        h hVar = this.f29964b;
        hVar.getClass();
        if (j == 0) {
            hVar.A0(48);
        } else {
            int i4 = 1;
            if (j < 0) {
                j = -j;
                if (j < 0) {
                    hVar.F0("-9223372036854775808");
                } else {
                    z2 = true;
                }
            } else {
                z2 = false;
            }
            if (j < 100000000) {
                if (j < 10000) {
                    if (j >= 100) {
                        i4 = j < 1000 ? 3 : 4;
                    } else if (j >= 10) {
                        i4 = 2;
                    }
                } else if (j < 1000000) {
                    i4 = j < 100000 ? 5 : 6;
                } else {
                    i4 = j < 10000000 ? 7 : 8;
                }
            } else if (j < 1000000000000L) {
                if (j < 10000000000L) {
                    i4 = j < 1000000000 ? 9 : 10;
                } else {
                    i4 = j < 100000000000L ? 11 : 12;
                }
            } else if (j < 1000000000000000L) {
                if (j < 10000000000000L) {
                    i4 = 13;
                } else {
                    i4 = j < 100000000000000L ? 14 : 15;
                }
            } else if (j < 100000000000000000L) {
                i4 = j < 10000000000000000L ? 16 : 17;
            } else {
                i4 = j < 1000000000000000000L ? 18 : 19;
            }
            if (z2) {
                i4++;
            }
            c0 c0VarW0 = hVar.w0(i4);
            byte[] bArr = c0VarW0.f29973a;
            int i10 = c0VarW0.f29975c + i4;
            while (j != 0) {
                long j10 = 10;
                i10--;
                bArr[i10] = qh.a.f31183a[(int) (j % j10)];
                j /= j10;
            }
            if (z2) {
                bArr[i10 - 1] = 45;
            }
            c0VarW0.f29975c += i4;
            hVar.f30003b += (long) i4;
        }
        k();
        return this;
    }

    @Override // ph.i
    public final i J(int i4, byte[] source) {
        kotlin.jvm.internal.m.f(source, "source");
        if (this.f29965c) {
            throw new IllegalStateException("closed");
        }
        this.f29964b.x0(i4, source);
        k();
        return this;
    }

    @Override // ph.i
    public final i L(String string) {
        kotlin.jvm.internal.m.f(string, "string");
        if (this.f29965c) {
            throw new IllegalStateException("closed");
        }
        this.f29964b.F0(string);
        k();
        return this;
    }

    @Override // ph.i
    public final i R(long j) {
        if (this.f29965c) {
            throw new IllegalStateException("closed");
        }
        this.f29964b.B0(j);
        k();
        return this;
    }

    @Override // ph.f0
    public final void Y(long j, h source) {
        kotlin.jvm.internal.m.f(source, "source");
        if (this.f29965c) {
            throw new IllegalStateException("closed");
        }
        this.f29964b.Y(j, source);
        k();
    }

    @Override // ph.i
    public final h c() {
        return this.f29964b;
    }

    @Override // ph.f0, java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws Throwable {
        f0 f0Var = this.f29963a;
        if (this.f29965c) {
            return;
        }
        h hVar = this.f29964b;
        long j = hVar.f30003b;
        if (j > 0) {
            f0Var.Y(j, hVar);
        }
        th = null;
        try {
            f0Var.close();
        } catch (Throwable th2) {
            if (th == null) {
                th = th2;
            }
        }
        this.f29965c = true;
        if (th != null) {
            throw th;
        }
    }

    @Override // ph.f0
    public final j0 d() {
        return this.f29963a.d();
    }

    @Override // ph.i
    public final i f0(k byteString) {
        kotlin.jvm.internal.m.f(byteString, "byteString");
        if (this.f29965c) {
            throw new IllegalStateException("closed");
        }
        this.f29964b.y0(byteString);
        k();
        return this;
    }

    @Override // ph.i, ph.f0, java.io.Flushable
    public final void flush() {
        if (this.f29965c) {
            throw new IllegalStateException("closed");
        }
        h hVar = this.f29964b;
        long j = hVar.f30003b;
        f0 f0Var = this.f29963a;
        if (j > 0) {
            f0Var.Y(j, hVar);
        }
        f0Var.flush();
    }

    @Override // java.nio.channels.Channel
    public final boolean isOpen() {
        return !this.f29965c;
    }

    public final i k() {
        if (this.f29965c) {
            throw new IllegalStateException("closed");
        }
        h hVar = this.f29964b;
        long jX = hVar.X();
        if (jX > 0) {
            this.f29963a.Y(jX, hVar);
        }
        return this;
    }

    @Override // ph.i
    public final i p() {
        if (this.f29965c) {
            throw new IllegalStateException("closed");
        }
        h hVar = this.f29964b;
        long j = hVar.f30003b;
        if (j > 0) {
            this.f29963a.Y(j, hVar);
        }
        return this;
    }

    public final String toString() {
        return "buffer(" + this.f29963a + ')';
    }

    @Override // java.nio.channels.WritableByteChannel
    public final int write(ByteBuffer source) {
        kotlin.jvm.internal.m.f(source, "source");
        if (this.f29965c) {
            throw new IllegalStateException("closed");
        }
        int iWrite = this.f29964b.write(source);
        k();
        return iWrite;
    }

    @Override // ph.i
    public final i writeByte(int i4) {
        if (this.f29965c) {
            throw new IllegalStateException("closed");
        }
        this.f29964b.A0(i4);
        k();
        return this;
    }

    @Override // ph.i
    public final i writeInt(int i4) {
        if (this.f29965c) {
            throw new IllegalStateException("closed");
        }
        this.f29964b.C0(i4);
        k();
        return this;
    }

    @Override // ph.i
    public final i writeShort(int i4) {
        if (this.f29965c) {
            throw new IllegalStateException("closed");
        }
        this.f29964b.D0(i4);
        k();
        return this;
    }

    @Override // ph.i
    public final i write(byte[] bArr) {
        if (!this.f29965c) {
            this.f29964b.m344write(bArr);
            k();
            return this;
        }
        throw new IllegalStateException("closed");
    }
}
