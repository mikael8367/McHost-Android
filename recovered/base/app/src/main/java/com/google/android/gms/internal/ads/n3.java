package com.google.android.gms.internal.ads;

import android.util.Base64;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public abstract class n3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final s81 f10751a = new s81(new int[]{0, 2, 1}, 3);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final s81 f10752b = new s81(new int[]{0, 2, 1, 3, 4}, 5);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final s81 f10753c = new s81(new int[]{0, 2, 1, 5, 3, 4}, 6);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final s81 f10754d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final s81 f10755e;

    static {
        int[] iArr = new int[7];
        iArr[0] = 0;
        System.arraycopy(new int[]{2, 1, 6, 5, 3, 4}, 0, iArr, 1, 6);
        f10754d = new s81(iArr, 7);
        int[] iArr2 = new int[8];
        iArr2[0] = 0;
        System.arraycopy(new int[]{2, 1, 7, 5, 6, 3, 4}, 0, iArr2, 1, 7);
        f10755e = new s81(iArr2, 8);
    }

    public static d8 a(List list) {
        ArrayList arrayList = new ArrayList();
        for (int i4 = 0; i4 < list.size(); i4++) {
            String str = (String) list.get(i4);
            String str2 = zr0.f15760a;
            String[] strArrSplit = str.split("=", 2);
            if (strArrSplit.length != 2) {
                yv0.A("VorbisUtil", "Failed to parse Vorbis comment: ".concat(str));
            } else if (strArrSplit[0].equals("METADATA_BLOCK_PICTURE")) {
                try {
                    arrayList.add(r4.b(new bn0(Base64.decode(strArrSplit[1], 0))));
                } catch (RuntimeException e10) {
                    yv0.E("VorbisUtil", "Failed to parse vorbis picture", e10);
                }
            } else {
                arrayList.add(new k5(strArrSplit[0], strArrSplit[1]));
            }
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        return new d8(arrayList);
    }
}
