package wc;

import com.google.protobuf.Internal;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class a0 implements Internal.EnumVerifier {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a0 f34885a = new a0();

    @Override // com.google.protobuf.Internal.EnumVerifier
    public final boolean isInRange(int i4) {
        b0 b0Var;
        if (i4 != 0) {
            b0Var = i4 != 1 ? null : b0.GENERIC_CLIENT_ERROR;
        } else {
            b0Var = b0.NETWORK_CLIENT_ERROR_REASON_UNKNOWN;
        }
        return b0Var != null;
    }
}
