package com.google.android.gms.internal.ads;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class ca {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f6838a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final List f6839b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final l3[] f6840c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ba0 f6841d;

    public ca(int i4, List list) {
        this.f6838a = i4;
        switch (i4) {
            case 1:
                this.f6839b = list;
                this.f6840c = new l3[list.size()];
                ba0 ba0Var = new ba0(new vf(this, 5));
                this.f6841d = ba0Var;
                ba0Var.t(3);
                break;
            default:
                this.f6839b = list;
                this.f6840c = new l3[list.size()];
                this.f6841d = new ba0(new wy0(this, 4));
                break;
        }
    }

    public final void a(r2 r2Var, ga gaVar) {
        switch (this.f6838a) {
            case 0:
                int i4 = 0;
                while (true) {
                    l3[] l3VarArr = this.f6840c;
                    if (i4 < l3VarArr.length) {
                        gaVar.a();
                        gaVar.b();
                        l3 l3VarB = r2Var.b(gaVar.f8239d, 3);
                        jy1 jy1Var = (jy1) this.f6839b.get(i4);
                        String str = jy1Var.f9560o;
                        boolean z2 = true;
                        if (!"application/cea-608".equals(str) && !"application/cea-708".equals(str)) {
                            z2 = false;
                        }
                        iz.L(z2, "Invalid closed caption MIME type provided: %s", str);
                        String str2 = jy1Var.f9547a;
                        if (str2 == null) {
                            gaVar.b();
                            str2 = gaVar.f8240e;
                        }
                        nx1 nx1Var = new nx1();
                        nx1Var.f11025a = str2;
                        nx1Var.d("video/mp2t");
                        nx1Var.e(str);
                        nx1Var.f11029e = jy1Var.f9551e;
                        nx1Var.f11028d = jy1Var.f9550d;
                        nx1Var.M = jy1Var.N;
                        nx1Var.f11040q = jy1Var.f9563r;
                        l3VarB.b(new jy1(nx1Var));
                        l3VarArr[i4] = l3VarB;
                        i4++;
                    }
                    break;
                }
                break;
            default:
                int i10 = 0;
                while (true) {
                    l3[] l3VarArr2 = this.f6840c;
                    if (i10 < l3VarArr2.length) {
                        gaVar.a();
                        gaVar.b();
                        l3 l3VarB2 = r2Var.b(gaVar.f8239d, 3);
                        jy1 jy1Var2 = (jy1) this.f6839b.get(i10);
                        String str3 = jy1Var2.f9560o;
                        boolean z8 = true;
                        if (!"application/cea-608".equals(str3) && !"application/cea-708".equals(str3)) {
                            z8 = false;
                        }
                        iz.L(z8, "Invalid closed caption MIME type provided: %s", str3);
                        nx1 nx1Var2 = new nx1();
                        gaVar.b();
                        nx1Var2.f11025a = gaVar.f8240e;
                        nx1Var2.d("video/mp2t");
                        nx1Var2.e(str3);
                        nx1Var2.f11029e = jy1Var2.f9551e;
                        nx1Var2.f11028d = jy1Var2.f9550d;
                        nx1Var2.M = jy1Var2.N;
                        nx1Var2.f11040q = jy1Var2.f9563r;
                        l3VarB2.b(new jy1(nx1Var2));
                        l3VarArr2[i10] = l3VarB2;
                        i10++;
                    }
                    break;
                }
                break;
        }
    }

    public void b(long j, bn0 bn0Var) {
        if (bn0Var.B() < 9) {
            return;
        }
        int iB = bn0Var.b();
        int iB2 = bn0Var.b();
        int iK = bn0Var.K();
        if (iB == 434 && iB2 == 1195456820 && iK == 3) {
            this.f6841d.u(j, bn0Var);
        }
    }
}
