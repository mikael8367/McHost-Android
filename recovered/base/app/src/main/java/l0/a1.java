package l0;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class a1 extends v0.a0 implements Parcelable, v0.o {
    public static final Parcelable.Creator<a1> CREATOR = new z0();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final b2 f26228b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public a2 f26229c;

    public a1(Object obj, b2 b2Var) {
        this.f26228b = b2Var;
        this.f26229c = new a2(obj);
    }

    @Override // v0.z
    public final v0.b0 a() {
        return this.f26229c;
    }

    @Override // v0.o
    public final b2 c() {
        return this.f26228b;
    }

    @Override // v0.z
    public final void d(v0.b0 b0Var) {
        kotlin.jvm.internal.m.d(b0Var, "null cannot be cast to non-null type androidx.compose.runtime.SnapshotMutableStateImpl.StateStateRecord<T of androidx.compose.runtime.SnapshotMutableStateImpl>");
        this.f26229c = (a2) b0Var;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // v0.z
    public final v0.b0 e(v0.b0 b0Var, v0.b0 b0Var2, v0.b0 b0Var3) {
        if (this.f26228b.a(((a2) b0Var2).f26230c, ((a2) b0Var3).f26230c)) {
            return b0Var2;
        }
        return null;
    }

    @Override // l0.h2
    public final Object getValue() {
        return ((a2) v0.m.s(this.f26229c, this)).f26230c;
    }

    @Override // l0.t0
    public final void setValue(Object obj) {
        v0.g gVarJ;
        a2 a2Var = (a2) v0.m.i(this.f26229c);
        if (this.f26228b.a(a2Var.f26230c, obj)) {
            return;
        }
        a2 a2Var2 = this.f26229c;
        synchronized (v0.m.f33947b) {
            gVarJ = v0.m.j();
            ((a2) v0.m.n(a2Var2, this, gVarJ, a2Var)).f26230c = obj;
        }
        v0.m.m(gVarJ, this);
    }

    public final String toString() {
        return "MutableState(value=" + ((a2) v0.m.i(this.f26229c)).f26230c + ")@" + hashCode();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i4) {
        int i10;
        parcel.writeValue(getValue());
        o0 o0Var = o0.f26390c;
        b2 b2Var = this.f26228b;
        if (kotlin.jvm.internal.m.a(b2Var, o0Var)) {
            i10 = 0;
        } else if (kotlin.jvm.internal.m.a(b2Var, o0.f26392e)) {
            i10 = 1;
        } else {
            if (!kotlin.jvm.internal.m.a(b2Var, o0.f26391d)) {
                throw new IllegalStateException("Only known types of MutableState's SnapshotMutationPolicy are supported");
            }
            i10 = 2;
        }
        parcel.writeInt(i10);
    }
}
