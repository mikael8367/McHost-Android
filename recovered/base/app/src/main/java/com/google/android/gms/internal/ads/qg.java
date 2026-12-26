package com.google.android.gms.internal.ads;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class qg extends bh {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f12047h = 1;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Object f12048i;
    public final Object j;

    public qg(hg hgVar, zd zdVar, int i4, Context context) {
        super(hgVar, "OMIkKkze+2oS5rKE0AgnXxEyEgkFs1kR2zAHokfUBSjbvOKi2WmToSQD7cE9iakR", "JlWZq3R71evFvCoApPRiHmYv3OARdN7jQdew17n0tIs=", zdVar, i4, 31);
        this.f12048i = null;
        this.j = context;
    }

    @Override // com.google.android.gms.internal.ads.bh
    public final void a() {
        switch (this.f12047h) {
            case 0:
                View view = (View) this.j;
                if (view == null) {
                    return;
                }
                Boolean bool = (Boolean) v7.r.f34166e.f34169c.a(yl.G3);
                boolean zBooleanValue = bool.booleanValue();
                Object[] objArr = (Object[]) this.f6570e.invoke(null, view, (Activity) this.f12048i, bool);
                zd zdVar = this.f6569d;
                synchronized (zdVar) {
                    try {
                        long jLongValue = ((Long) objArr[0]).longValue();
                        zdVar.c();
                        ((ne) zdVar.f6964b).h0(jLongValue);
                        long jLongValue2 = ((Long) objArr[1]).longValue();
                        zdVar.c();
                        ((ne) zdVar.f6964b).i0(jLongValue2);
                        if (zBooleanValue) {
                            String str = (String) objArr[2];
                            zdVar.c();
                            ((ne) zdVar.f6964b).j0(str);
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                    break;
                }
                return;
            default:
                zd zdVar2 = this.f6569d;
                zdVar2.c();
                ((ne) zdVar2.f6964b).C(-1L);
                zdVar2.c();
                ((ne) zdVar2.f6964b).D(-1L);
                Context context = (Context) this.j;
                if (context == null) {
                    context = this.f6566a.f8636a;
                }
                if (((List) this.f12048i) == null) {
                    this.f12048i = (List) this.f6570e.invoke(null, context);
                }
                List list = (List) this.f12048i;
                if (list == null || list.size() != 2) {
                    return;
                }
                synchronized (zdVar2) {
                    long jLongValue3 = ((Long) ((List) this.f12048i).get(0)).longValue();
                    zdVar2.c();
                    ((ne) zdVar2.f6964b).C(jLongValue3);
                    long jLongValue4 = ((Long) ((List) this.f12048i).get(1)).longValue();
                    zdVar2.c();
                    ((ne) zdVar2.f6964b).D(jLongValue4);
                    break;
                }
                return;
        }
    }

    public qg(hg hgVar, zd zdVar, int i4, View view, Activity activity) {
        super(hgVar, "QyYMDi1LgA5BLpFAKlMkwtyQ7ImSzOvajxXj984RYUAaZnlZhFCfUXIG8OVC2W7R", "1ge5AUvIi0iL/j5B0zvENe2mm1b5DmQtOieWYx8cLeo=", zdVar, i4, 62);
        this.j = view;
        this.f12048i = activity;
    }
}
