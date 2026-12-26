package l0;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class y0 extends v0.a0 implements Parcelable, v0.o, t0, h2 {
    public static final Parcelable.Creator<y0> CREATOR = new v0(2);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public z1 f26476b;

    public y0(long j) {
        this.f26476b = new z1(j);
    }

    @Override // v0.z
    public final v0.b0 a() {
        return this.f26476b;
    }

    @Override // v0.o
    public final b2 c() {
        return o0.f26392e;
    }

    @Override // v0.z
    public final void d(v0.b0 b0Var) {
        kotlin.jvm.internal.m.d(b0Var, "null cannot be cast to non-null type androidx.compose.runtime.SnapshotMutableLongStateImpl.LongStateStateRecord");
        this.f26476b = (z1) b0Var;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // v0.z
    public final v0.b0 e(v0.b0 b0Var, v0.b0 b0Var2, v0.b0 b0Var3) {
        if (((z1) b0Var2).f26484c == ((z1) b0Var3).f26484c) {
            return b0Var2;
        }
        return null;
    }

    @Override // l0.h2
    public Object getValue() {
        return Long.valueOf(h());
    }

    public final long h() {
        return ((z1) v0.m.s(this.f26476b, this)).f26484c;
    }

    public final void i(long j) {
        v0.g gVarJ;
        z1 z1Var = (z1) v0.m.i(this.f26476b);
        if (z1Var.f26484c != j) {
            z1 z1Var2 = this.f26476b;
            synchronized (v0.m.f33947b) {
                gVarJ = v0.m.j();
                ((z1) v0.m.n(z1Var2, this, gVarJ, z1Var)).f26484c = j;
            }
            v0.m.m(gVarJ, this);
        }
    }

    @Override // l0.t0
    public void setValue(Object obj) {
        i(((Number) obj).longValue());
    }

    public final String toString() {
        return "MutableLongState(value=" + ((z1) v0.m.i(this.f26476b)).f26484c + ")@" + hashCode();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i4) {
        parcel.writeLong(h());
    }
}
