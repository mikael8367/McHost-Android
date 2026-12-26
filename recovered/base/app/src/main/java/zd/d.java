package zd;

import com.google.android.gms.internal.ads.qi;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public abstract class d extends qi {
    public /* synthetic */ d(od.a aVar) {
        super(aVar);
    }

    public final void s(int i4, StringBuilder sb2) {
        sb2.append("(01)");
        int length = sb2.length();
        sb2.append('9');
        t(sb2, i4, length);
    }

    public final void t(StringBuilder sb2, int i4, int i10) {
        for (int i11 = 0; i11 < 4; i11++) {
            int iK = ze.f.k((i11 * 10) + i4, 10, (od.a) ((ze.f) this.f12058c).f37296b);
            if (iK / 100 == 0) {
                sb2.append('0');
            }
            if (iK / 10 == 0) {
                sb2.append('0');
            }
            sb2.append(iK);
        }
        int i12 = 0;
        for (int i13 = 0; i13 < 13; i13++) {
            int iCharAt = sb2.charAt(i13 + i10) - '0';
            if ((i13 & 1) == 0) {
                iCharAt *= 3;
            }
            i12 += iCharAt;
        }
        int i14 = 10 - (i12 % 10);
        sb2.append(i14 != 10 ? i14 : 0);
    }
}
