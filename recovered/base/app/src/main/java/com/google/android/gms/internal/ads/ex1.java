package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ex1 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f7762a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ bc0 f7763b;

    public /* synthetic */ ex1(bc0 bc0Var, int i4, long j, long j10) {
        this.f7762a = 3;
        this.f7763b = bc0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i4 = this.f7762a;
        int i10 = 18;
        byte b10 = 0;
        bc0 bc0Var = this.f7763b;
        bc0Var.getClass();
        switch (i4) {
            case 0:
                String str = zr0.f15760a;
                jw1 jw1Var = ((pu1) bc0Var.f6536c).f11749a.M;
                jw1Var.h(jw1Var.l(), 1008, new hw1(i10));
                break;
            case 1:
                String str2 = zr0.f15760a;
                jw1 jw1Var2 = ((pu1) bc0Var.f6536c).f11749a.M;
                jw1Var2.h(jw1Var2.l(), 1032, new en1(19, b10));
                break;
            case 2:
                String str3 = zr0.f15760a;
                jw1 jw1Var3 = ((pu1) bc0Var.f6536c).f11749a.M;
                jw1Var3.h(jw1Var3.l(), 1010, new hw1(20));
                break;
            case 3:
                String str4 = zr0.f15760a;
                jw1 jw1Var4 = ((pu1) bc0Var.f6536c).f11749a.M;
                jw1Var4.h(jw1Var4.l(), 1011, new hw1(21));
                break;
            case 4:
                String str5 = zr0.f15760a;
                jw1 jw1Var5 = ((pu1) bc0Var.f6536c).f11749a.M;
                jw1Var5.h(jw1Var5.l(), 1012, new hw1(22));
                break;
            case 5:
                String str6 = zr0.f15760a;
                jw1 jw1Var6 = ((pu1) bc0Var.f6536c).f11749a.M;
                jw1Var6.h(jw1Var6.l(), 1014, new en1(16, b10));
                break;
            case 6:
                String str7 = zr0.f15760a;
                jw1 jw1Var7 = ((pu1) bc0Var.f6536c).f11749a.M;
                jw1Var7.h(jw1Var7.l(), 1029, new en1(17, b10));
                break;
            case 7:
                String str8 = zr0.f15760a;
                jw1 jw1Var8 = ((pu1) bc0Var.f6536c).f11749a.M;
                jw1Var8.h(jw1Var8.l(), 1031, new en1(i10, b10));
                break;
            default:
                String str9 = zr0.f15760a;
                jw1 jw1Var9 = ((pu1) bc0Var.f6536c).f11749a.M;
                jw1Var9.h(jw1Var9.l(), 1007, new hw1(11));
                break;
        }
    }

    public /* synthetic */ ex1(bc0 bc0Var, long j) {
        this.f7762a = 2;
        this.f7763b = bc0Var;
    }

    public /* synthetic */ ex1(bc0 bc0Var, Object obj, int i4) {
        this.f7762a = i4;
        this.f7763b = bc0Var;
    }

    public /* synthetic */ ex1(bc0 bc0Var, String str, long j, long j10) {
        this.f7762a = 0;
        this.f7763b = bc0Var;
    }
}
