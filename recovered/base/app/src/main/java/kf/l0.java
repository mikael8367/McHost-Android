package kf;

import android.content.Context;
import cf.g1;
import cf.n5;
import com.fatfrog.mchost.R;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class l0 extends s0 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final l0 f26010d;

    /* JADX WARN: Code duplicated, block: B:14:0x0020  */
    static {
        String str;
        Object objI;
        h1.f fVarH = g1.h();
        Context context = qf.c.f30553c;
        if (context != null) {
            try {
                objI = context.getString(R.string.t_6ce6c512ea);
            } catch (Throwable th2) {
                objI = n5.i(th2);
            }
            if (objI instanceof vf.h) {
                objI = null;
            }
            str = (String) objI;
            if (str == null) {
                str = "Files";
            }
        } else {
            str = "Files";
        }
        f26010d = new l0("dashboard/{serverId}/files", fVarH, str);
    }
}
