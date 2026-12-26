package androidx.datastore.preferences.protobuf;

import sun.misc.Unsafe;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class h1 extends j1 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f1308b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ h1(Unsafe unsafe, int i4) {
        super(unsafe);
        this.f1308b = i4;
    }

    @Override // androidx.datastore.preferences.protobuf.j1
    public final boolean c(long j, Object obj) {
        switch (this.f1308b) {
            case 0:
                return k1.f1333g ? k1.b(j, obj) : k1.c(j, obj);
            default:
                return k1.f1333g ? k1.b(j, obj) : k1.c(j, obj);
        }
    }

    @Override // androidx.datastore.preferences.protobuf.j1
    public final double d(long j, Object obj) {
        switch (this.f1308b) {
            case 0:
                break;
        }
        return Double.longBitsToDouble(g(j, obj));
    }

    @Override // androidx.datastore.preferences.protobuf.j1
    public final float e(long j, Object obj) {
        switch (this.f1308b) {
            case 0:
                break;
        }
        return Float.intBitsToFloat(f(j, obj));
    }

    @Override // androidx.datastore.preferences.protobuf.j1
    public final void j(Object obj, long j, boolean z2) {
        switch (this.f1308b) {
            case 0:
                if (!k1.f1333g) {
                    k1.l(obj, j, z2 ? (byte) 1 : (byte) 0);
                } else {
                    k1.k(obj, j, z2 ? (byte) 1 : (byte) 0);
                }
                break;
            default:
                if (!k1.f1333g) {
                    k1.l(obj, j, z2 ? (byte) 1 : (byte) 0);
                } else {
                    k1.k(obj, j, z2 ? (byte) 1 : (byte) 0);
                }
                break;
        }
    }

    @Override // androidx.datastore.preferences.protobuf.j1
    public final void k(Object obj, long j, byte b10) {
        switch (this.f1308b) {
            case 0:
                if (!k1.f1333g) {
                    k1.l(obj, j, b10);
                } else {
                    k1.k(obj, j, b10);
                }
                break;
            default:
                if (!k1.f1333g) {
                    k1.l(obj, j, b10);
                } else {
                    k1.k(obj, j, b10);
                }
                break;
        }
    }

    @Override // androidx.datastore.preferences.protobuf.j1
    public final void l(Object obj, long j, double d10) {
        switch (this.f1308b) {
            case 0:
                o(obj, j, Double.doubleToLongBits(d10));
                break;
            default:
                o(obj, j, Double.doubleToLongBits(d10));
                break;
        }
    }

    @Override // androidx.datastore.preferences.protobuf.j1
    public final void m(Object obj, long j, float f10) {
        switch (this.f1308b) {
            case 0:
                n(obj, Float.floatToIntBits(f10), j);
                break;
            default:
                n(obj, Float.floatToIntBits(f10), j);
                break;
        }
    }

    @Override // androidx.datastore.preferences.protobuf.j1
    public final boolean r() {
        switch (this.f1308b) {
        }
        return false;
    }
}
