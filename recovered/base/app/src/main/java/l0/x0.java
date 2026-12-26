package l0;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class x0 extends v0.a0 implements Parcelable, v0.o, t0, h2 {
    public static final Parcelable.Creator<x0> CREATOR = new v0(1);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public y1 f26472b;

    public x0(int i4) {
        this.f26472b = new y1(i4);
    }

    @Override // v0.z
    public final v0.b0 a() {
        return this.f26472b;
    }

    @Override // v0.o
    public final b2 c() {
        return o0.f26392e;
    }

    @Override // v0.z
    public final void d(v0.b0 b0Var) {
        kotlin.jvm.internal.m.d(b0Var, "null cannot be cast to non-null type androidx.compose.runtime.SnapshotMutableIntStateImpl.IntStateStateRecord");
        this.f26472b = (y1) b0Var;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // v0.z
    public final v0.b0 e(v0.b0 b0Var, v0.b0 b0Var2, v0.b0 b0Var3) {
        if (((y1) b0Var2).f26477c == ((y1) b0Var3).f26477c) {
            return b0Var2;
        }
        return null;
    }

    @Override // l0.h2
    public Object getValue() {
        return Integer.valueOf(h());
    }

    public final int h() {
        return ((y1) v0.m.s(this.f26472b, this)).f26477c;
    }

    public final void i(int i4) {
        v0.g gVarJ;
        y1 y1Var = (y1) v0.m.i(this.f26472b);
        if (y1Var.f26477c != i4) {
            y1 y1Var2 = this.f26472b;
            synchronized (v0.m.f33947b) {
                gVarJ = v0.m.j();
                ((y1) v0.m.n(y1Var2, this, gVarJ, y1Var)).f26477c = i4;
            }
            v0.m.m(gVarJ, this);
        }
    }

    @Override // l0.t0
    public void setValue(Object obj) {
        i(((Number) obj).intValue());
    }

    public final String toString() {
        return "MutableIntState(value=" + ((y1) v0.m.i(this.f26472b)).f26477c + ")@" + hashCode();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i4) {
        parcel.writeInt(h());
    }
}
