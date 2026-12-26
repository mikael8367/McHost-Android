package com.google.protobuf;

import sun.misc.Unsafe;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class u4 extends w4 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f18591b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ u4(Unsafe unsafe, int i4) {
        super(unsafe);
        this.f18591b = i4;
    }

    @Override // com.google.protobuf.w4
    public final void c(long j, byte[] bArr, long j10, long j11) {
        switch (this.f18591b) {
            case 0:
                throw new UnsupportedOperationException();
            default:
                throw new UnsupportedOperationException();
        }
    }

    @Override // com.google.protobuf.w4
    public final void d(byte[] bArr, long j, long j10, long j11) {
        switch (this.f18591b) {
            case 0:
                throw new UnsupportedOperationException();
            default:
                throw new UnsupportedOperationException();
        }
    }

    @Override // com.google.protobuf.w4
    public final boolean e(long j, Object obj) {
        switch (this.f18591b) {
            case 0:
                if (x4.f18655h) {
                    if (x4.j(j, obj) == 0) {
                        return false;
                    }
                } else if (x4.k(j, obj) == 0) {
                    return false;
                }
                return true;
            default:
                if (x4.f18655h) {
                    if (x4.j(j, obj) == 0) {
                        return false;
                    }
                } else if (x4.k(j, obj) == 0) {
                    return false;
                }
                return true;
        }
    }

    @Override // com.google.protobuf.w4
    public final byte f(long j) {
        switch (this.f18591b) {
            case 0:
                throw new UnsupportedOperationException();
            default:
                throw new UnsupportedOperationException();
        }
    }

    @Override // com.google.protobuf.w4
    public final byte g(long j, Object obj) {
        switch (this.f18591b) {
            case 0:
                return x4.f18655h ? x4.j(j, obj) : x4.k(j, obj);
            default:
                return x4.f18655h ? x4.j(j, obj) : x4.k(j, obj);
        }
    }

    @Override // com.google.protobuf.w4
    public final double h(long j, Object obj) {
        switch (this.f18591b) {
            case 0:
                break;
        }
        return Double.longBitsToDouble(l(j, obj));
    }

    @Override // com.google.protobuf.w4
    public final float i(long j, Object obj) {
        switch (this.f18591b) {
            case 0:
                break;
        }
        return Float.intBitsToFloat(j(j, obj));
    }

    @Override // com.google.protobuf.w4
    public final long k(long j) {
        switch (this.f18591b) {
            case 0:
                throw new UnsupportedOperationException();
            default:
                throw new UnsupportedOperationException();
        }
    }

    @Override // com.google.protobuf.w4
    public final void o(Object obj, long j, boolean z2) {
        switch (this.f18591b) {
            case 0:
                if (!x4.f18655h) {
                    x4.p(obj, j, z2 ? (byte) 1 : (byte) 0);
                } else {
                    x4.o(obj, j, z2 ? (byte) 1 : (byte) 0);
                }
                break;
            default:
                if (!x4.f18655h) {
                    x4.p(obj, j, z2 ? (byte) 1 : (byte) 0);
                } else {
                    x4.o(obj, j, z2 ? (byte) 1 : (byte) 0);
                }
                break;
        }
    }

    @Override // com.google.protobuf.w4
    public final void p(byte b10, long j) {
        switch (this.f18591b) {
            case 0:
                throw new UnsupportedOperationException();
            default:
                throw new UnsupportedOperationException();
        }
    }

    @Override // com.google.protobuf.w4
    public final void q(Object obj, long j, byte b10) {
        switch (this.f18591b) {
            case 0:
                if (!x4.f18655h) {
                    x4.p(obj, j, b10);
                } else {
                    x4.o(obj, j, b10);
                }
                break;
            default:
                if (!x4.f18655h) {
                    x4.p(obj, j, b10);
                } else {
                    x4.o(obj, j, b10);
                }
                break;
        }
    }

    @Override // com.google.protobuf.w4
    public final void r(Object obj, long j, double d10) {
        switch (this.f18591b) {
            case 0:
                u(obj, j, Double.doubleToLongBits(d10));
                break;
            default:
                u(obj, j, Double.doubleToLongBits(d10));
                break;
        }
    }

    @Override // com.google.protobuf.w4
    public final void s(Object obj, long j, float f10) {
        switch (this.f18591b) {
            case 0:
                t(obj, Float.floatToIntBits(f10), j);
                break;
            default:
                t(obj, Float.floatToIntBits(f10), j);
                break;
        }
    }

    @Override // com.google.protobuf.w4
    public final boolean x() {
        switch (this.f18591b) {
        }
        return false;
    }
}
