package com.google.android.gms.internal.ads;

import android.content.Context;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class ol0 extends v7.f0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f11352a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final q20 f11353b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final qq0 f11354c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final y7 f11355d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public v7.x f11356e;

    public ol0(q20 q20Var, Context context, String str) {
        qq0 qq0Var = new qq0();
        this.f11354c = qq0Var;
        this.f11355d = new y7();
        this.f11353b = q20Var;
        qq0Var.f12127c = str;
        this.f11352a = context;
    }

    @Override // v7.g0
    public final void C3(to toVar) {
        this.f11355d.f14784a = toVar;
    }

    @Override // v7.g0
    public final void D2(uq uqVar) {
        qq0 qq0Var = this.f11354c;
        qq0Var.f12137n = uqVar;
        qq0Var.f12128d = new v7.y2(false, true, false);
    }

    @Override // v7.g0
    public final void F0(s7.d dVar) {
        qq0 qq0Var = this.f11354c;
        qq0Var.f12134k = dVar;
        if (dVar != null) {
            qq0Var.f12129e = dVar.f32071a;
            qq0Var.f12135l = dVar.f32072b;
        }
    }

    @Override // v7.g0
    public final void H0(v7.y0 y0Var) {
        this.f11354c.f12147x = y0Var;
    }

    @Override // v7.g0
    public final void S1(String str, xo xoVar, vo voVar) {
        y7 y7Var = this.f11355d;
        ((q.u) y7Var.f14789f).put(str, xoVar);
        if (voVar != null) {
            ((q.u) y7Var.C).put(str, voVar);
        }
    }

    @Override // v7.g0
    public final void a1(s7.a aVar) {
        qq0 qq0Var = this.f11354c;
        qq0Var.j = aVar;
        if (aVar != null) {
            qq0Var.f12129e = aVar.f32063a;
        }
    }

    @Override // v7.g0
    public final void h3(zo zoVar, v7.e3 e3Var) {
        this.f11355d.f14787d = zoVar;
        this.f11354c.f12126b = e3Var;
    }

    @Override // v7.g0
    public final void m2(yq yqVar) {
        this.f11355d.f14788e = yqVar;
    }

    @Override // v7.g0
    public final void q2(xn xnVar) {
        this.f11354c.f12132h = xnVar;
    }

    @Override // v7.g0
    public final void r3(so soVar) {
        this.f11355d.f14785b = soVar;
    }

    @Override // v7.g0
    public final void u3(v7.x xVar) {
        this.f11356e = xVar;
    }

    @Override // v7.g0
    public final void y1(bp bpVar) {
        this.f11355d.f14786c = bpVar;
    }

    @Override // v7.g0
    public final v7.d0 zze() {
        y7 y7Var = this.f11355d;
        y7Var.getClass();
        mb0 mb0Var = new mb0(y7Var);
        ArrayList arrayList = new ArrayList();
        if (mb0Var.f10538c != null) {
            arrayList.add(Integer.toString(6));
        }
        if (mb0Var.f10536a != null) {
            arrayList.add(Integer.toString(1));
        }
        if (mb0Var.f10537b != null) {
            arrayList.add(Integer.toString(2));
        }
        q.u uVar = mb0Var.f10541f;
        if (!uVar.isEmpty()) {
            arrayList.add(Integer.toString(3));
        }
        if (mb0Var.f10540e != null) {
            arrayList.add(Integer.toString(7));
        }
        qq0 qq0Var = this.f11354c;
        qq0Var.f12130f = arrayList;
        ArrayList arrayList2 = new ArrayList(uVar.f30119c);
        for (int i4 = 0; i4 < uVar.f30119c; i4++) {
            arrayList2.add((String) uVar.g(i4));
        }
        qq0Var.f12131g = arrayList2;
        if (qq0Var.f12126b == null) {
            qq0Var.f12126b = v7.e3.e();
        }
        return new pl0(this.f11352a, this.f11353b, qq0Var, mb0Var, this.f11356e);
    }
}
