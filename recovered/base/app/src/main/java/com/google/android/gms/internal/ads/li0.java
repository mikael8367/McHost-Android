package com.google.android.gms.internal.ads;

import android.content.DialogInterface;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class li0 implements DialogInterface.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f10234a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ oi0 f10235b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ y7.d f10236c;

    public /* synthetic */ li0(oi0 oi0Var, y7.d dVar, int i4) {
        this.f10234a = i4;
        this.f10235b = oi0Var;
        this.f10236c = dVar;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final /* synthetic */ void onClick(DialogInterface dialogInterface, int i4) {
        switch (this.f10234a) {
            case 0:
                oi0 oi0Var = this.f10235b;
                oi0Var.f11336e.I(oi0Var.f11337f);
                HashMap map = new HashMap();
                map.put("dialog_action", "dismiss");
                oi0Var.o4(oi0Var.f11337f, "dialog_click", map);
                y7.d dVar = this.f10236c;
                if (dVar != null) {
                    dVar.c();
                }
                break;
            default:
                oi0 oi0Var2 = this.f10235b;
                oi0Var2.f11336e.I(oi0Var2.f11337f);
                HashMap map2 = new HashMap();
                map2.put("dialog_action", "dismiss");
                oi0Var2.o4(oi0Var2.f11337f, "rtsdc", map2);
                y7.d dVar2 = this.f10236c;
                if (dVar2 != null) {
                    dVar2.c();
                }
                break;
        }
    }
}
