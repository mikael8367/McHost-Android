package com.google.android.gms.internal.ads;

import java.io.InputStream;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class d0 implements oi.g, oi.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f7068a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public long f7069b;

    public /* synthetic */ d0(int i4, long j) {
        this.f7068a = i4;
        this.f7069b = j;
    }

    public static d0 a(q2 q2Var, bn0 bn0Var) {
        q2Var.i(bn0Var.f6617a, 0, 8);
        bn0Var.E(0);
        return new d0(bn0Var.b(), bn0Var.a());
    }

    @Override // oi.f
    public boolean b() {
        return true;
    }

    @Override // oi.f
    public boolean e() {
        return false;
    }

    @Override // oi.g
    public int f() {
        int i4 = oi.j.F;
        return 5;
    }

    @Override // oi.g
    public InputStream g(InputStream inputStream, oi.a aVar) {
        wi.b bVar;
        int i4 = this.f7068a;
        long j = this.f7069b;
        if (j == 4) {
            wi.c cVar = new wi.c();
            cVar.f35124b = 0;
            cVar.f35123a = i4 + 5;
            bVar = cVar;
        } else if (j == 5) {
            wi.a aVar2 = new wi.a(3);
            aVar2.f35120b = i4;
            bVar = aVar2;
        } else if (j == 6) {
            wi.a aVar3 = new wi.a(0);
            aVar3.f35120b = i4;
            bVar = aVar3;
        } else if (j == 7) {
            wi.a aVar4 = new wi.a(1);
            aVar4.f35120b = i4 + 8;
            bVar = aVar4;
        } else if (j == 8) {
            wi.a aVar5 = new wi.a(2);
            aVar5.f35120b = i4 + 4;
            bVar = aVar5;
        } else if (j == 9) {
            wi.a aVar6 = new wi.a(4);
            aVar6.f35120b = i4;
            bVar = aVar6;
        } else {
            bVar = null;
        }
        return new oi.j(inputStream, bVar);
    }

    @Override // oi.f
    public boolean h() {
        return false;
    }
}
