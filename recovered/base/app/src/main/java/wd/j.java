package wd;

import id.l;
import id.m;
import id.n;
import id.o;
import java.util.ArrayList;
import java.util.EnumMap;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class j {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int[] f34960c = {1, 1, 2};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f34961a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f34962b;

    public j(int i4) {
        switch (i4) {
            case 1:
                this.f34961a = new ArrayList();
                this.f34962b = new ArrayList();
                break;
            default:
                this.f34961a = new i(1);
                this.f34962b = new i(0);
                break;
        }
    }

    public void a(int[] iArr, String str) {
        ((ArrayList) this.f34961a).add(iArr);
        ((ArrayList) this.f34962b).add(str);
    }

    public m b(int i4, int i10, od.a aVar) throws id.i {
        EnumMap enumMap;
        int[] iArrM = k.m(aVar, i10, false, f34960c, new int[3]);
        try {
            return ((i) this.f34962b).a(i4, aVar, iArrM);
        } catch (l unused) {
            i iVar = (i) this.f34961a;
            StringBuilder sb2 = iVar.f34959b;
            sb2.setLength(0);
            int[] iArr = iVar.f34958a;
            iArr[0] = 0;
            iArr[1] = 0;
            iArr[2] = 0;
            iArr[3] = 0;
            int i11 = aVar.f28605b;
            int iG = iArrM[1];
            int i12 = 0;
            for (int i13 = 0; i13 < 2 && iG < i11; i13++) {
                int i14 = k.i(aVar, iArr, iG, k.f34966g);
                sb2.append((char) ((i14 % 10) + 48));
                for (int i15 : iArr) {
                    iG += i15;
                }
                if (i14 >= 10) {
                    i12 |= 1 << (1 - i13);
                }
                if (i13 != 1) {
                    iG = aVar.g(aVar.f(iG));
                }
            }
            if (sb2.length() != 2) {
                throw id.i.f23856c;
            }
            if (Integer.parseInt(sb2.toString()) % 4 != i12) {
                throw id.i.f23856c;
            }
            String string = sb2.toString();
            if (string.length() != 2) {
                enumMap = null;
            } else {
                enumMap = new EnumMap(n.class);
                enumMap.put(n.f23870d, Integer.valueOf(string));
            }
            float f10 = i4;
            m mVar = new m(string, null, new o[]{new o((iArrM[0] + iArrM[1]) / 2.0f, f10), new o(iG, f10)}, id.a.M);
            if (enumMap != null) {
                mVar.a(enumMap);
            }
            return mVar;
        }
    }
}
