package l0;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class w0 extends v0.a0 implements Parcelable, v0.o, t0, h2 {
    public static final Parcelable.Creator<w0> CREATOR = new v0(0);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public x1 f26447b;

    public w0(float f10) {
        this.f26447b = new x1(f10);
    }

    @Override // v0.z
    public final v0.b0 a() {
        return this.f26447b;
    }

    @Override // v0.o
    public final b2 c() {
        return o0.f26392e;
    }

    @Override // v0.z
    public final void d(v0.b0 b0Var) {
        kotlin.jvm.internal.m.d(b0Var, "null cannot be cast to non-null type androidx.compose.runtime.SnapshotMutableFloatStateImpl.FloatStateStateRecord");
        this.f26447b = (x1) b0Var;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // v0.z
    public final v0.b0 e(v0.b0 b0Var, v0.b0 b0Var2, v0.b0 b0Var3) {
        if (((x1) b0Var2).f26473c == ((x1) b0Var3).f26473c) {
            return b0Var2;
        }
        return null;
    }

    @Override // l0.h2
    public Object getValue() {
        return Float.valueOf(h());
    }

    public final float h() {
        return ((x1) v0.m.s(this.f26447b, this)).f26473c;
    }

    public final void i(float f10) {
        v0.g gVarJ;
        x1 x1Var = (x1) v0.m.i(this.f26447b);
        if (x1Var.f26473c == f10) {
            return;
        }
        x1 x1Var2 = this.f26447b;
        synchronized (v0.m.f33947b) {
            gVarJ = v0.m.j();
            ((x1) v0.m.n(x1Var2, this, gVarJ, x1Var)).f26473c = f10;
        }
        v0.m.m(gVarJ, this);
    }

    @Override // l0.t0
    public void setValue(Object obj) {
        i(((Number) obj).floatValue());
    }

    public final String toString() {
        return "MutableFloatState(value=" + ((x1) v0.m.i(this.f26447b)).f26473c + ")@" + hashCode();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i4) {
        parcel.writeFloat(h());
    }
}
