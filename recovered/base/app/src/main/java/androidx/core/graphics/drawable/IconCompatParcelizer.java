package androidx.core.graphics.drawable;

import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.os.Parcel;
import android.os.Parcelable;
import java.nio.charset.Charset;
import o5.a;
import o5.b;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public class IconCompatParcelizer {
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public static IconCompat read(a aVar) {
        IconCompat iconCompat = new IconCompat();
        int i4 = iconCompat.f1233a;
        if (aVar.e(1)) {
            i4 = ((b) aVar).f28544e.readInt();
        }
        iconCompat.f1233a = i4;
        byte[] bArr = iconCompat.f1235c;
        if (aVar.e(2)) {
            Parcel parcel = ((b) aVar).f28544e;
            int i10 = parcel.readInt();
            if (i10 < 0) {
                bArr = null;
            } else {
                byte[] bArr2 = new byte[i10];
                parcel.readByteArray(bArr2);
                bArr = bArr2;
            }
        }
        iconCompat.f1235c = bArr;
        iconCompat.f1236d = aVar.f(iconCompat.f1236d, 3);
        int i11 = iconCompat.f1237e;
        if (aVar.e(4)) {
            i11 = ((b) aVar).f28544e.readInt();
        }
        iconCompat.f1237e = i11;
        int i12 = iconCompat.f1238f;
        if (aVar.e(5)) {
            i12 = ((b) aVar).f28544e.readInt();
        }
        iconCompat.f1238f = i12;
        iconCompat.f1239g = (ColorStateList) aVar.f(iconCompat.f1239g, 6);
        String string = iconCompat.f1241i;
        if (aVar.e(7)) {
            string = ((b) aVar).f28544e.readString();
        }
        iconCompat.f1241i = string;
        String string2 = iconCompat.j;
        if (aVar.e(8)) {
            string2 = ((b) aVar).f28544e.readString();
        }
        iconCompat.j = string2;
        iconCompat.f1240h = PorterDuff.Mode.valueOf(iconCompat.f1241i);
        switch (iconCompat.f1233a) {
            case -1:
                Parcelable parcelable = iconCompat.f1236d;
                if (parcelable == null) {
                    throw new IllegalArgumentException("Invalid icon");
                }
                iconCompat.f1234b = parcelable;
                return iconCompat;
            case 0:
            default:
                return iconCompat;
            case 1:
            case 5:
                Parcelable parcelable2 = iconCompat.f1236d;
                if (parcelable2 != null) {
                    iconCompat.f1234b = parcelable2;
                    return iconCompat;
                }
                byte[] bArr3 = iconCompat.f1235c;
                iconCompat.f1234b = bArr3;
                iconCompat.f1233a = 3;
                iconCompat.f1237e = 0;
                iconCompat.f1238f = bArr3.length;
                return iconCompat;
            case 2:
            case 4:
            case 6:
                String str = new String(iconCompat.f1235c, Charset.forName("UTF-16"));
                iconCompat.f1234b = str;
                if (iconCompat.f1233a == 2 && iconCompat.j == null) {
                    iconCompat.j = str.split(":", -1)[0];
                }
                return iconCompat;
            case 3:
                iconCompat.f1234b = iconCompat.f1235c;
                return iconCompat;
        }
    }

    public static void write(IconCompat iconCompat, a aVar) {
        aVar.getClass();
        iconCompat.f1241i = iconCompat.f1240h.name();
        switch (iconCompat.f1233a) {
            case -1:
                iconCompat.f1236d = (Parcelable) iconCompat.f1234b;
                break;
            case 1:
            case 5:
                iconCompat.f1236d = (Parcelable) iconCompat.f1234b;
                break;
            case 2:
                iconCompat.f1235c = ((String) iconCompat.f1234b).getBytes(Charset.forName("UTF-16"));
                break;
            case 3:
                iconCompat.f1235c = (byte[]) iconCompat.f1234b;
                break;
            case 4:
            case 6:
                iconCompat.f1235c = iconCompat.f1234b.toString().getBytes(Charset.forName("UTF-16"));
                break;
        }
        int i4 = iconCompat.f1233a;
        if (-1 != i4) {
            aVar.h(1);
            ((b) aVar).f28544e.writeInt(i4);
        }
        byte[] bArr = iconCompat.f1235c;
        if (bArr != null) {
            aVar.h(2);
            Parcel parcel = ((b) aVar).f28544e;
            parcel.writeInt(bArr.length);
            parcel.writeByteArray(bArr);
        }
        Parcelable parcelable = iconCompat.f1236d;
        if (parcelable != null) {
            aVar.h(3);
            ((b) aVar).f28544e.writeParcelable(parcelable, 0);
        }
        int i10 = iconCompat.f1237e;
        if (i10 != 0) {
            aVar.h(4);
            ((b) aVar).f28544e.writeInt(i10);
        }
        int i11 = iconCompat.f1238f;
        if (i11 != 0) {
            aVar.h(5);
            ((b) aVar).f28544e.writeInt(i11);
        }
        ColorStateList colorStateList = iconCompat.f1239g;
        if (colorStateList != null) {
            aVar.h(6);
            ((b) aVar).f28544e.writeParcelable(colorStateList, 0);
        }
        String str = iconCompat.f1241i;
        if (str != null) {
            aVar.h(7);
            ((b) aVar).f28544e.writeString(str);
        }
        String str2 = iconCompat.j;
        if (str2 != null) {
            aVar.h(8);
            ((b) aVar).f28544e.writeString(str2);
        }
    }
}
