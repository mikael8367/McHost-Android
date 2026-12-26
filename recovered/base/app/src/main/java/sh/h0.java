package sh;

import java.security.PrivilegedAction;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class h0 implements PrivilegedAction {
    @Override // java.security.PrivilegedAction
    public final Object run() {
        return System.getenv("TURN_OFF_LR_LOOP_ENTRY_BRANCH_OPT");
    }
}
