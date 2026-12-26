package com.google.android.gms.common.api.internal;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.os.Parcelable;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.Iterator;
import java.util.Map;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class k0 extends g4.m implements h {

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    public static final WeakHashMap f6016p0 = new WeakHashMap();

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    public final j0 f6017o0 = new j0(0, (byte) 0);

    @Override // com.google.android.gms.common.api.internal.h
    public final void a(String str, g gVar) {
        this.f6017o0.u(str, gVar);
    }

    @Override // com.google.android.gms.common.api.internal.h
    public final g b(Class cls, String str) {
        return (g) cls.cast(((Map) this.f6017o0.f6014c).get(str));
    }

    @Override // com.google.android.gms.common.api.internal.h
    public final Activity c() {
        g4.o oVar = this.O;
        if (oVar == null) {
            return null;
        }
        return oVar.f22036e;
    }

    @Override // g4.m
    public final void e(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        super.e(str, fileDescriptor, printWriter, strArr);
        Iterator it = ((Map) this.f6017o0.f6014c).values().iterator();
        while (it.hasNext()) {
            ((g) it.next()).dump(str, fileDescriptor, printWriter, strArr);
        }
    }

    @Override // g4.m
    public final void o(int i4, int i10, Intent intent) {
        super.o(i4, i10, intent);
        Iterator it = ((Map) this.f6017o0.f6014c).values().iterator();
        while (it.hasNext()) {
            ((g) it.next()).onActivityResult(i4, i10, intent);
        }
    }

    @Override // g4.m
    public final void q(Bundle bundle) {
        Parcelable parcelable;
        this.Y = true;
        if (bundle != null && (parcelable = bundle.getParcelable("android:support:fragments")) != null) {
            this.P.R(parcelable);
            g4.c0 c0Var = this.P;
            c0Var.E = false;
            c0Var.F = false;
            c0Var.L.f21968f = false;
            c0Var.t(1);
        }
        g4.c0 c0Var2 = this.P;
        if (c0Var2.f21942s < 1) {
            c0Var2.E = false;
            c0Var2.F = false;
            c0Var2.L.f21968f = false;
            c0Var2.t(1);
        }
        this.f6017o0.v(bundle);
    }

    @Override // g4.m
    public final void r() {
        this.Y = true;
        j0 j0Var = this.f6017o0;
        j0Var.f6013b = 5;
        Iterator it = ((Map) j0Var.f6014c).values().iterator();
        while (it.hasNext()) {
            ((g) it.next()).onDestroy();
        }
    }

    @Override // g4.m
    public final void v() {
        this.Y = true;
        j0 j0Var = this.f6017o0;
        j0Var.f6013b = 3;
        Iterator it = ((Map) j0Var.f6014c).values().iterator();
        while (it.hasNext()) {
            ((g) it.next()).onResume();
        }
    }

    @Override // g4.m
    public final void w(Bundle bundle) {
        this.f6017o0.w(bundle);
    }

    @Override // g4.m
    public final void x() {
        this.Y = true;
        j0 j0Var = this.f6017o0;
        j0Var.f6013b = 2;
        Iterator it = ((Map) j0Var.f6014c).values().iterator();
        while (it.hasNext()) {
            ((g) it.next()).onStart();
        }
    }

    @Override // g4.m
    public final void y() {
        this.Y = true;
        j0 j0Var = this.f6017o0;
        j0Var.f6013b = 4;
        Iterator it = ((Map) j0Var.f6014c).values().iterator();
        while (it.hasNext()) {
            ((g) it.next()).onStop();
        }
    }
}
