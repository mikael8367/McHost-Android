package com.google.android.gms.internal.ads;

import android.content.DialogInterface;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class mi0 implements DialogInterface.OnCancelListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f10612a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ oi0 f10613b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ y7.d f10614c;

    public /* synthetic */ mi0(oi0 oi0Var, y7.d dVar, int i4) {
        this.f10612a = i4;
        this.f10613b = oi0Var;
        this.f10614c = dVar;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public final /* synthetic */ void onCancel(DialogInterface dialogInterface) {
        switch (this.f10612a) {
            case 0:
                oi0 oi0Var = this.f10613b;
                oi0Var.f11336e.I(oi0Var.f11337f);
                HashMap map = new HashMap();
                map.put("dialog_action", "dismiss");
                oi0Var.o4(oi0Var.f11337f, "dialog_click", map);
                y7.d dVar = this.f10614c;
                if (dVar != null) {
                    dVar.c();
                }
                break;
            default:
                oi0 oi0Var2 = this.f10613b;
                oi0Var2.f11336e.I(oi0Var2.f11337f);
                HashMap map2 = new HashMap();
                map2.put("dialog_action", "dismiss");
                oi0Var2.o4(oi0Var2.f11337f, "rtsdc", map2);
                y7.d dVar2 = this.f10614c;
                if (dVar2 != null) {
                    dVar2.c();
                }
                break;
        }
    }
}
