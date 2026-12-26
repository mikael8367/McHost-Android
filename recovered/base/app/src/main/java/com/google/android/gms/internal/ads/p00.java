package com.google.android.gms.internal.ads;

import android.content.DialogInterface;
import android.webkit.JsPromptResult;
import android.webkit.JsResult;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class p00 implements DialogInterface.OnCancelListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f11455a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f11456b;

    public /* synthetic */ p00(Object obj, int i4) {
        this.f11455a = i4;
        this.f11456b = obj;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialogInterface) {
        switch (this.f11455a) {
            case 0:
                ((JsResult) this.f11456b).cancel();
                break;
            case 1:
                ((JsPromptResult) this.f11456b).cancel();
                break;
            default:
                y7.d dVar = (y7.d) this.f11456b;
                if (dVar != null) {
                    dVar.c();
                }
                break;
        }
    }
}
