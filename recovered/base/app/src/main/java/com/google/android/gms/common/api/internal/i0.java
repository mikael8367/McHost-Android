package com.google.android.gms.common.api.internal;

import android.app.Activity;
import android.app.Fragment;
import android.content.Intent;
import android.os.Bundle;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.Iterator;
import java.util.Map;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class i0 extends Fragment implements h {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final WeakHashMap f6005b = new WeakHashMap();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final j0 f6006a = new j0(0, (byte) 0);

    @Override // com.google.android.gms.common.api.internal.h
    public final void a(String str, g gVar) {
        this.f6006a.u(str, gVar);
    }

    @Override // com.google.android.gms.common.api.internal.h
    public final g b(Class cls, String str) {
        return (g) cls.cast(((Map) this.f6006a.f6014c).get(str));
    }

    @Override // com.google.android.gms.common.api.internal.h
    public final Activity c() {
        return getActivity();
    }

    @Override // android.app.Fragment
    public final void dump(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        super.dump(str, fileDescriptor, printWriter, strArr);
        Iterator it = ((Map) this.f6006a.f6014c).values().iterator();
        while (it.hasNext()) {
            ((g) it.next()).dump(str, fileDescriptor, printWriter, strArr);
        }
    }

    @Override // android.app.Fragment
    public final void onActivityResult(int i4, int i10, Intent intent) {
        super.onActivityResult(i4, i10, intent);
        Iterator it = ((Map) this.f6006a.f6014c).values().iterator();
        while (it.hasNext()) {
            ((g) it.next()).onActivityResult(i4, i10, intent);
        }
    }

    @Override // android.app.Fragment
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.f6006a.v(bundle);
    }

    @Override // android.app.Fragment
    public final void onDestroy() {
        super.onDestroy();
        j0 j0Var = this.f6006a;
        j0Var.f6013b = 5;
        Iterator it = ((Map) j0Var.f6014c).values().iterator();
        while (it.hasNext()) {
            ((g) it.next()).onDestroy();
        }
    }

    @Override // android.app.Fragment
    public final void onResume() {
        super.onResume();
        j0 j0Var = this.f6006a;
        j0Var.f6013b = 3;
        Iterator it = ((Map) j0Var.f6014c).values().iterator();
        while (it.hasNext()) {
            ((g) it.next()).onResume();
        }
    }

    @Override // android.app.Fragment
    public final void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        this.f6006a.w(bundle);
    }

    @Override // android.app.Fragment
    public final void onStart() {
        super.onStart();
        j0 j0Var = this.f6006a;
        j0Var.f6013b = 2;
        Iterator it = ((Map) j0Var.f6014c).values().iterator();
        while (it.hasNext()) {
            ((g) it.next()).onStart();
        }
    }

    @Override // android.app.Fragment
    public final void onStop() {
        super.onStop();
        j0 j0Var = this.f6006a;
        j0Var.f6013b = 4;
        Iterator it = ((Map) j0Var.f6014c).values().iterator();
        while (it.hasNext()) {
            ((g) it.next()).onStop();
        }
    }
}
