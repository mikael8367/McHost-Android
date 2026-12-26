package v8;

import android.app.AlertDialog;
import android.app.Dialog;
import android.content.DialogInterface;
import w8.z;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public class k extends g4.j {
    public Dialog C0;
    public DialogInterface.OnCancelListener D0;
    public AlertDialog E0;

    @Override // g4.j
    public final Dialog C() {
        Dialog dialog = this.C0;
        if (dialog != null) {
            return dialog;
        }
        this.f21990t0 = false;
        if (this.E0 == null) {
            g4.o oVar = this.O;
            g4.p pVar = oVar == null ? null : oVar.f22037f;
            z.h(pVar);
            this.E0 = new AlertDialog.Builder(pVar).create();
        }
        return this.E0;
    }

    @Override // g4.j, android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialogInterface) {
        DialogInterface.OnCancelListener onCancelListener = this.D0;
        if (onCancelListener != null) {
            onCancelListener.onCancel(dialogInterface);
        }
    }
}
