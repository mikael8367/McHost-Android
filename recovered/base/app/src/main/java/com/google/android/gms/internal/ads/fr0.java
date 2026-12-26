package com.google.android.gms.internal.ads;

import java.util.LinkedList;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class fr0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f8078b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f8079c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final LinkedList f8077a = new LinkedList();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final sr0 f8080d = new sr0(0);

    public fr0(int i4, int i10) {
        this.f8078b = i4;
        this.f8079c = i10;
    }

    public final void a() {
        while (true) {
            LinkedList linkedList = this.f8077a;
            if (linkedList.isEmpty()) {
                return;
            }
            kr0 kr0Var = (kr0) linkedList.getFirst();
            u7.k.C.f33316k.getClass();
            if (System.currentTimeMillis() - kr0Var.f9911d < this.f8079c) {
                return;
            }
            sr0 sr0Var = this.f8080d;
            sr0Var.f12918e++;
            ((rr0) sr0Var.f12919f).f12511b++;
            linkedList.remove();
        }
    }
}
