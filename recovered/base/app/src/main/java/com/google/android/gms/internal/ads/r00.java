package com.google.android.gms.internal.ads;

import android.content.DialogInterface;
import android.content.Intent;
import android.webkit.JsPromptResult;
import android.widget.EditText;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class r00 implements DialogInterface.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f12212a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f12213b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f12214c;

    public /* synthetic */ r00(int i4, Object obj, Object obj2) {
        this.f12212a = i4;
        this.f12213b = obj;
        this.f12214c = obj2;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i4) {
        switch (this.f12212a) {
            case 0:
                ((JsPromptResult) this.f12213b).confirm(((EditText) this.f12214c).getText().toString());
                break;
            default:
                z7.g gVar = (z7.g) this.f12213b;
                String str = (String) this.f12214c;
                gVar.getClass();
                z7.d0 d0Var = u7.k.C.f33309c;
                z7.d0.s(gVar.f36999a, Intent.createChooser(new Intent("android.intent.action.SEND").setType("text/plain").putExtra("android.intent.extra.TEXT", str), "Share via"));
                break;
        }
    }
}
