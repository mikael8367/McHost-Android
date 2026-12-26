package fe;

import com.google.android.gms.internal.ads.q3;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class h {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final int[] f21726e = {31892, 34236, 39577, 42195, 48118, 51042, 55367, 58893, 63784, 68472, 70749, 76311, 79154, 84390, 87683, 92361, 96236, 102084, 102881, 110507, 110734, 117786, 119615, 126325, 127568, 133589, 136944, 141498, 145311, 150283, 152622, 158308, 161089, 167017};

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final h[] f21727f = a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f21728a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int[] f21729b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final a8.g[] f21730c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f21731d;

    public h(int i4, int[] iArr, a8.g... gVarArr) {
        this.f21728a = i4;
        this.f21729b = iArr;
        this.f21730c = gVarArr;
        a8.g gVar = gVarArr[0];
        int i10 = gVar.f295b;
        int i11 = 0;
        for (q3 q3Var : (q3[]) gVar.f296c) {
            i11 += (q3Var.f11888c + i10) * q3Var.f11887b;
        }
        this.f21731d = i11;
    }

    public static h[] a() {
        int i4 = 1;
        int i10 = 6;
        int i11 = 13;
        int i12 = 16;
        int i13 = 10;
        int i14 = 17;
        h hVar = new h(1, new int[0], new a8.g(7, new q3[]{new q3(i4, 19, i10)}, i11), new a8.g(i13, new q3[]{new q3(i4, i12, i10)}, i11), new a8.g(i11, new q3[]{new q3(i4, i11, i10)}, i11), new a8.g(i14, new q3[]{new q3(i4, 9, i10)}, i11));
        int i15 = 18;
        a8.g gVar = new a8.g(i13, new q3[]{new q3(i4, 34, i10)}, i11);
        int i16 = 28;
        int i17 = 22;
        a8.g[] gVarArr = {gVar, new a8.g(i12, new q3[]{new q3(i4, i16, i10)}, i11), new a8.g(i17, new q3[]{new q3(i4, i17, i10)}, i11), new a8.g(i16, new q3[]{new q3(i4, i12, i10)}, i11)};
        int i18 = 2;
        h hVar2 = new h(2, new int[]{6, 18}, gVarArr);
        int i19 = 26;
        h hVar3 = new h(3, new int[]{6, 22}, new a8.g(15, new q3[]{new q3(i4, 55, i10)}, i11), new a8.g(i19, new q3[]{new q3(i4, 44, i10)}, i11), new a8.g(i15, new q3[]{new q3(i18, i14, i10)}, i11), new a8.g(i17, new q3[]{new q3(i18, i11, i10)}, i11));
        h hVar4 = new h(4, new int[]{6, 26}, new a8.g(20, new q3[]{new q3(i4, 80, i10)}, i11), new a8.g(i15, new q3[]{new q3(i18, 32, i10)}, i11), new a8.g(i19, new q3[]{new q3(i18, 24, i10)}, i11), new a8.g(16, new q3[]{new q3(4, 9, i10)}, i11));
        int i20 = 2;
        h hVar5 = new h(5, new int[]{6, 30}, new a8.g(i19, new q3[]{new q3(i4, 108, i10)}, i11), new a8.g(24, new q3[]{new q3(i20, 43, i10)}, i11), new a8.g(18, new q3[]{new q3(i20, 15, i10), new q3(i20, 16, i10)}, i11), new a8.g(22, new q3[]{new q3(i20, 11, i10), new q3(i20, 12, i10)}, i11));
        int i21 = 4;
        h hVar6 = new h(6, new int[]{6, 34}, new a8.g(18, new q3[]{new q3(i20, 68, i10)}, i11), new a8.g(16, new q3[]{new q3(i21, 27, i10)}, i11), new a8.g(24, new q3[]{new q3(i21, 19, i10)}, i11), new a8.g(28, new q3[]{new q3(i21, 15, i10)}, i11));
        a8.g gVar2 = new a8.g(20, new q3[]{new q3(2, 78, i10)}, i11);
        int i22 = 4;
        a8.g gVar3 = new a8.g(18, new q3[]{new q3(i22, 31, i10)}, i11);
        int i23 = 13;
        a8.g gVar4 = new a8.g(18, new q3[]{new q3(2, 14, i10), new q3(i22, 15, i10)}, i23);
        q3[] q3VarArr = {new q3(i22, i23, i10), new q3(1, 14, i10)};
        int i24 = 13;
        h hVar7 = new h(7, new int[]{6, 22, 38}, gVar2, gVar3, gVar4, new a8.g(26, q3VarArr, i24));
        int i25 = 2;
        int i26 = 22;
        int i27 = 26;
        h hVar8 = new h(8, new int[]{6, 24, 42}, new a8.g(24, new q3[]{new q3(i25, 97, i10)}, i24), new a8.g(22, new q3[]{new q3(i25, 38, i10), new q3(i25, 39, i10)}, i24), new a8.g(i26, new q3[]{new q3(4, 18, i10), new q3(i25, 19, i10)}, 13), new a8.g(i27, new q3[]{new q3(4, 14, i10), new q3(2, 15, i10)}, 13));
        int i28 = 2;
        int i29 = 13;
        a8.g gVar5 = new a8.g(30, new q3[]{new q3(i28, 116, i10)}, i29);
        a8.g gVar6 = new a8.g(22, new q3[]{new q3(3, 36, i10), new q3(i28, 37, i10)}, i29);
        int i30 = 4;
        int i31 = 13;
        h hVar9 = new h(9, new int[]{6, 26, 46}, gVar5, gVar6, new a8.g(20, new q3[]{new q3(i30, 16, i10), new q3(i30, 17, i10)}, 13), new a8.g(24, new q3[]{new q3(i30, 12, i10), new q3(i30, i31, i10)}, i31));
        int i32 = 2;
        int i33 = 13;
        a8.g gVar7 = new a8.g(18, new q3[]{new q3(i32, 68, i10), new q3(i32, 69, i10)}, i33);
        a8.g gVar8 = new a8.g(26, new q3[]{new q3(4, 43, i10), new q3(1, 44, i10)}, i33);
        int i34 = 2;
        int i35 = 13;
        h hVar10 = new h(10, new int[]{6, 28, 50}, gVar7, gVar8, new a8.g(24, new q3[]{new q3(i10, 19, i10), new q3(i34, 20, i10)}, 13), new a8.g(28, new q3[]{new q3(i10, 15, i10), new q3(i34, 16, i10)}, i35));
        int i36 = 4;
        int i37 = 13;
        h hVar11 = new h(11, new int[]{6, 30, 54}, new a8.g(20, new q3[]{new q3(i36, 81, i10)}, i35), new a8.g(30, new q3[]{new q3(1, 50, i10), new q3(i36, 51, i10)}, i35), new a8.g(28, new q3[]{new q3(i36, 22, i10), new q3(i36, 23, i10)}, 13), new a8.g(24, new q3[]{new q3(3, 12, i10), new q3(8, i37, i10)}, i37));
        int i38 = 2;
        int i39 = 13;
        int i40 = 4;
        int i41 = 13;
        h hVar12 = new h(12, new int[]{6, 32, 58}, new a8.g(24, new q3[]{new q3(i38, 92, i10), new q3(i38, 93, i10)}, i39), new a8.g(22, new q3[]{new q3(i10, 36, i10), new q3(i38, 37, i10)}, i39), new a8.g(26, new q3[]{new q3(4, 20, i10), new q3(i10, 21, i10)}, i39), new a8.g(28, new q3[]{new q3(7, 14, i10), new q3(i40, 15, i10)}, i41));
        a8.g gVar9 = new a8.g(26, new q3[]{new q3(i40, 107, i10)}, i41);
        a8.g gVar10 = new a8.g(22, new q3[]{new q3(8, 37, i10), new q3(1, 38, i10)}, i41);
        a8.g gVar11 = new a8.g(24, new q3[]{new q3(8, 20, i10), new q3(4, 21, i10)}, 13);
        int i42 = 12;
        int i43 = 13;
        h hVar13 = new h(13, new int[]{6, 34, 62}, gVar9, gVar10, gVar11, new a8.g(22, new q3[]{new q3(i42, 11, i10), new q3(4, i42, i10)}, i43));
        int i44 = 5;
        int i45 = 13;
        h hVar14 = new h(14, new int[]{6, 26, 46, 66}, new a8.g(30, new q3[]{new q3(3, 115, i10), new q3(1, 116, i10)}, i43), new a8.g(24, new q3[]{new q3(4, 40, i10), new q3(i44, 41, i10)}, i43), new a8.g(20, new q3[]{new q3(11, 16, i10), new q3(i44, 17, i10)}, 13), new a8.g(24, new q3[]{new q3(11, 12, i10), new q3(5, i45, i10)}, i45));
        int i46 = 5;
        q3[] q3VarArr2 = {new q3(i46, 87, i10), new q3(1, 88, i10)};
        int i47 = 13;
        a8.g gVar12 = new a8.g(22, q3VarArr2, i47);
        int i48 = 24;
        a8.g gVar13 = new a8.g(i48, new q3[]{new q3(i46, 41, i10), new q3(i46, 42, i10)}, i47);
        int i49 = 30;
        int i50 = 13;
        h hVar15 = new h(15, new int[]{6, 26, 48, 70}, gVar12, gVar13, new a8.g(i49, new q3[]{new q3(i46, i48, i10), new q3(7, 25, i10)}, 13), new a8.g(24, new q3[]{new q3(11, 12, i10), new q3(7, i50, i10)}, i50));
        q3[] q3VarArr3 = {new q3(5, 98, i10), new q3(1, 99, i10)};
        int i51 = 13;
        int i52 = 13;
        h hVar16 = new h(16, new int[]{6, 26, 50, 74}, new a8.g(24, q3VarArr3, i51), new a8.g(28, new q3[]{new q3(7, 45, i10), new q3(3, 46, i10)}, i51), new a8.g(24, new q3[]{new q3(15, 19, i10), new q3(2, 20, i10)}, 13), new a8.g(30, new q3[]{new q3(3, 15, i10), new q3(i52, 16, i10)}, i52));
        int i53 = 1;
        int i54 = 13;
        a8.g gVar14 = new a8.g(28, new q3[]{new q3(i53, 107, i10), new q3(5, 108, i10)}, i54);
        a8.g gVar15 = new a8.g(28, new q3[]{new q3(10, 46, i10), new q3(i53, 47, i10)}, i54);
        int i55 = 28;
        h hVar17 = new h(17, new int[]{6, 30, 54, 78}, gVar14, gVar15, new a8.g(i55, new q3[]{new q3(i53, 22, i10), new q3(15, 23, i10)}, 13), new a8.g(28, new q3[]{new q3(2, 14, i10), new q3(17, 15, i10)}, 13));
        q3[] q3VarArr4 = {new q3(5, 120, i10), new q3(1, 121, i10)};
        int i56 = 13;
        h hVar18 = new h(18, new int[]{6, 30, 56, 82}, new a8.g(30, q3VarArr4, i56), new a8.g(26, new q3[]{new q3(9, 43, i10), new q3(4, 44, i10)}, i56), new a8.g(28, new q3[]{new q3(17, 22, i10), new q3(1, 23, i10)}, 13), new a8.g(28, new q3[]{new q3(2, 14, i10), new q3(19, 15, i10)}, 13));
        int i57 = 3;
        int i58 = 13;
        a8.g gVar16 = new a8.g(28, new q3[]{new q3(i57, 113, i10), new q3(4, 114, i10)}, i58);
        a8.g gVar17 = new a8.g(26, new q3[]{new q3(i57, 44, i10), new q3(11, 45, i10)}, i58);
        q3[] q3VarArr5 = {new q3(17, 21, i10), new q3(4, 22, i10)};
        int i59 = 13;
        h hVar19 = new h(19, new int[]{6, 30, 58, 86}, gVar16, gVar17, new a8.g(26, q3VarArr5, i59), new a8.g(26, new q3[]{new q3(9, i59, i10), new q3(16, 14, i10)}, 13));
        int i60 = 3;
        int i61 = 13;
        a8.g gVar18 = new a8.g(28, new q3[]{new q3(i60, 107, i10), new q3(5, 108, i10)}, i61);
        a8.g gVar19 = new a8.g(26, new q3[]{new q3(i60, 41, i10), new q3(i61, 42, i10)}, i61);
        a8.g gVar20 = new a8.g(30, new q3[]{new q3(15, 24, i10), new q3(5, 25, i10)}, 13);
        int i62 = 15;
        q3[] q3VarArr6 = {new q3(i62, i62, i10), new q3(10, 16, i10)};
        int i63 = 28;
        h hVar20 = new h(20, new int[]{6, 34, 62, 90}, gVar18, gVar19, gVar20, new a8.g(i63, q3VarArr6, 13));
        int i64 = 4;
        int i65 = 13;
        int i66 = 17;
        h hVar21 = new h(21, new int[]{6, 28, 50, 72, 94}, new a8.g(i63, new q3[]{new q3(i64, 116, i10), new q3(i64, 117, i10)}, i65), new a8.g(26, new q3[]{new q3(i66, 42, i10)}, i65), new a8.g(28, new q3[]{new q3(i66, 22, i10), new q3(i10, 23, i10)}, i65), new a8.g(30, new q3[]{new q3(19, 16, i10), new q3(i10, 17, i10)}, 13));
        int i67 = 28;
        a8.g gVar21 = new a8.g(i67, new q3[]{new q3(2, 111, i10), new q3(7, 112, i10)}, 13);
        a8.g gVar22 = new a8.g(i67, new q3[]{new q3(17, 46, i10)}, 13);
        int i68 = 13;
        h hVar22 = new h(22, new int[]{6, 26, 50, 74, 98}, gVar21, gVar22, new a8.g(30, new q3[]{new q3(7, 24, i10), new q3(16, 25, i10)}, i68), new a8.g(24, new q3[]{new q3(34, i68, i10)}, i68));
        a8.g gVar23 = new a8.g(30, new q3[]{new q3(4, 121, i10), new q3(5, 122, i10)}, 13);
        int i69 = 28;
        a8.g gVar24 = new a8.g(i69, new q3[]{new q3(4, 47, i10), new q3(14, 48, i10)}, 13);
        int i70 = 30;
        a8.g gVar25 = new a8.g(i70, new q3[]{new q3(11, 24, i10), new q3(14, 25, i10)}, 13);
        int i71 = 16;
        h hVar23 = new h(23, new int[]{6, 30, 54, 78, 102}, gVar23, gVar24, gVar25, new a8.g(30, new q3[]{new q3(i71, 15, i10), new q3(14, i71, i10)}, 13));
        int i72 = 30;
        int i73 = 13;
        a8.g gVar26 = new a8.g(i72, new q3[]{new q3(i10, 117, i10), new q3(4, 118, i10)}, i73);
        a8.g gVar27 = new a8.g(28, new q3[]{new q3(i10, 45, i10), new q3(14, 46, i10)}, i73);
        q3 q3Var = new q3(11, 24, i10);
        int i74 = 16;
        int i75 = 30;
        h hVar24 = new h(24, new int[]{6, 28, 54, 80, 106}, gVar26, gVar27, new a8.g(i75, new q3[]{q3Var, new q3(i74, 25, i10)}, 13), new a8.g(30, new q3[]{new q3(i75, i74, i10), new q3(2, 17, i10)}, 13));
        int i76 = 8;
        int i77 = 13;
        a8.g gVar28 = new a8.g(26, new q3[]{new q3(i76, 106, i10), new q3(4, 107, i10)}, i77);
        a8.g gVar29 = new a8.g(28, new q3[]{new q3(i76, 47, i10), new q3(i77, 48, i10)}, i77);
        int i78 = 22;
        int i79 = 30;
        a8.g gVar30 = new a8.g(i79, new q3[]{new q3(7, 24, i10), new q3(i78, 25, i10)}, 13);
        q3 q3Var2 = new q3(i78, 15, i10);
        int i80 = 13;
        h hVar25 = new h(25, new int[]{6, 32, 58, 84, 110}, gVar28, gVar29, gVar30, new a8.g(30, new q3[]{q3Var2, new q3(i80, 16, i10)}, i80));
        int i81 = 13;
        a8.g gVar31 = new a8.g(28, new q3[]{new q3(10, 114, i10), new q3(2, 115, i10)}, i81);
        int i82 = 28;
        h hVar26 = new h(26, new int[]{6, 30, 58, 86, 114}, gVar31, new a8.g(i82, new q3[]{new q3(19, 46, i10), new q3(4, 47, i10)}, i81), new a8.g(28, new q3[]{new q3(i82, 22, i10), new q3(i10, 23, i10)}, i81), new a8.g(30, new q3[]{new q3(33, 16, i10), new q3(4, 17, i10)}, 13));
        int i83 = 30;
        int i84 = 13;
        h hVar27 = new h(27, new int[]{6, 34, 62, 90, 118}, new a8.g(i83, new q3[]{new q3(8, 122, i10), new q3(4, 123, i10)}, i84), new a8.g(28, new q3[]{new q3(22, 45, i10), new q3(3, 46, i10)}, i84), new a8.g(30, new q3[]{new q3(8, 23, i10), new q3(26, 24, i10)}, 13), new a8.g(30, new q3[]{new q3(12, 15, i10), new q3(28, 16, i10)}, 13));
        int i85 = 3;
        int i86 = 13;
        h hVar28 = new h(28, new int[]{6, 26, 50, 74, 98, 122}, new a8.g(30, new q3[]{new q3(i85, 117, i10), new q3(10, 118, i10)}, i86), new a8.g(28, new q3[]{new q3(i85, 45, i10), new q3(23, 46, i10)}, i86), new a8.g(30, new q3[]{new q3(4, 24, i10), new q3(31, 25, i10)}, 13), new a8.g(30, new q3[]{new q3(11, 15, i10), new q3(31, 16, i10)}, 13));
        int i87 = 7;
        int i88 = 13;
        h hVar29 = new h(29, new int[]{6, 30, 54, 78, 102, 126}, new a8.g(30, new q3[]{new q3(i87, 116, i10), new q3(i87, 117, i10)}, i88), new a8.g(28, new q3[]{new q3(21, 45, i10), new q3(i87, 46, i10)}, i88), new a8.g(30, new q3[]{new q3(1, 23, i10), new q3(37, 24, i10)}, 13), new a8.g(30, new q3[]{new q3(19, 15, i10), new q3(26, 16, i10)}, 13));
        int i89 = 10;
        int i90 = 13;
        int i91 = 25;
        int i92 = 30;
        int i93 = 13;
        h hVar30 = new h(30, new int[]{6, 26, 52, 78, 104, 130}, new a8.g(30, new q3[]{new q3(5, 115, i10), new q3(i89, 116, i10)}, i90), new a8.g(28, new q3[]{new q3(19, 47, i10), new q3(i89, 48, i10)}, i90), new a8.g(30, new q3[]{new q3(15, 24, i10), new q3(i91, i91, i10)}, i90), new a8.g(i92, new q3[]{new q3(23, 15, i10), new q3(25, 16, i10)}, i93));
        a8.g gVar32 = new a8.g(i92, new q3[]{new q3(i93, 115, i10), new q3(3, 116, i10)}, i93);
        a8.g gVar33 = new a8.g(28, new q3[]{new q3(2, 46, i10), new q3(29, 47, i10)}, i93);
        a8.g gVar34 = new a8.g(30, new q3[]{new q3(42, 24, i10), new q3(1, 25, i10)}, 13);
        q3[] q3VarArr7 = {new q3(23, 15, i10), new q3(28, 16, i10)};
        int i94 = 30;
        int i95 = 13;
        h hVar31 = new h(31, new int[]{6, 30, 56, 82, 108, 134}, gVar32, gVar33, gVar34, new a8.g(i94, q3VarArr7, i95));
        h hVar32 = new h(32, new int[]{6, 34, 60, 86, 112, 138}, new a8.g(i94, new q3[]{new q3(17, 115, i10)}, i95), new a8.g(28, new q3[]{new q3(10, 46, i10), new q3(23, 47, i10)}, i95), new a8.g(30, new q3[]{new q3(10, 24, i10), new q3(35, 25, i10)}, 13), new a8.g(30, new q3[]{new q3(19, 15, i10), new q3(35, 16, i10)}, 13));
        q3[] q3VarArr8 = {new q3(17, 115, i10), new q3(1, 116, i10)};
        int i96 = 13;
        a8.g gVar35 = new a8.g(30, q3VarArr8, i96);
        a8.g gVar36 = new a8.g(28, new q3[]{new q3(14, 46, i10), new q3(21, 47, i10)}, i96);
        a8.g gVar37 = new a8.g(30, new q3[]{new q3(29, 24, i10), new q3(19, 25, i10)}, 13);
        q3[] q3VarArr9 = {new q3(11, 15, i10), new q3(46, 16, i10)};
        int i97 = 13;
        h hVar33 = new h(33, new int[]{6, 30, 58, 86, 114, 142}, gVar35, gVar36, gVar37, new a8.g(30, q3VarArr9, i97));
        h hVar34 = new h(34, new int[]{6, 34, 62, 90, 118, 146}, new a8.g(30, new q3[]{new q3(i97, 115, i10), new q3(i10, 116, i10)}, i97), new a8.g(28, new q3[]{new q3(14, 46, i10), new q3(23, 47, i10)}, i97), new a8.g(30, new q3[]{new q3(44, 24, i10), new q3(7, 25, i10)}, 13), new a8.g(30, new q3[]{new q3(59, 16, i10), new q3(1, 17, i10)}, 13));
        int i98 = 12;
        int i99 = 13;
        h hVar35 = new h(35, new int[]{6, 30, 54, 78, 102, 126, 150}, new a8.g(30, new q3[]{new q3(i98, 121, i10), new q3(7, 122, i10)}, i99), new a8.g(28, new q3[]{new q3(i98, 47, i10), new q3(26, 48, i10)}, i99), new a8.g(30, new q3[]{new q3(39, 24, i10), new q3(14, 25, i10)}, 13), new a8.g(30, new q3[]{new q3(22, 15, i10), new q3(41, 16, i10)}, 13));
        q3[] q3VarArr10 = {new q3(i10, 121, i10), new q3(14, 122, i10)};
        int i100 = 13;
        h hVar36 = new h(36, new int[]{6, 24, 50, 76, 102, 128, 154}, new a8.g(30, q3VarArr10, i100), new a8.g(28, new q3[]{new q3(i10, 47, i10), new q3(34, 48, i10)}, i100), new a8.g(30, new q3[]{new q3(46, 24, i10), new q3(10, 25, i10)}, 13), new a8.g(30, new q3[]{new q3(2, 15, i10), new q3(64, 16, i10)}, 13));
        q3[] q3VarArr11 = {new q3(17, 122, i10), new q3(4, 123, i10)};
        int i101 = 13;
        h hVar37 = new h(37, new int[]{6, 28, 54, 80, 106, 132, 158}, new a8.g(30, q3VarArr11, i101), new a8.g(28, new q3[]{new q3(29, 46, i10), new q3(14, 47, i10)}, i101), new a8.g(30, new q3[]{new q3(49, 24, i10), new q3(10, 25, i10)}, 13), new a8.g(30, new q3[]{new q3(24, 15, i10), new q3(46, 16, i10)}, 13));
        q3[] q3VarArr12 = {new q3(4, 122, i10), new q3(18, 123, i10)};
        int i102 = 13;
        h hVar38 = new h(38, new int[]{6, 32, 58, 84, 110, 136, 162}, new a8.g(30, q3VarArr12, i102), new a8.g(28, new q3[]{new q3(i102, 46, i10), new q3(32, 47, i10)}, i102), new a8.g(30, new q3[]{new q3(48, 24, i10), new q3(14, 25, i10)}, 13), new a8.g(30, new q3[]{new q3(42, 15, i10), new q3(32, 16, i10)}, 13));
        q3[] q3VarArr13 = {new q3(20, 117, i10), new q3(4, 118, i10)};
        int i103 = 13;
        h hVar39 = new h(39, new int[]{6, 26, 54, 82, 110, 138, 166}, new a8.g(30, q3VarArr13, i103), new a8.g(28, new q3[]{new q3(40, 47, i10), new q3(7, 48, i10)}, i103), new a8.g(30, new q3[]{new q3(43, 24, i10), new q3(22, 25, i10)}, 13), new a8.g(30, new q3[]{new q3(10, 15, i10), new q3(67, 16, i10)}, 13));
        int i104 = 30;
        int i105 = 13;
        a8.g gVar38 = new a8.g(i104, new q3[]{new q3(19, 118, i10), new q3(i10, 119, i10)}, i105);
        int i106 = 34;
        return new h[]{hVar, hVar2, hVar3, hVar4, hVar5, hVar6, hVar7, hVar8, hVar9, hVar10, hVar11, hVar12, hVar13, hVar14, hVar15, hVar16, hVar17, hVar18, hVar19, hVar20, hVar21, hVar22, hVar23, hVar24, hVar25, hVar26, hVar27, hVar28, hVar29, hVar30, hVar31, hVar32, hVar33, hVar34, hVar35, hVar36, hVar37, hVar38, hVar39, new h(40, new int[]{6, 30, 58, 86, 114, 142, 170}, gVar38, new a8.g(28, new q3[]{new q3(18, 47, i10), new q3(31, 48, i10)}, i105), new a8.g(30, new q3[]{new q3(i106, 24, i10), new q3(i106, 25, i10)}, 13), new a8.g(30, new q3[]{new q3(20, 15, i10), new q3(61, 16, i10)}, 13))};
    }

    public static h b(int i4) {
        int i10 = Integer.MAX_VALUE;
        int i11 = 0;
        for (int i12 = 0; i12 < 34; i12++) {
            int i13 = f21726e[i12];
            if (i13 == i4) {
                return c(i12 + 7);
            }
            int iBitCount = Integer.bitCount(i13 ^ i4);
            if (iBitCount < i10) {
                i11 = i12 + 7;
                i10 = iBitCount;
            }
        }
        if (i10 <= 3) {
            return c(i11);
        }
        return null;
    }

    public static h c(int i4) {
        if (i4 <= 0 || i4 > 40) {
            throw new IllegalArgumentException();
        }
        return f21727f[i4 - 1];
    }

    public final String toString() {
        return String.valueOf(this.f21728a);
    }
}
