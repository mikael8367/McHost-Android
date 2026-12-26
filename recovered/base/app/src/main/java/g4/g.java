package g4;

import android.app.Dialog;
import android.content.DialogInterface;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class g implements DialogInterface.OnCancelListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f21969a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f21970b;

    public /* synthetic */ g(Object obj, int i4) {
        this.f21969a = i4;
        this.f21970b = obj;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialogInterface) {
        switch (this.f21969a) {
            case 0:
                j jVar = (j) this.f21970b;
                Dialog dialog = jVar.f21994x0;
                if (dialog != null) {
                    jVar.onCancel(dialog);
                }
                break;
            default:
                ((z7.g) this.f21970b).b();
                break;
        }
    }
}
