package e;

import android.content.Context;
import cf.n5;
import com.fatfrog.mchost.R;
import com.google.android.gms.tasks.OnFailureListener;
import kotlin.jvm.internal.m;
import l0.t0;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class b implements g.b, OnFailureListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ t0 f20346a;

    public /* synthetic */ b(t0 t0Var) {
        this.f20346a = t0Var;
    }

    @Override // g.b
    public void onActivityResult(Object obj) {
        ((kg.c) this.f20346a.getValue()).invoke(obj);
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0021  */
    @Override // com.google.android.gms.tasks.OnFailureListener
    public void onFailure(Exception it) {
        String str;
        Object objI;
        t0 t0Var = this.f20346a;
        m.f(it, "it");
        Context context = qf.c.f30553c;
        if (context != null) {
            try {
                objI = context.getString(R.string.pst_drive_failed);
            } catch (Throwable th2) {
                objI = n5.i(th2);
            }
            if (objI instanceof vf.h) {
                objI = null;
            }
            str = (String) objI;
            if (str == null) {
                str = "Google Drive access was not allowed.";
            }
        } else {
            str = "Google Drive access was not allowed.";
        }
        t0Var.setValue(str);
    }
}
