package com.google.android.gms.internal.ads;

import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class g9 implements h9 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f8214a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f8215b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f8216c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f8217d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f8218e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Object f8219f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Object f8220g;

    public g9() {
        this.f8214a = 1;
        this.f8219f = new bn0(10);
        this.f8216c = -9223372036854775807L;
    }

    @Override // com.google.android.gms.internal.ads.h9
    public final void a(r2 r2Var, ga gaVar) {
        switch (this.f8214a) {
            case 0:
                int i4 = 0;
                while (true) {
                    l3[] l3VarArr = (l3[]) this.f8220g;
                    if (i4 < l3VarArr.length) {
                        fa faVar = (fa) ((List) this.f8219f).get(i4);
                        gaVar.a();
                        gaVar.b();
                        l3 l3VarB = r2Var.b(gaVar.f8239d, 3);
                        nx1 nx1Var = new nx1();
                        gaVar.b();
                        nx1Var.f11025a = gaVar.f8240e;
                        nx1Var.d("video/mp2t");
                        nx1Var.e("application/dvbsubs");
                        nx1Var.f11040q = Collections.singletonList(faVar.f7946b);
                        nx1Var.f11028d = faVar.f7945a;
                        l3VarB.b(new jy1(nx1Var));
                        l3VarArr[i4] = l3VarB;
                        i4++;
                    }
                    break;
                }
                break;
            default:
                gaVar.a();
                gaVar.b();
                l3 l3VarB2 = r2Var.b(gaVar.f8239d, 5);
                this.f8220g = l3VarB2;
                nx1 nx1Var2 = new nx1();
                gaVar.b();
                nx1Var2.f11025a = gaVar.f8240e;
                nx1Var2.d("video/mp2t");
                nx1Var2.e("application/id3");
                l3VarB2.b(new jy1(nx1Var2));
                break;
        }
    }

    @Override // com.google.android.gms.internal.ads.h9
    public final void b(int i4, long j) {
        switch (this.f8214a) {
            case 0:
                if ((i4 & 4) != 0) {
                    this.f8215b = true;
                    this.f8216c = j;
                    this.f8218e = 0;
                    this.f8217d = 2;
                    break;
                }
                break;
            default:
                if ((i4 & 4) != 0) {
                    this.f8215b = true;
                    this.f8216c = j;
                    this.f8217d = 0;
                    this.f8218e = 0;
                    break;
                }
                break;
        }
    }

    @Override // com.google.android.gms.internal.ads.h9
    public final void c(bn0 bn0Var) {
        boolean z2;
        boolean z8;
        switch (this.f8214a) {
            case 0:
                if (this.f8215b) {
                    if (this.f8217d == 2) {
                        if (bn0Var.B() == 0) {
                            z8 = false;
                        } else {
                            if (bn0Var.K() != 32) {
                                this.f8215b = false;
                            }
                            this.f8217d--;
                            z8 = this.f8215b;
                        }
                        if (!z8) {
                        }
                    }
                    if (this.f8217d == 1) {
                        if (bn0Var.B() == 0) {
                            z2 = false;
                        } else {
                            if (bn0Var.K() != 0) {
                                this.f8215b = false;
                            }
                            this.f8217d--;
                            z2 = this.f8215b;
                        }
                        if (!z2) {
                        }
                    }
                    int i4 = bn0Var.f6618b;
                    int iB = bn0Var.B();
                    for (l3 l3Var : (l3[]) this.f8220g) {
                        bn0Var.E(i4);
                        l3Var.a(iB, bn0Var);
                    }
                    this.f8218e += iB;
                }
                break;
            default:
                ((l3) this.f8220g).getClass();
                if (this.f8215b) {
                    int iB2 = bn0Var.B();
                    int i10 = this.f8218e;
                    if (i10 < 10) {
                        int iMin = Math.min(iB2, 10 - i10);
                        byte[] bArr = bn0Var.f6617a;
                        int i11 = bn0Var.f6618b;
                        bn0 bn0Var2 = (bn0) this.f8219f;
                        System.arraycopy(bArr, i11, bn0Var2.f6617a, this.f8218e, iMin);
                        if (this.f8218e + iMin == 10) {
                            bn0Var2.E(0);
                            if (bn0Var2.K() == 73 && bn0Var2.K() == 68 && bn0Var2.K() == 51) {
                                bn0Var2.G(3);
                                this.f8217d = bn0Var2.g() + 10;
                            } else {
                                yv0.A("Id3Reader", "Discarding invalid ID3 tag");
                                this.f8215b = false;
                            }
                        }
                    }
                    int iMin2 = Math.min(iB2, this.f8217d - this.f8218e);
                    ((l3) this.f8220g).a(iMin2, bn0Var);
                    this.f8218e += iMin2;
                    break;
                }
                break;
        }
    }

    @Override // com.google.android.gms.internal.ads.h9
    public final void zza() {
        switch (this.f8214a) {
            case 0:
                this.f8215b = false;
                this.f8216c = -9223372036854775807L;
                break;
            default:
                this.f8215b = false;
                this.f8216c = -9223372036854775807L;
                break;
        }
    }

    @Override // com.google.android.gms.internal.ads.h9
    public final void zzf() {
        int i4;
        switch (this.f8214a) {
            case 0:
                if (this.f8215b) {
                    iz.N(this.f8216c != -9223372036854775807L);
                    for (l3 l3Var : (l3[]) this.f8220g) {
                        l3Var.e(this.f8216c, 1, this.f8218e, 0, null);
                    }
                    this.f8215b = false;
                }
                break;
            default:
                ((l3) this.f8220g).getClass();
                if (this.f8215b && (i4 = this.f8217d) != 0 && this.f8218e == i4) {
                    iz.N(this.f8216c != -9223372036854775807L);
                    ((l3) this.f8220g).e(this.f8216c, 1, this.f8217d, 0, null);
                    this.f8215b = false;
                    break;
                }
                break;
        }
    }

    public g9(List list) {
        this.f8214a = 0;
        this.f8219f = list;
        this.f8220g = new l3[list.size()];
        this.f8216c = -9223372036854775807L;
    }
}
