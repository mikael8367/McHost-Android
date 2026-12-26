package wd;

import id.m;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class e extends k {
    public static final int[] j = {0, 11, 13, 14, 19, 25, 28, 21, 22, 26};

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final int[] f34944k = {1, 1, 1, 1, 1, 1};

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final int[][] f34945l = {new int[]{56, 52, 50, 49, 44, 38, 35, 42, 41, 37}, new int[]{7, 11, 13, 14, 19, 25, 28, 21, 22, 26}};

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f34946h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Object f34947i;

    public e(int i4) {
        this.f34946h = i4;
        switch (i4) {
            case 1:
                this.f34947i = new int[4];
                break;
            case 2:
                this.f34947i = new int[4];
                break;
            case 3:
                this.f34947i = new e(0);
                break;
            default:
                this.f34947i = new int[4];
                break;
        }
    }

    public static m p(m mVar) throws id.e {
        String str = mVar.f23862a;
        if (str.charAt(0) != '0') {
            throw id.e.a();
        }
        m mVar2 = new m(str.substring(1), null, mVar.f23864c, id.a.K);
        Map map = mVar.f23866e;
        if (map != null) {
            mVar2.a(map);
        }
        return mVar2;
    }

    @Override // wd.h, id.k
    public m a(id.b bVar, Map map) {
        switch (this.f34946h) {
            case 3:
                return p(((e) this.f34947i).a(bVar, map));
            default:
                return super.a(bVar, map);
        }
    }

    @Override // wd.k, wd.h
    public m b(int i4, od.a aVar, Map map) {
        switch (this.f34946h) {
            case 3:
                return p(((e) this.f34947i).b(i4, aVar, map));
            default:
                return super.b(i4, aVar, map);
        }
    }

    @Override // wd.k
    public boolean g(String str) {
        switch (this.f34946h) {
            case 1:
                char[] cArr = new char[6];
                str.getChars(1, 7, cArr, 0);
                StringBuilder sb2 = new StringBuilder(12);
                sb2.append(str.charAt(0));
                char c10 = cArr[5];
                switch (c10) {
                    case DIAGNOSTIC_EVENT_TYPE_NATIVE_AD_QUALITY_INIT_STARTED_VALUE:
                    case DIAGNOSTIC_EVENT_TYPE_NATIVE_AD_QUALITY_INIT_SUCCESS_TIME_VALUE:
                    case '2':
                        sb2.append(cArr, 0, 2);
                        sb2.append(c10);
                        sb2.append("0000");
                        sb2.append(cArr, 2, 3);
                        break;
                    case DIAGNOSTIC_EVENT_TYPE_NATIVE_AD_REVENUE_SUBSCRIPTION_STARTED_VALUE:
                        sb2.append(cArr, 0, 3);
                        sb2.append("00000");
                        sb2.append(cArr, 3, 2);
                        break;
                    case DIAGNOSTIC_EVENT_TYPE_NATIVE_AD_REVENUE_SUBSCRIPTION_SUCCESS_VALUE:
                        sb2.append(cArr, 0, 4);
                        sb2.append("00000");
                        sb2.append(cArr[4]);
                        break;
                    default:
                        sb2.append(cArr, 0, 5);
                        sb2.append("0000");
                        sb2.append(c10);
                        break;
                }
                if (str.length() >= 8) {
                    sb2.append(str.charAt(7));
                }
                return k.h(sb2.toString());
            default:
                return super.g(str);
        }
    }

    @Override // wd.k
    public int[] j(od.a aVar, int i4) {
        switch (this.f34946h) {
            case 1:
                return k.m(aVar, i4, true, f34944k, new int[6]);
            default:
                return super.j(aVar, i4);
        }
    }

    @Override // wd.k
    public final int k(od.a aVar, int[] iArr, StringBuilder sb2) throws id.i {
        int[][] iArr2;
        switch (this.f34946h) {
            case 0:
                int[] iArr3 = (int[]) this.f34947i;
                iArr3[0] = 0;
                iArr3[1] = 0;
                iArr3[2] = 0;
                iArr3[3] = 0;
                int i4 = aVar.f28605b;
                int i10 = iArr[1];
                int i11 = 0;
                for (int i12 = 0; i12 < 6 && i10 < i4; i12++) {
                    int i13 = k.i(aVar, iArr3, i10, k.f34966g);
                    sb2.append((char) ((i13 % 10) + 48));
                    for (int i14 : iArr3) {
                        i10 += i14;
                    }
                    if (i13 >= 10) {
                        i11 |= 1 << (5 - i12);
                    }
                }
                for (int i15 = 0; i15 < 10; i15++) {
                    if (i11 == j[i15]) {
                        sb2.insert(0, (char) (i15 + 48));
                        int i16 = k.m(aVar, i10, true, k.f34964e, new int[5])[1];
                        for (int i17 = 0; i17 < 6 && i16 < i4; i17++) {
                            sb2.append((char) (k.i(aVar, iArr3, i16, k.f34965f) + 48));
                            for (int i18 : iArr3) {
                                i16 += i18;
                            }
                        }
                        return i16;
                    }
                }
                throw id.i.f23856c;
            case 1:
                int[] iArr4 = (int[]) this.f34947i;
                iArr4[0] = 0;
                iArr4[1] = 0;
                iArr4[2] = 0;
                iArr4[3] = 0;
                int i19 = aVar.f28605b;
                int i20 = iArr[1];
                int i21 = 0;
                for (int i22 = 0; i22 < 6 && i20 < i19; i22++) {
                    int i23 = k.i(aVar, iArr4, i20, k.f34966g);
                    sb2.append((char) ((i23 % 10) + 48));
                    for (int i24 : iArr4) {
                        i20 += i24;
                    }
                    if (i23 >= 10) {
                        i21 |= 1 << (5 - i22);
                    }
                }
                for (int i25 = 0; i25 <= 1; i25++) {
                    for (int i26 = 0; i26 < 10; i26++) {
                        if (i21 == f34945l[i25][i26]) {
                            sb2.insert(0, (char) (i25 + 48));
                            sb2.append((char) (i26 + 48));
                            return i20;
                        }
                    }
                }
                throw id.i.f23856c;
            case 2:
                int[] iArr5 = (int[]) this.f34947i;
                iArr5[0] = 0;
                iArr5[1] = 0;
                iArr5[2] = 0;
                iArr5[3] = 0;
                int i27 = aVar.f28605b;
                int i28 = iArr[1];
                int i29 = 0;
                while (true) {
                    iArr2 = k.f34965f;
                    if (i29 < 4 && i28 < i27) {
                        sb2.append((char) (k.i(aVar, iArr5, i28, iArr2) + 48));
                        for (int i30 : iArr5) {
                            i28 += i30;
                        }
                        i29++;
                    }
                }
                int i31 = k.m(aVar, i28, true, k.f34964e, new int[5])[1];
                for (int i32 = 0; i32 < 4 && i31 < i27; i32++) {
                    sb2.append((char) (k.i(aVar, iArr5, i31, iArr2) + 48));
                    for (int i33 : iArr5) {
                        i31 += i33;
                    }
                }
                return i31;
            default:
                return ((e) this.f34947i).k(aVar, iArr, sb2);
        }
    }

    @Override // wd.k
    public m l(int i4, od.a aVar, int[] iArr, Map map) {
        switch (this.f34946h) {
            case 3:
                return p(((e) this.f34947i).l(i4, aVar, iArr, map));
            default:
                return super.l(i4, aVar, iArr, map);
        }
    }

    @Override // wd.k
    public final id.a o() {
        switch (this.f34946h) {
            case 0:
                return id.a.D;
            case 1:
                return id.a.L;
            case 2:
                return id.a.C;
            default:
                return id.a.K;
        }
    }
}
