package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class r1 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f12244a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ zu f12245b;

    public /* synthetic */ r1(zu zuVar, long j, int i4) {
        this.f12244a = 1;
        this.f12245b = zuVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i4 = this.f12244a;
        zu zuVar = this.f12245b;
        zuVar.getClass();
        switch (i4) {
            case 0:
                String str = zr0.f15760a;
                jw1 jw1Var = ((pu1) zuVar.f15779b).f11749a.M;
                jw1Var.h(jw1Var.l(), 1016, new en1(22, (byte) 0));
                break;
            case 1:
                String str2 = zr0.f15760a;
                jw1 jw1Var2 = ((pu1) zuVar.f15779b).f11749a.M;
                jw1Var2.h(jw1Var2.k((vz1) jw1Var2.f9520d.f8025e), 1021, new en1(25, (byte) 0));
                break;
            case 2:
                String str3 = zr0.f15760a;
                jw1 jw1Var3 = ((pu1) zuVar.f15779b).f11749a.M;
                jw1Var3.h(jw1Var3.l(), 1019, new en1(23, (byte) 0));
                break;
            case 3:
                String str4 = zr0.f15760a;
                jw1 jw1Var4 = ((pu1) zuVar.f15779b).f11749a.M;
                jw1Var4.h(jw1Var4.l(), 1030, new en1(26, (byte) 0));
                break;
            default:
                String str5 = zr0.f15760a;
                jw1 jw1Var5 = ((pu1) zuVar.f15779b).f11749a.M;
                jw1Var5.h(jw1Var5.l(), 1015, new en1(21, (byte) 0));
                break;
        }
    }

    public /* synthetic */ r1(zu zuVar, Object obj, int i4) {
        this.f12244a = i4;
        this.f12245b = zuVar;
    }

    public /* synthetic */ r1(zu zuVar, String str, long j, long j10) {
        this.f12244a = 0;
        this.f12245b = zuVar;
    }
}
