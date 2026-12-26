package uh;

import androidx.room.p0;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class e extends p0 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final e f33639e = new e();

    @Override // androidx.room.p0
    public final boolean f(Object obj, Object obj2) {
        return obj.equals(obj2);
    }

    @Override // androidx.room.p0
    public final int i(Object obj) {
        if (obj == null) {
            return 0;
        }
        return obj.hashCode();
    }
}
