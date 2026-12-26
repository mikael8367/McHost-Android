package wc;

import com.google.protobuf.Internal;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class u0 implements Internal.EnumVerifier {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final u0 f34914a = new u0();

    @Override // com.google.protobuf.Internal.EnumVerifier
    public final boolean isInRange(int i4) {
        v0 v0Var;
        if (i4 != 0) {
            v0Var = i4 != 1 ? null : v0.FL_LEGACY_V1;
        } else {
            v0Var = v0.SOURCE_UNKNOWN;
        }
        return v0Var != null;
    }
}
