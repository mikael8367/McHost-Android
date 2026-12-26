package wc;

import com.google.protobuf.Internal;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class k implements Internal.EnumVerifier {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final k f34895a = new k();

    @Override // com.google.protobuf.Internal.EnumVerifier
    public final boolean isInRange(int i4) {
        l lVar;
        if (i4 == 0) {
            lVar = l.APPLICATION_PROCESS_STATE_UNKNOWN;
        } else if (i4 == 1) {
            lVar = l.FOREGROUND;
        } else if (i4 != 2) {
            lVar = i4 != 3 ? null : l.FOREGROUND_BACKGROUND;
        } else {
            lVar = l.BACKGROUND;
        }
        return lVar != null;
    }
}
