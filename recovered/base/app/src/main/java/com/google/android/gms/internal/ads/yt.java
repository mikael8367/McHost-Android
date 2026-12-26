package com.google.android.gms.internal.ads;

import android.content.DialogInterface;
import android.content.Intent;
import android.provider.CalendarContract;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class yt implements DialogInterface.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f15374a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ zt f15375b;

    public /* synthetic */ yt(zt ztVar, int i4) {
        this.f15374a = i4;
        this.f15375b = ztVar;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i4) {
        switch (this.f15374a) {
            case 0:
                zt ztVar = this.f15375b;
                ztVar.getClass();
                Intent data = new Intent("android.intent.action.EDIT").setData(CalendarContract.Events.CONTENT_URI);
                data.putExtra("title", ztVar.C);
                data.putExtra("eventLocation", ztVar.G);
                data.putExtra("description", ztVar.F);
                long j = ztVar.D;
                if (j > -1) {
                    data.putExtra("beginTime", j);
                }
                long j10 = ztVar.E;
                if (j10 > -1) {
                    data.putExtra("endTime", j10);
                }
                data.setFlags(268435456);
                z7.d0 d0Var = u7.k.C.f33309c;
                z7.d0.s(ztVar.f15773f, data);
                break;
            default:
                this.f15375b.x("Operation denied by user.");
                break;
        }
    }
}
