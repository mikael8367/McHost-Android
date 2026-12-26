package z7;

import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class i implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Context f37012a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f37013b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ boolean f37014c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f37015d;

    public i(j jVar, Context context, String str, boolean z2, boolean z8) {
        this.f37012a = context;
        this.f37013b = str;
        this.f37014c = z2;
        this.f37015d = z8;
    }

    @Override // java.lang.Runnable
    public final void run() {
        d0 d0Var = u7.k.C.f33309c;
        Context context = this.f37012a;
        AlertDialog.Builder builderK = d0.k(context);
        builderK.setMessage(this.f37013b);
        if (this.f37014c) {
            builderK.setTitle("Error");
        } else {
            builderK.setTitle("Info");
        }
        if (this.f37015d) {
            builderK.setNeutralButton("Dismiss", (DialogInterface.OnClickListener) null);
        } else {
            builderK.setPositiveButton("Learn More", new d(this, context));
            builderK.setNegativeButton("Dismiss", (DialogInterface.OnClickListener) null);
        }
        builderK.create().show();
    }
}
